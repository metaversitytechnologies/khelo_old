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

import com.exchange.api.bean.EXUser;
import com.exchange.api.repositiry.EXUserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class JwtAuthenticationInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Autowired
    private EXUserRepository userRepo;

    @Autowired
    private ObjectMapper objectMapper;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        boolean apiRequest = request.getRequestURI() != null && request.getRequestURI().startsWith("/api/");
        String token = resolveToken(request);
        if (token == null || token.isBlank()) {
            if (apiRequest) {
                return unauthorized(response, "Missing JWT token");
            }
            return true;
        }

        if (!jwtTokenUtil.validateAccessToken(token)) {
            if (apiRequest) {
                return unauthorized(response, "Invalid or expired JWT token");
            }
            return true;
        }

        String userId = jwtTokenUtil.getUserIdFromToken(token);
        if (userId == null || userId.isBlank()) {
            if (apiRequest) {
                return unauthorized(response, "Invalid token subject");
            }
            return true;
        }

        EXUser user = userRepo.findByUserid(userId.toLowerCase());
        if (user == null) {
            if (apiRequest) {
                return unauthorized(response, "User not found");
            }
            return true;
        }

        String authSessionId = jwtTokenUtil.getSessionIdFromToken(token);

        request.setAttribute("authUser", user);
        request.setAttribute("user", user);
        request.setAttribute("authSessionId", authSessionId);
        return true;
    }

    private String resolveToken(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7).trim();
        }

        String xAuthToken = request.getHeader("X-Auth-Token");
        if (xAuthToken != null && !xAuthToken.isBlank()) {
            return xAuthToken.trim();
        }

        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("jwtToken".equals(cookie.getName()) && cookie.getValue() != null && !cookie.getValue().isBlank()) {
                    return cookie.getValue().trim();
                }
            }
        }

        return null;
    }

    private boolean unauthorized(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);

        Map<String, Object> body = new HashMap<>();
        body.put("type", "error");
        body.put("title", "Unauthorized");
        body.put("message", message);

        response.getWriter().write(objectMapper.writeValueAsString(body));
        return false;
    }
}
