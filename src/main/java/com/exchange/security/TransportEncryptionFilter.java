package com.exchange.security;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import javax.servlet.FilterChain;
import javax.servlet.ReadListener;
import javax.servlet.ServletException;
import javax.servlet.ServletInputStream;
import javax.servlet.ServletOutputStream;
import javax.servlet.WriteListener;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServletResponseWrapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Transparent transport encryption filter.
 *
 * – If the request carries X-Encrypted-Request: 1 the body envelope
 *   {"payload":"<aes-gcm-ciphertext>"} is decrypted with the caller's JWT.
 * – If the request carries X-Encrypted-Login: 1 the body envelope is
 *   decrypted with the server's RSA private key (pre-auth / login flow).
 * – If the request carried X-Encrypted-Response: 1 the response body is
 *   captured and re-wrapped as {"encrypted":true,"payload":"<ciphertext>"}.
 *
 * All X-Encrypted-* headers are stripped from the wrapper that controllers
 * see, so legacy manual decrypt helpers in EXuserController are bypassed
 * (they check those headers before deciding to decrypt, and will see null).
 */
@Component
@Order(1)
public class TransportEncryptionFilter extends OncePerRequestFilter {

    private static final String HEADER_ENC_REQUEST  = "X-Encrypted-Request";
    private static final String HEADER_ENC_RESPONSE = "X-Encrypted-Response";
    private static final String HEADER_ENC_LOGIN    = "X-Encrypted-Login";
    private static final String HEADER_METHOD_OVERRIDE = "X-Internal-Method-Override";

    @Autowired
    private TransportEncryptionService transportEncryptionService;

    @Autowired
    private ObjectMapper objectMapper;

