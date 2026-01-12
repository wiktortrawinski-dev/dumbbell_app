package com.dumbbell.dumbbell.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OpenAiService {

    @Value("${openai.api.key}")
    private String apiKey;

    private final String OPENAI_URL = "https://api.openai.com/v1/chat/completions";
    private final RestTemplate restTemplate = new RestTemplate();

    private String cachedFact = "";
    private LocalDate lastFetchDate = null;

    public String getDailyFitnessFact() {
        LocalDate today = LocalDate.now();

        if (lastFetchDate != null && lastFetchDate.equals(today) && !cachedFact.isEmpty()) {
            return cachedFact;
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + apiKey);

        String prompt = "Provide one short, scientific, and interesting fact about strength training, diet, or a healthy lifestyle. Answer only with the content of the fact in English, maximum 2 sentences.";

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", "gpt-3.5-turbo");
        requestBody.put("messages", List.of(
                Map.of("role", "user", "content", prompt)
        ));
        requestBody.put("temperature", 0.7);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        try {
            ResponseEntity<Map> response = restTemplate.postForEntity(OPENAI_URL, entity, Map.class);

            Map<String, Object> body = response.getBody();
            if (body != null && body.containsKey("choices")) {
                List<Map<String, Object>> choices = (List<Map<String, Object>>) body.get("choices");
                if (!choices.isEmpty()) {
                    Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
                    String content = (String) message.get("content");

                    this.cachedFact = content;
                    this.lastFetchDate = today;

                    return content;
                }
            }
            return "Pamiętaj o nawodnieniu!";
        } catch (Exception e) {
            e.printStackTrace();
            if (!cachedFact.isEmpty()) {
                return cachedFact;
            }
            return "Nie udało się pobrać ciekawostki. Idź poćwiczyć!";
        }
    }
}