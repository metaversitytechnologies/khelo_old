package com.exchange.security;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class CsrfProtectionInterceptor implements HandlerInterceptor {

	@Autowired
	private ObjectMapper objectMapper;

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
		String method = request.getMethod();
		String requestUri = request.getRequestURI();

		if (requestUri == null || !requestUri.startsWith("/api/")) {
			return true;
		}

		if ("OPTIONS".equalsIgnoreCase(method)) {
			return true;
		}

		if (isExcludedPath(requestUri)) {
			return true;
		}

		if (!requiresCsrfValidation(requestUri, method)) {
			return true;
		}

		if (!hasCookie(request, "jwtToken") && !hasCookie(request, "refreshToken")) {
			return true;
		}

		String csrfCookie = getCookieValue(request, "csrfToken");
		String csrfHeader = request.getHeader("X-CSRF-Token");

		if (csrfCookie == null || csrfCookie.isBlank() || csrfHeader == null || csrfHeader.isBlank()
				|| !csrfCookie.equals(csrfHeader)) {
			return forbidden(response, "Missing or invalid CSRF token");
		}

		return true;
	}

	private boolean requiresCsrfValidation(String requestUri, String method) {
		if ("GET".equalsIgnoreCase(method) || "HEAD".equalsIgnoreCase(method) || "TRACE".equalsIgnoreCase(method)) {
			return "/api/logout".equals(requestUri);
		}
		return true;
	}

	private boolean isExcludedPath(String requestUri) {
		return "/api/loginadmin".equals(requestUri)
				|| "/api/health-check".equals(requestUri)
				|| "/api/update-first-login-pass".equals(requestUri);
	}

	private boolean hasCookie(HttpServletRequest request, String cookieName) {
		return getCookieValue(request, cookieName) != null;
	}

	private String getCookieValue(HttpServletRequest request, String cookieName) {
		Cookie[] cookies = request.getCookies();
		if (cookies == null) {
			return null;
		}
		for (Cookie cookie : cookies) {
			if (cookieName.equals(cookie.getName()) && cookie.getValue() != null && !cookie.getValue().isBlank()) {
				return cookie.getValue().trim();
			}
		}
		return null;
	}

	private boolean forbidden(HttpServletResponse response, String message) throws IOException {
		response.setStatus(HttpServletResponse.SC_FORBIDDEN);
		response.setContentType(MediaType.APPLICATION_JSON_VALUE);

		Map<String, Object> body = new HashMap<>();
		body.put("type", "error");
		body.put("title", "Forbidden");
		body.put("message", message);

		response.getWriter().write(objectMapper.writeValueAsString(body));
		return false;
	}
}