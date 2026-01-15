package com.dumbbell.dumbbell.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OpenAiServiceTest {

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private OpenAiService openAiService;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(openAiService, "restTemplate", restTemplate);
        ReflectionTestUtils.setField(openAiService, "apiKey", "test-api-key");
    }

    @Test
    void getDailyFitnessFact() {
        String expectedFact = "Strength training increases bone density.";

        Map<String, Object> message = Map.of("content", expectedFact);
        Map<String, Object> choice = Map.of("message", message);
        Map<String, Object> responseBody = Map.of("choices", List.of(choice));

        ResponseEntity<Map> responseEntity = ResponseEntity.ok(responseBody);

        when(restTemplate.postForEntity(anyString(), any(HttpEntity.class), eq(Map.class)))
                .thenReturn(responseEntity);

        String result = openAiService.getDailyFitnessFact();

        assertEquals(expectedFact, result);

        String cachedResult = openAiService.getDailyFitnessFact();
        assertEquals(expectedFact, cachedResult);

        verify(restTemplate, times(1)).postForEntity(anyString(), any(HttpEntity.class), eq(Map.class));
    }
}