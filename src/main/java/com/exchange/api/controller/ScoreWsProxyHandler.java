package com.exchange.api.controller;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocketListener;
import okio.ByteString;
import org.springframework.web.socket.BinaryMessage;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.AbstractWebSocketHandler;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

public class ScoreWsProxyHandler extends AbstractWebSocketHandler {

    private static final String FORCED_NAMESPACE = "/scorecache-proxy";

    private static final OkHttpClient CLIENT = new OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(0, TimeUnit.MILLISECONDS)
            .writeTimeout(0, TimeUnit.MILLISECONDS)
            .build();

    private final Map<String, okhttp3.WebSocket> upstreamSessions = new ConcurrentHashMap<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession clientSession) {
        String query = clientSession.getUri() != null ? clientSession.getUri().getRawQuery() : null;
        String upstreamUrl = "wss://scoreapi.newbsf.com/socket.io/" + (query != null && !query.isEmpty() ? "?" + query : "");

        Request request = new Request.Builder()
                .url(upstreamUrl)
            .header("Origin", "https://scoreapi.newbsf.com")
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
                        clientSession.sendMessage(new TextMessage(rewritePacketForClient(text)));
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
                System.err.println("[ScoreWsProxy] Upstream connect failed: " + t.getMessage()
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

        upstreamSessions.put(clientSession.getId(), upstreamWs);
    }

    @Override
    protected void handleTextMessage(WebSocketSession clientSession, TextMessage message) {
        okhttp3.WebSocket upstream = upstreamSessions.get(clientSession.getId());
        if (upstream != null) {
            upstream.send(rewritePacketForUpstream(message.getPayload()));
        }
    }

    private String rewritePacketForUpstream(String packet) {
        if (packet == null || packet.isEmpty()) {
            return packet;
        }
        return packet.replace(FORCED_NAMESPACE + ",", "");
    }

    private String rewritePacketForClient(String packet) {
        if (packet == null || packet.isEmpty() || packet.charAt(0) != '4') {
            return packet;
        }

        if (packet.contains(FORCED_NAMESPACE + ",")) {
            return packet;
        }

        // Socket.IO connect/disconnect/error packets with default namespace.
        if ("40".equals(packet) || "40,".equals(packet)) {
            return "40" + FORCED_NAMESPACE + ",";
        }
        if ("41".equals(packet) || "41,".equals(packet)) {
            return "41" + FORCED_NAMESPACE + ",";
        }

        if (packet.length() < 2 || !Character.isDigit(packet.charAt(1))) {
            return packet;
        }

        int cursor = 2;
        // Binary event/ack packets may contain attachment counter e.g. 451-
        while (cursor < packet.length() && Character.isDigit(packet.charAt(cursor))) {
            cursor++;
        }
        if (cursor < packet.length() && packet.charAt(cursor) == '-') {
            cursor++;
        }

        if (cursor < packet.length() && packet.charAt(cursor) == '/') {
            return packet;
        }

        int dataStart = packet.length();
        int arrIdx = packet.indexOf('[', cursor);
        int objIdx = packet.indexOf('{', cursor);
        if (arrIdx >= 0 && objIdx >= 0) {
            dataStart = Math.min(arrIdx, objIdx);
        } else if (arrIdx >= 0) {
            dataStart = arrIdx;
        } else if (objIdx >= 0) {
            dataStart = objIdx;
        }

        String idPart = packet.substring(cursor, dataStart);
        return packet.substring(0, cursor) + FORCED_NAMESPACE + "," + idPart + packet.substring(dataStart);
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