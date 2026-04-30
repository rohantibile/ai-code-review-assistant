package com.project.aicode.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.*;

@Service
public class AiService {

    private final WebClient webClient;
    private final String apiKey;

    public AiService(@Value("${gemini.api.key}") String apiKey) {
        if (apiKey == null || apiKey.isEmpty()) {
            throw new RuntimeException("API key is missing! Set gemini.api.key");
        }

        this.apiKey = apiKey;
        this.webClient = WebClient.builder()
                .baseUrl("https://generativelanguage.googleapis.com/v1beta")
                .build();
    }

    public String getCodeReview(String code, String language) {

        String prompt = "Act as a senior developer. Review the following "
                + language + " code:\n" + code;

        Map<String, Object> requestBody = Map.of(
                "contents", List.of(
                        Map.of("parts", List.of(
                                Map.of("text", prompt)))));

        String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key="
                + apiKey;

        for (int i = 0; i < 3; i++) {
            try {
                return webClient.post()
                        .uri(url)
                        .header("Content-Type", "application/json")
                        .bodyValue(requestBody)
                        .retrieve()
                        .bodyToMono(Map.class)
                        .map(response -> {
                            var candidates = (List<Map<String, Object>>) response.get("candidates");
                            var content = (Map<String, Object>) candidates.get(0).get("content");
                            var parts = (List<Map<String, Object>>) content.get("parts");
                            return parts.get(0).get("text").toString();
                        })
                        .block();
            } catch (Exception e) {
                System.out.println("Retrying... attempt " + (i + 1));
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ignored) {
                }
            }
        }

        throw new RuntimeException("AI service unavailable after retries");
    }
}