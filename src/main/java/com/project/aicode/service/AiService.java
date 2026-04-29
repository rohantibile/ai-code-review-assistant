package com.project.aicode.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
public class AiService {

    private final WebClient webClient;
    private final String apiKey;

    public AiService(@Value("${gemini.api.key}") String apiKey) {
        if (apiKey == null || apiKey.isEmpty()) {
            throw new RuntimeException("API key is missing! Set openai.api.key");
        }
        
        this.apiKey = apiKey;
        this.webClient = WebClient.builder()
                .baseUrl("https://generativelanguage.googleapis.com")
                .build();
    }

    public String getCodeReview(String code, String language) {

        String prompt = "Act as a senior developer. Review the following " + language + " code and provide:\n"
        + "1. Bugs\n2. Improvements\n3. Best Practices\n\nCode:\n" + code;

        Map<String, Object> requestBody = Map.of(
            "contents", java.util.List.of(
                Map.of("parts", java.util.List.of(
                    Map.of("text", prompt)
                ))
            )
        );

        System.out.println(requestBody);

        return webClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path("/v1beta/models/gemini-2.5-flash:generateContent")
                        .queryParam("key", apiKey)
                        .build())
                .header("Content-Type", "application/json")
                .bodyValue(Map.of(
                        "contents", java.util.List.of(
                                Map.of("parts", java.util.List.of(
                                        Map.of("text", prompt))))))
                .retrieve()
                .bodyToMono(Map.class)
                .map(response -> {
                    var candidates = (java.util.List<Map<String, Object>>) response.get("candidates");
                    var content = (Map<String, Object>) candidates.get(0).get("content");
                    var parts = (java.util.List<Map<String, Object>>) content.get("parts");
                    return parts.get(0).get("text").toString();
                })
                .block();
    }
}