package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.service.OpenAiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AiController {

    private final OpenAiService openAiService;

    @GetMapping("/fact")
    public ResponseEntity<?> getDailyFact() {
        String fact = openAiService.getDailyFitnessFact();
        return ResponseEntity.ok(Map.of("fact", fact));
    }
}