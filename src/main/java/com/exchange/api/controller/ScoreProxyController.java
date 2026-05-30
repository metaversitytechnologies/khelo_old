package com.exchange.api.controller;

import org.springframework.http.*;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
public class ScoreProxyController {

    private static final String SCORE_TRESTING_ORIGIN = "https://score.tresting.com";

    private final RestTemplate restTemplate;

    public ScoreProxyController() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(10000);
        factory.setReadTimeout(15000);
        this.restTemplate = new RestTemplate(factory);
    }

    private static final String GETSCOREDATA_ORIGIN = "https://getscoredata.com";
    private static final String REFERER = "https://khelo7.com/";
    private static final String ORIGIN = "https://khelo7.com";
    private static final String UA = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/144.0.0.0 Safari/537.36";

    private HttpHeaders buildProxyHeaders(String accept) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("accept", accept);
        headers.set("accept-language", "en-US,en;q=0.9");
        headers.set("referer", REFERER);
        headers.set("origin", ORIGIN);
        headers.set("user-agent", UA);
        headers.set("sec-fetch-dest", "iframe");
        headers.set("sec-fetch-mode", "navigate");
        headers.set("sec-fetch-site", "cross-site");
        headers.set("upgrade-insecure-requests", "1");
        return headers;
    }

    // ── Main HTML page proxy: /score/{key}/{eventId} ──
    @GetMapping(value = "/score/{key}/{eventId}", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> getScoreData(@PathVariable String key, @PathVariable String eventId) {

        if (!key.matches("[a-f0-9]+") || !eventId.matches("[0-9]+")) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        String url = GETSCOREDATA_ORIGIN + "/score/" + key + "/" + eventId;
        HttpHeaders headers = buildProxyHeaders("text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
        HttpEntity<Void> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
            String html = response.getBody();

            if (html != null) {
                // Rewrite absolute URLs to getscoredata.com so they go through our proxy
                html = html.replace("https://getscoredata.com/", "/gsd-proxy/");
                html = html.replace("http://getscoredata.com/", "/gsd-proxy/");
                // Rewrite <base href="/"> to our proxy prefix
                html = html.replace("<base href=\"/\">", "<base href=\"/gsd-proxy/\">");
                html = html.replace("<base href='/'>", "<base href='/gsd-proxy/'>");
                // Rewrite root-relative src/href like src="/devtools.js" -> src="/gsd-proxy/devtools.js"
                html = html.replaceAll("(src|href|action)=\"/(?!gsd-proxy/)", "$1=\"/gsd-proxy/");
                html = html.replaceAll("(src|href|action)='/(?!gsd-proxy/)", "$1='/gsd-proxy/");
                // Bypass iframe-only check: the app checks window.self !== window.top
                // and redirects to google.com if opened directly. Trick it by overriding
                // window.top to not equal window.self before the app boots.
                html = html.replace("<body>",
                    "<body><script>Object.defineProperty(window,'top',{get:function(){return {}}})</script>");
            }

            HttpHeaders responseHeaders = new HttpHeaders();
            responseHeaders.setContentType(MediaType.TEXT_HTML);
            return new ResponseEntity<>(html, responseHeaders, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Error fetching score data", HttpStatus.BAD_GATEWAY);
        }
    }

    // ── Generic resource proxy: /gsd-proxy/** (JS, CSS, images, API, video etc.) ──
    @GetMapping(value = "/gsd-proxy/**")
    public ResponseEntity<byte[]> proxyGetScoreDataResource(HttpServletRequest request) {
        String path = request.getRequestURI();
        // Strip /gsd-proxy prefix
        if (path.startsWith("/gsd-proxy/")) {
            path = path.substring("/gsd-proxy/".length());
        } else if (path.startsWith("/gsd-proxy")) {
            path = path.substring("/gsd-proxy".length());
        }
        String queryString = request.getQueryString();
        String targetUrl = GETSCOREDATA_ORIGIN + "/" + path;
        if (queryString != null && !queryString.isEmpty()) {
            targetUrl += "?" + queryString;
        }

        HttpHeaders headers = buildProxyHeaders("*/*");
        HttpEntity<Void> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<byte[]> response = restTemplate.exchange(targetUrl, HttpMethod.GET, entity, byte[].class);

            HttpHeaders responseHeaders = new HttpHeaders();
            // Forward content-type from remote
            List<String> contentTypeList = response.getHeaders().get(HttpHeaders.CONTENT_TYPE);
            if (contentTypeList != null && !contentTypeList.isEmpty()) {
                responseHeaders.set(HttpHeaders.CONTENT_TYPE, contentTypeList.get(0));
            }
            // Forward cache headers
            List<String> cacheControl = response.getHeaders().get(HttpHeaders.CACHE_CONTROL);
            if (cacheControl != null && !cacheControl.isEmpty()) {
                responseHeaders.set(HttpHeaders.CACHE_CONTROL, cacheControl.get(0));
            }

            byte[] body = response.getBody();

            // For JS/CSS text resources, rewrite internal getscoredata.com URLs
            String ct = responseHeaders.getFirst(HttpHeaders.CONTENT_TYPE);
            if (ct != null && body != null && (ct.contains("javascript") || ct.contains("css") || ct.contains("html"))) {
                String text = new String(body, java.nio.charset.StandardCharsets.UTF_8);
                text = text.replace("https://getscoredata.com/", "/gsd-proxy/");
                text = text.replace("http://getscoredata.com/", "/gsd-proxy/");
                body = text.getBytes(java.nio.charset.StandardCharsets.UTF_8);
            }

            return new ResponseEntity<>(body, responseHeaders, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.BAD_GATEWAY);
        }
    }

    @PostMapping(value = "/gsd-proxy/**")
    public ResponseEntity<byte[]> proxyPostScoreDataResource(HttpServletRequest request, @RequestBody(required = false) byte[] requestBody) {
        String path = request.getRequestURI();
        if (path.startsWith("/gsd-proxy/")) {
            path = path.substring("/gsd-proxy/".length());
        } else if (path.startsWith("/gsd-proxy")) {
            path = path.substring("/gsd-proxy".length());
        }
        String queryString = request.getQueryString();
        String targetUrl = GETSCOREDATA_ORIGIN + "/" + path;
        if (queryString != null && !queryString.isEmpty()) {
            targetUrl += "?" + queryString;
        }

        HttpHeaders headers = buildProxyHeaders("*/*");
        String reqContentType = request.getContentType();
        if (reqContentType != null) {
            headers.set(HttpHeaders.CONTENT_TYPE, reqContentType);
        }
        HttpEntity<byte[]> entity = new HttpEntity<>(requestBody, headers);

        try {
            ResponseEntity<byte[]> response = restTemplate.exchange(targetUrl, HttpMethod.POST, entity, byte[].class);

            HttpHeaders responseHeaders = new HttpHeaders();
            List<String> contentTypeList = response.getHeaders().get(HttpHeaders.CONTENT_TYPE);
            if (contentTypeList != null && !contentTypeList.isEmpty()) {
                responseHeaders.set(HttpHeaders.CONTENT_TYPE, contentTypeList.get(0));
            }

            return new ResponseEntity<>(response.getBody(), responseHeaders, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.BAD_GATEWAY);
        }
    }

    @GetMapping(value = "/score-tresting-static/**")
    public ResponseEntity<byte[]> proxyScoreTrestingStaticResource(HttpServletRequest request) {
        String path = request.getRequestURI();
        if (path.startsWith("/score-tresting-static/")) {
            path = path.substring("/score-tresting-static/".length());
        } else if (path.startsWith("/score-tresting-static")) {
            path = path.substring("/score-tresting-static".length());
        }

        String queryString = request.getQueryString();
        String targetUrl = SCORE_TRESTING_ORIGIN + "/static/" + path;
        if (queryString != null && !queryString.isEmpty()) {
            targetUrl += "?" + queryString;
        }

        HttpHeaders headers = buildProxyHeaders("*/*");
        HttpEntity<Void> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<byte[]> response = restTemplate.exchange(targetUrl, HttpMethod.GET, entity, byte[].class);

            HttpHeaders responseHeaders = new HttpHeaders();
            List<String> contentTypeList = response.getHeaders().get(HttpHeaders.CONTENT_TYPE);
            if (contentTypeList != null && !contentTypeList.isEmpty()) {
                responseHeaders.set(HttpHeaders.CONTENT_TYPE, contentTypeList.get(0));
            }

            List<String> cacheControl = response.getHeaders().get(HttpHeaders.CACHE_CONTROL);
            if (cacheControl != null && !cacheControl.isEmpty()) {
                responseHeaders.set(HttpHeaders.CACHE_CONTROL, cacheControl.get(0));
            }

            byte[] body = response.getBody();
            String contentType = responseHeaders.getFirst(HttpHeaders.CONTENT_TYPE);
            boolean isTextResource = path.endsWith(".js") || path.endsWith(".css") || path.endsWith(".html")
                    || path.endsWith(".htm") || path.endsWith(".json")
                    || (contentType != null && (contentType.contains("javascript") || contentType.contains("css")
                    || contentType.contains("html") || contentType.contains("json") || contentType.contains("text")));

            if (body != null && isTextResource) {
                String text = new String(body, java.nio.charset.StandardCharsets.UTF_8);
                text = text.replace("/static/", "/score-tresting-static/");
                // Only reroute the checkDomain API call; do not rewrite full scorecache host
                // otherwise Socket.IO namespace can become /scorecache-proxy and fail.
                text = text.replace("https://scorecache.tresting.com/v1/apiCalls/checkDomain", "/scorecache-proxy/v1/apiCalls/checkDomain");
                text = text.replace("http://scorecache.tresting.com/v1/apiCalls/checkDomain", "/scorecache-proxy/v1/apiCalls/checkDomain");
                text = text.replace("//scorecache.tresting.com/v1/apiCalls/checkDomain", "/scorecache-proxy/v1/apiCalls/checkDomain");
                text = text.replace("https://scorecache.tresting.com/v1/apiCalls/checkDomain?apiType=scoreStream&domain=", "/scorecache-proxy/v1/apiCalls/checkDomain?apiType=scoreStream&domain=");
                text = text.replace("http://scorecache.tresting.com/v1/apiCalls/checkDomain?apiType=scoreStream&domain=", "/scorecache-proxy/v1/apiCalls/checkDomain?apiType=scoreStream&domain=");
                body = text.getBytes(java.nio.charset.StandardCharsets.UTF_8);
            }

            return new ResponseEntity<>(body, responseHeaders, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.BAD_GATEWAY);
        }
    }

    private static final String SCORECACHE_ORIGIN = "https://scorecache.tresting.com";

    /**
     * Proxy for scorecache.tresting.com — always sends domain=khelo7.com upstream.
     */
    @GetMapping(value = "/scorecache-proxy/**")
    public ResponseEntity<byte[]> proxyScoreCacheApi(HttpServletRequest request) {
        String path = request.getRequestURI();
        if (path.startsWith("/scorecache-proxy/")) {
            path = path.substring("/scorecache-proxy/".length());
        } else if (path.startsWith("/scorecache-proxy")) {
            path = path.substring("/scorecache-proxy".length());
        }

        String queryString = request.getQueryString();
        if (queryString == null || queryString.isEmpty()) {
            queryString = "domain=khelo7.com";
        } else if (queryString.contains("domain=")) {
            queryString = queryString.replaceAll("domain=[^&]*", "domain=khelo7.com");
        } else {
            queryString = queryString + "&domain=khelo7.com";
        }

        String targetUrl = SCORECACHE_ORIGIN + "/" + path + "?" + queryString;
        System.out.println("[scorecache-proxy] -> " + targetUrl);
        HttpHeaders headers = new HttpHeaders();
        headers.set("accept", "*/*");
        headers.set("origin", "https://khelo7.com");
        headers.set("referer", "https://khelo7.com/");
        headers.set("user-agent", UA);
        HttpEntity<Void> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<byte[]> response = restTemplate.exchange(targetUrl, HttpMethod.GET, entity, byte[].class);

            HttpHeaders responseHeaders = new HttpHeaders();
            List<String> contentTypeList = response.getHeaders().get(HttpHeaders.CONTENT_TYPE);
            if (contentTypeList != null && !contentTypeList.isEmpty()) {
                responseHeaders.set(HttpHeaders.CONTENT_TYPE, contentTypeList.get(0));
            }
            responseHeaders.set("Access-Control-Allow-Origin", "*");

            return new ResponseEntity<>(response.getBody(), responseHeaders, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.BAD_GATEWAY);
        }
    }

    @GetMapping(value = "/socket-iframe-5/{crex}/{eventId}", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> getScoreIframe(@PathVariable String crex, @PathVariable String eventId) {

        String url = "https://score.tresting.com/socket-iframe-5/" + crex + "/" + eventId;

        HttpHeaders headers = buildProxyHeaders("text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<String> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                String.class
        );

        String html = response.getBody();
        if (html != null) {
            html = html.replace("/static/", "/score-tresting-static/");
            // Only reroute checkDomain API; keep other scorecache URLs untouched.
            html = html.replace("https://scorecache.tresting.com/v1/apiCalls/checkDomain", "/scorecache-proxy/v1/apiCalls/checkDomain");
            html = html.replace("http://scorecache.tresting.com/v1/apiCalls/checkDomain", "/scorecache-proxy/v1/apiCalls/checkDomain");
            html = html.replace("//scorecache.tresting.com/v1/apiCalls/checkDomain", "/scorecache-proxy/v1/apiCalls/checkDomain");
            html = html.replace("https://scorecache.tresting.com/v1/apiCalls/checkDomain?apiType=scoreStream&domain=", "/scorecache-proxy/v1/apiCalls/checkDomain?apiType=scoreStream&domain=");
            html = html.replace("http://scorecache.tresting.com/v1/apiCalls/checkDomain?apiType=scoreStream&domain=", "/scorecache-proxy/v1/apiCalls/checkDomain?apiType=scoreStream&domain=");
        }

        HttpHeaders responseHeaders = new HttpHeaders();
        responseHeaders.setContentType(MediaType.TEXT_HTML);

        return new ResponseEntity<>(
                html,
                responseHeaders,
                HttpStatus.OK
        );
    }
}
