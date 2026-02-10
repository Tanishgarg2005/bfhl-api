package com.example.bfhl_api.util;

import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import java.util.*;

public class AiUtil {

    private static final String API_KEY = System.getenv("GEMINI_API_KEY");
    private static final String URL =
        "https://generativelanguage.googleapis.com/v1beta/models/gemini-pro:generateContent?key=";

    public static String ask(String question) {

        if (API_KEY == null)
            throw new RuntimeException("API key missing");

        RestTemplate rt = new RestTemplate();

        Map<String, Object> body = Map.of(
            "contents", List.of(
                Map.of("parts", List.of(Map.of("text", question)))
            )
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> req =
            new HttpEntity<>(body, headers);

        ResponseEntity<Map> res =
            rt.postForEntity(URL + API_KEY, req, Map.class);

        Map<String, Object> resp = (Map<String, Object>) ((List<?>)
            res.getBody().get("candidates")).get(0);

        Map<String, Object> content =
            (Map<String, Object>) resp.get("content");

        List<?> parts = (List<?>) content.get("parts");

        return ((Map<?, ?>) parts.get(0)).get("text")
                .toString().split("\\s+")[0];
    }
}
