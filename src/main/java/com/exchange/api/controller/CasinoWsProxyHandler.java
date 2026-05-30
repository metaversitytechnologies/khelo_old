package com.exchange.api.controller;

import okhttp3.*;
import okio.ByteString;
import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.AbstractWebSocketHandler;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class CasinoWsProxyHandler extends AbstractWebSocketHandler {

    private static final OkHttpClient CLIENT = new OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(0, TimeUnit.MILLISECONDS)   // no timeout for WS
            .writeTimeout(0, TimeUnit.MILLISECONDS)
            .build();

    private final Map<String, okhttp3.WebSocket> upstreamSessions = new ConcurrentHashMap<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession clientSession) throws Exception {
        String path = clientSession.getUri().getPath();
        String wsId = path.substring(path.lastIndexOf('/') + 1);
        String upstreamUrl = "wss://casinosocket.loki7exch.com/" + wsId;

        Request request = new Request.Builder()
                .url(upstreamUrl)
                .header("Origin", "https://casino.loki7exch.com")
                .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/144.0.0.0 Safari/537.36")
                .header("Accept-Language", "en-US,en;q=0.9")
                .header("Cache-Control", "no-cache")
                .header("Pragma", "no-cache")
                .build();

        okhttp3.WebSocket upstreamWs = CLIENT.newWebSocket(request, new WebSocketListener() {
            @Override
            public void onOpen(okhttp3.WebSocket webSocket, Response response) {
                upstreamSessions.put(clientSession.getId(), webSocket);
            }

            @Override
            public void onMessage(okhttp3.WebSocket webSocket, String text) {
                try {
                    if (clientSession.isOpen()) {
                        clientSession.sendMessage(new TextMessage(text));
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onMessage(okhttp3.WebSocket webSocket, ByteString bytes) {
                try {
                    if (clientSession.isOpen()) {
                        clientSession.sendMessage(new BinaryMessage(bytes.toByteArray()));
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onClosing(okhttp3.WebSocket webSocket, int code, String reason) {
                webSocket.close(code, reason);
                try {
                    if (clientSession.isOpen()) {
                        clientSession.close(new CloseStatus(code, reason));
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
                upstreamSessions.remove(clientSession.getId());
            }

            @Override
            public void onFailure(okhttp3.WebSocket webSocket, Throwable t, Response response) {
                System.err.println("[CasinoWsProxy] Upstream connect failed: " + t.getMessage()
                        + (response != null ? " HTTP " + response.code() : ""));
                try {
                    if (clientSession.isOpen()) {
                        clientSession.close(CloseStatus.SERVER_ERROR);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
                upstreamSessions.remove(clientSession.getId());
            }
        });

        // Put eagerly so messages don't get lost before onOpen fires
        upstreamSessions.put(clientSession.getId(), upstreamWs);
    }

    @Override
    protected void handleTextMessage(WebSocketSession clientSession, TextMessage message) {
        okhttp3.WebSocket upstream = upstreamSessions.get(clientSession.getId());
        if (upstream != null) {
            upstream.send(message.getPayload());
        }
    }

    @Override
    protected void handleBinaryMessage(WebSocketSession clientSession, BinaryMessage message) {
        okhttp3.WebSocket upstream = upstreamSessions.get(clientSession.getId());
        if (upstream != null) {
            upstream.send(ByteString.of(message.getPayload()));
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession clientSession, CloseStatus status) {
        okhttp3.WebSocket upstream = upstreamSessions.remove(clientSession.getId());
        if (upstream != null) {
            upstream.close(status.getCode() > 0 ? status.getCode() : 1000,
                    status.getReason() != null ? status.getReason() : "");
        }
    }

    @Override
    public void handleTransportError(WebSocketSession clientSession, Throwable exception) {
        okhttp3.WebSocket upstream = upstreamSessions.remove(clientSession.getId());
        if (upstream != null) {
            upstream.cancel();
        }
    }
}
