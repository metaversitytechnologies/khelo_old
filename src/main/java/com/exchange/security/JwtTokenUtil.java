package com.exchange.security;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtTokenUtil {

    public static final String TOKEN_TYPE_ACCESS = "access";
    public static final String TOKEN_TYPE_REFRESH = "refresh";
    private static final String CLAIM_TOKEN_TYPE = "token_type";
    private static final String CLAIM_SESSION_ID = "sid";

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.access-expiration-ms:${jwt.expiration-ms:86400000}}")
    private long accessTokenExpirationMs;

    @Value("${jwt.refresh-expiration-ms:1209600000}")
    private long refreshTokenExpirationMs;

    public String generateToken(String userId) {
        return generateAccessToken(userId, null);
    }

    public String generateToken(String userId, String sessionId) {
        return generateAccessToken(userId, sessionId);
    }

    public String generateAccessToken(String userId, String sessionId) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + accessTokenExpirationMs);

        io.jsonwebtoken.JwtBuilder builder = Jwts.builder()
                .setSubject(userId)
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .claim(CLAIM_TOKEN_TYPE, TOKEN_TYPE_ACCESS)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256);

        if (sessionId != null && !sessionId.isBlank()) {
            builder.setId(sessionId);
            builder.claim(CLAIM_SESSION_ID, sessionId);
        }

        return builder.compact();
    }

    public String generateRefreshToken(String userId, String sessionId, String refreshTokenId) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + refreshTokenExpirationMs);

        io.jsonwebtoken.JwtBuilder builder = Jwts.builder()
                .setSubject(userId)
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .setId(refreshTokenId)
                .claim(CLAIM_TOKEN_TYPE, TOKEN_TYPE_REFRESH)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256);

        if (sessionId != null && !sessionId.isBlank()) {
            builder.claim(CLAIM_SESSION_ID, sessionId);
        }

        return builder.compact();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    public boolean validateAccessToken(String token) {
        return validateToken(token) && TOKEN_TYPE_ACCESS.equals(getTokenTypeFromToken(token));
    }

    public boolean validateRefreshToken(String token) {
        return validateToken(token) && TOKEN_TYPE_REFRESH.equals(getTokenTypeFromToken(token));
    }

    public String getUserIdFromToken(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims.getSubject();
    }

    public String getSessionIdFromToken(String token) {
        Claims claims = parseClaims(token);
        Object sid = claims.get(CLAIM_SESSION_ID);
        if (sid instanceof String && !((String) sid).isBlank()) {
            return ((String) sid).trim();
        }
        return claims.getId();
    }

    public String getTokenIdFromToken(String token) {
        return parseClaims(token).getId();
    }

    public String getTokenTypeFromToken(String token) {
        Object tokenType = parseClaims(token).get(CLAIM_TOKEN_TYPE);
        return tokenType == null ? null : String.valueOf(tokenType);
    }

    public long getRefreshTokenExpirationMs() {
        return refreshTokenExpirationMs;
    }

    private Claims parseClaims(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims;
    }

    private Key getSigningKey() {
        byte[] keyBytes = jwtSecret.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
