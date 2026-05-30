package com.exchange.api.controller;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
public class CasinoProxyController {

    private final RestTemplate restTemplate = new RestTemplate();

        @GetMapping(value = "/api/casino-proxy", produces = MediaType.TEXT_HTML_VALUE)
        public ResponseEntity<String> getCasinoIframe(@RequestParam("id") String id, javax.servlet.http.HttpServletRequest request) {


        String url = "https://casino.loki7exch.com/route/?id=" + id;

        // Try to bypass domain check by faking referer/origin and adding X-Forwarded headers
        HttpHeaders headers = new HttpHeaders();
        headers.set("accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
        headers.set("accept-language", "en-US,en;q=0.9");
        headers.set("referer", "https://khelo7.com/");
        headers.set("origin", "https://khelo7.com");
        headers.set("X-Forwarded-Host", "khelo7.com");
        headers.set("X-Forwarded-For", "1.1.1.1");
        headers.set("user-agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/144.0.0.0 Safari/537.36");
        headers.set("sec-fetch-dest", "iframe");
        headers.set("sec-fetch-mode", "navigate");
        headers.set("sec-fetch-site", "cross-site");

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<String> response = restTemplate.exchange(
            url,
            HttpMethod.GET,
            entity,
            String.class
        );

        String html = response.getBody();
        if (html != null) {
            // Inject <base> tag so relative paths (Player_files/...) resolve to casino server
            html = html.replace("<head>",
                "<head><base href=\"https://casino.loki7exch.com/route/\">");

            // Do NOT intercept WebSocket — let browser connect directly to casinosocket.loki7exch.com
            // Backend proxy cannot pass Cloudflare's TLS fingerprint check (520 error).
            // Browser's native WebSocket handshake is accepted by the upstream server directly.
        }

        HttpHeaders responseHeaders = new HttpHeaders();
        responseHeaders.setContentType(MediaType.TEXT_HTML);

        return new ResponseEntity<>(html, responseHeaders, HttpStatus.OK);
        }
}
