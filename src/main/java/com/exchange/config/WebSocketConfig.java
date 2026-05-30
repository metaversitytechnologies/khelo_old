package com.exchange.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

import com.exchange.api.controller.SocketTextHandler;
import com.exchange.api.controller.CasinoWsProxyHandler;
import com.exchange.api.controller.ScoreWsProxyHandler;


@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

	public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
		registry.addHandler(new SocketTextHandler(), "/bfuser");
		registry.addHandler(new CasinoWsProxyHandler(), "/casino-ws/**").setAllowedOrigins("*");
		registry.addHandler(new ScoreWsProxyHandler(), "/score-ws/**").setAllowedOrigins("*");
		registry.addHandler(new ScoreWsProxyHandler(), "/socket.io/**").setAllowedOrigins("*");
	}

}
