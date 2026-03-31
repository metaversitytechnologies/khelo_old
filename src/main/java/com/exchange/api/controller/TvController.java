package com.exchange.api.controller;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class TvController {

    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping(value = "/dtv/{eventId}", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> getDtvHtml(@PathVariable Integer eventId) {


        String url = "https://gold3patti.biz/frame/?channel="+eventId;

        HttpHeaders headers = new HttpHeaders();
        headers.set("accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,/;q=0.8,application/signed-exchange;v=b3;q=0.7");
        headers.set("accept-language", "en-US,en;q=0.9,und;q=0.8,hi;q=0.7");
        headers.set("referer", "https://7wickets.co/");
        headers.set("user-agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/144.0.0.0 Safari/537.36");
        headers.set("sec-fetch-dest", "iframe");
        headers.set("sec-fetch-mode", "navigate");
        headers.set("sec-fetch-site", "cross-site");
        headers.set("upgrade-insecure-requests", "1");

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<String> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                String.class
        );

        // 👇 browser ko bol rahe hain: ye HTML hai
        HttpHeaders responseHeaders = new HttpHeaders();
        responseHeaders.setContentType(MediaType.TEXT_HTML);

        return new ResponseEntity<>(
                response.getBody(),
                responseHeaders,
                HttpStatus.OK
        );
    }
}