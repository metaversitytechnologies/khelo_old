package com.exchange.api.controller;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import java.util.*;

@RestController
public class GrandexchProxyController {

    private final RestTemplate restTemplate = new RestTemplate();

    // Hardcoded credentials (for demo only)
    private static final String LOGIN_URL = "https://grandexch.com/api/auth/login";
    private static final String CASINO_URL = "https://grandexch.com/casino/teen20";
    private static final String USERNAME = "ZSHAK100";
    private static final String PASSWORD = "Koimoi@1234";

    @GetMapping(value = "/api/grandexch-casino-proxy", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> getGrandexchCasino() {
        // 1. Login and get session cookies
        HttpHeaders loginHeaders = new HttpHeaders();
        loginHeaders.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        loginHeaders.set("referer", "https://grandexch.com/");
        loginHeaders.set("origin", "https://grandexch.com");
        loginHeaders.set("user-agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/144.0.0.0 Safari/537.36");

        MultiValueMap<String, String> loginForm = new LinkedMultiValueMap<>();
        loginForm.add("username", USERNAME);
        loginForm.add("password", PASSWORD);

        HttpEntity<MultiValueMap<String, String>> loginEntity = new HttpEntity<>(loginForm, loginHeaders);
        ResponseEntity<String> loginResponse = restTemplate.exchange(
                LOGIN_URL,
                HttpMethod.POST,
                loginEntity,
                String.class
        );

        // 2. Extract cookies from login response
        List<String> cookies = loginResponse.getHeaders().get("Set-Cookie");
        String cookieHeader = "";
        if (cookies != null) {
            StringBuilder sb = new StringBuilder();
            for (String c : cookies) {
                String v = c.split(";", 2)[0];
                sb.append(v).append("; ");
            }
            cookieHeader = sb.toString();
        }

        // 3. Fetch the casino page with cookies
        HttpHeaders casinoHeaders = new HttpHeaders();
        casinoHeaders.set("cookie", cookieHeader);
        casinoHeaders.set("referer", "https://grandexch.com/");
        casinoHeaders.set("origin", "https://grandexch.com");
        casinoHeaders.set("user-agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/144.0.0.0 Safari/537.36");
        casinoHeaders.set("accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");

        HttpEntity<Void> casinoEntity = new HttpEntity<>(casinoHeaders);
        ResponseEntity<String> casinoResponse = restTemplate.exchange(
                CASINO_URL,
                HttpMethod.GET,
                casinoEntity,
                String.class
        );

        String html = casinoResponse.getBody();
        if (html != null) {
            // Inject <base> tag for relative assets
            html = html.replace("<head>", "<head><base href=\"https://grandexch.com/casino/teen20\">");
        }

        HttpHeaders responseHeaders = new HttpHeaders();
        responseHeaders.setContentType(MediaType.TEXT_HTML);

        return new ResponseEntity<>(html, responseHeaders, HttpStatus.OK);
    }
}