    /* Only intercept /api/** paths. */
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String uri = request.getRequestURI();
        return uri == null || !uri.startsWith("/api/");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain)
            throws ServletException, IOException {

        boolean encReq      = "1".equals(request.getHeader(HEADER_ENC_REQUEST));
        boolean encLogin    = "1".equals(request.getHeader(HEADER_ENC_LOGIN));
        boolean encResponse = "1".equals(request.getHeader(HEADER_ENC_RESPONSE));
        boolean overrideGet = "POST".equalsIgnoreCase(request.getMethod())
            && "GET".equalsIgnoreCase(request.getHeader(HEADER_METHOD_OVERRIDE));

        // --- decrypt request body -------------------------------------------
        HttpServletRequest processedRequest = request;
        if (encReq || encLogin) {
            try {
                byte[] rawBytes = request.getInputStream().readAllBytes();
                if (rawBytes.length > 0) {
                    String rawBody = new String(rawBytes, StandardCharsets.UTF_8);
                    @SuppressWarnings("unchecked")
                    Map<String, String> envelope = objectMapper.readValue(rawBody, Map.class);
                    String payload = envelope.get("payload");
                    String decryptedBody;
                    if (encLogin) {
                        decryptedBody = transportEncryptionService.decryptLoginPayload(payload);
                    } else {
                        String token = resolveToken(request);
                        decryptedBody = transportEncryptionService.decryptForToken(token, payload);
                    }
                    byte[] decryptedBytes = decryptedBody.getBytes(StandardCharsets.UTF_8);
                    // Wrap request: serve decrypted body + hide X-Encrypted-* headers
                    processedRequest = new DecryptedBodyRequestWrapper(request, decryptedBytes);

                    @SuppressWarnings("unchecked")
                    Map<String, Object> payloadMap = objectMapper.readValue(decryptedBody, Map.class);
                    Object transportQuery = payloadMap.get("__transportQuery");
                    if (transportQuery instanceof Map) {
                        @SuppressWarnings("unchecked")
                        Map<String, Object> queryMap = (Map<String, Object>) transportQuery;
                        processedRequest = new QueryParamOverrideRequestWrapper(processedRequest, queryMap);
                    }
                }
            } catch (Exception ex) {
                logger.warn("TransportEncryptionFilter: failed to decrypt request for "
                        + request.getRequestURI() + " – " + ex.getMessage());
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.setContentType("application/json;charset=UTF-8");
                response.getWriter().write(
                        "{\"type\":\"error\",\"message\":\"Invalid encrypted payload\",\"title\":\"Oops...\"}");
                return;
            }
        }

        if (overrideGet) {
            processedRequest = new MethodOverrideRequestWrapper(processedRequest, "GET");
        }

        // --- encrypt response ------------------------------------------------
        if (encResponse) {
            String token = resolveToken(request);
            if (token != null && !token.isBlank()) {
                BodyCapturingResponseWrapper capturingWrapper =
                        new BodyCapturingResponseWrapper(response);
                chain.doFilter(processedRequest, capturingWrapper);

                byte[] capturedBody = capturingWrapper.getCapturedBody();
                int capturedStatus  = capturingWrapper.getStatus();

                if (capturedBody.length > 0
                        && capturedStatus >= 200 && capturedStatus < 300) {
                    try {
                        String plainText  = new String(capturedBody, StandardCharsets.UTF_8);
                        String cipherText = transportEncryptionService.encryptForToken(token, plainText);
                        Map<String, Object> encEnvelope = new HashMap<>();
                        encEnvelope.put("encrypted", true);
                        encEnvelope.put("payload", cipherText);
                        byte[] encBytes = objectMapper.writeValueAsBytes(encEnvelope);
                        response.setContentType("application/json;charset=UTF-8");
                        response.setContentLength(encBytes.length);
                        response.getOutputStream().write(encBytes);
                    } catch (Exception ex) {
                        logger.warn("TransportEncryptionFilter: failed to encrypt response – "
                                + ex.getMessage());
                        writePlain(response, capturingWrapper, capturedBody);
                    }
                } else {
                    // Non-2xx or empty body → send plain
                    writePlain(response, capturingWrapper, capturedBody);
                }
                return;
            }
        }

        chain.doFilter(processedRequest, response);
    }

    // -------------------------------------------------------------------------

    private void writePlain(HttpServletResponse response,
                            BodyCapturingResponseWrapper wrapper,
                            byte[] body) throws IOException {
        String ct = wrapper.getCapturedContentType();
        if (ct != null) {
            response.setContentType(ct);
        }
        if (body.length > 0) {
            response.setContentLength(body.length);
            response.getOutputStream().write(body);
        }
    }

    private String resolveToken(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7).trim();
        }
        String xAuth = request.getHeader("X-Auth-Token");
        if (xAuth != null && !xAuth.isBlank()) {
            return xAuth.trim();
        }
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("jwtToken".equals(c.getName())
                        && c.getValue() != null && !c.getValue().isBlank()) {
                    return c.getValue().trim();
                }
            }
        }
        return null;
    }

    // =========================================================================
    // Inner helper classes
    // =========================================================================

    /**
     * Replaces the request body with already-decrypted bytes and hides all
     * X-Encrypted-* headers so controllers do not attempt a second decrypt.
     */
    private static final class DecryptedBodyRequestWrapper
            extends HttpServletRequestWrapper {

        private static final Set<String> STRIPPED = Set.of(
                "x-encrypted-request",
                "x-encrypted-login",
            "x-encrypted-response");

        private final byte[] body;

        DecryptedBodyRequestWrapper(HttpServletRequest request, byte[] body) {
            super(request);
            this.body = body;
        }

        @Override
        public ServletInputStream getInputStream() {
            return new DelegatingServletInputStream(new ByteArrayInputStream(body));
        }

        @Override
        public java.io.BufferedReader getReader() {
            return new java.io.BufferedReader(
                    new java.io.InputStreamReader(
                            new ByteArrayInputStream(body), StandardCharsets.UTF_8));
        }

        @Override public int  getContentLength()     { return body.length; }
        @Override public long getContentLengthLong() { return body.length; }

        @Override
        public String getHeader(String name) {
            if (name != null && STRIPPED.contains(name.toLowerCase())) return null;
            return super.getHeader(name);
        }

        @Override
        public Enumeration<String> getHeaders(String name) {
            if (name != null && STRIPPED.contains(name.toLowerCase()))
                return Collections.emptyEnumeration();
            return super.getHeaders(name);
        }
    }

    private static final class MethodOverrideRequestWrapper
            extends HttpServletRequestWrapper {

        MethodOverrideRequestWrapper(HttpServletRequest request, String method) {
            super(request);
            this.method = method;
        }

        private final String method;

        @Override
        public String getMethod() {
            return method;
        }

        @Override
        public String getHeader(String name) {
            if (name != null && HEADER_METHOD_OVERRIDE.equalsIgnoreCase(name)) {
                return null;
            }
            return super.getHeader(name);
        }

        @Override
        public Enumeration<String> getHeaders(String name) {
            if (name != null && HEADER_METHOD_OVERRIDE.equalsIgnoreCase(name)) {
                return Collections.emptyEnumeration();
            }
            return super.getHeaders(name);
        }
    }

    private static final class QueryParamOverrideRequestWrapper extends HttpServletRequestWrapper {
        private final Map<String, String[]> mergedParams;
        private final String queryString;

        QueryParamOverrideRequestWrapper(HttpServletRequest request, Map<String, Object> extraParams) {
            super(request);
            Map<String, String[]> base = new HashMap<>(request.getParameterMap());
            Map<String, String[]> merged = new HashMap<>(base);
            StringBuilder qs = new StringBuilder();

            if (extraParams != null) {
                for (Map.Entry<String, Object> entry : extraParams.entrySet()) {
                    if (entry.getKey() == null) {
                        continue;
                    }
                    String value = entry.getValue() == null ? "" : String.valueOf(entry.getValue());
                    merged.put(entry.getKey(), new String[] { value });
                    if (qs.length() > 0) {
                        qs.append('&');
                    }
                    qs.append(entry.getKey()).append('=').append(value);
                }
            }
            this.mergedParams = Collections.unmodifiableMap(merged);
            this.queryString = qs.toString();
        }

        @Override
        public String getParameter(String name) {
            String[] values = mergedParams.get(name);
            return (values == null || values.length == 0) ? null : values[0];
        }

        @Override
        public Map<String, String[]> getParameterMap() {
            return mergedParams;
        }

        @Override
        public Enumeration<String> getParameterNames() {
            return Collections.enumeration(mergedParams.keySet());
        }

        @Override
        public String[] getParameterValues(String name) {
            return mergedParams.get(name);
        }

        @Override
        public String getQueryString() {
            return queryString.isEmpty() ? null : queryString;
        }
    }

    /**
     * Captures the response body so the filter can encrypt it before sending.
     */
    private static final class BodyCapturingResponseWrapper
            extends HttpServletResponseWrapper {

        private final ByteArrayOutputStream captured = new ByteArrayOutputStream();
        private String capturedContentType;
        private int    status = SC_OK;

        BodyCapturingResponseWrapper(HttpServletResponse response) {
            super(response);
        }

        @Override
        public ServletOutputStream getOutputStream() {
            return new DelegatingServletOutputStream(captured);
        }

        @Override
        public PrintWriter getWriter() {
            return new PrintWriter(
                    new OutputStreamWriter(captured, StandardCharsets.UTF_8), true);
        }

        @Override
        public void setContentType(String type) {
            this.capturedContentType = type;
            // Do NOT forward to real response – we'll set our own content-type
            // when writing the (possibly encrypted) body later.
        }

        @Override public void setContentLength(int len)      { /* suppress */ }
        @Override public void setContentLengthLong(long len) { /* suppress */ }

        @Override
        public void setStatus(int sc) {
            this.status = sc;
            super.setStatus(sc);
        }

        @Override
        @SuppressWarnings("deprecation")
        public void setStatus(int sc, String sm) {
            this.status = sc;
            super.setStatus(sc, sm);
        }

        @Override
        public void flushBuffer() {
            // suppress – don't commit the real response early
        }

        byte[]  getCapturedBody()        { return captured.toByteArray(); }
        String  getCapturedContentType() { return capturedContentType; }
        public int getStatus()           { return status; }
    }

    // ---- Servlet I/O helpers ------------------------------------------------

    private static final class DelegatingServletInputStream extends ServletInputStream {
        private final InputStream src;
        DelegatingServletInputStream(InputStream src) { this.src = src; }

        @Override public boolean isFinished() {
            try { return src.available() == 0; } catch (IOException e) { return true; }
        }
        @Override public boolean isReady()                        { return true; }
        @Override public void    setReadListener(ReadListener rl) { /* nop */ }
        @Override public int     read()                 throws IOException { return src.read(); }
        @Override public int     read(byte[] b, int o, int l) throws IOException { return src.read(b, o, l); }
    }

    private static final class DelegatingServletOutputStream extends ServletOutputStream {
        private final OutputStream tgt;
        DelegatingServletOutputStream(OutputStream tgt) { this.tgt = tgt; }

        @Override public boolean isReady()                         { return true; }
        @Override public void    setWriteListener(WriteListener wl){ /* nop */ }
        @Override public void    write(int b)               throws IOException { tgt.write(b); }
        @Override public void    write(byte[] b, int o, int l) throws IOException { tgt.write(b, o, l); }
        @Override public void    flush()                    throws IOException { tgt.flush(); }
    }
}
