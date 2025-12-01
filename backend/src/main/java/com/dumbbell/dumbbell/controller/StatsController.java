package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.dto.StatsResponse;
import com.dumbbell.dumbbell.service.StatsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;

// Używamy adnotacji @RestController do zdefiniowania kontrolera REST API
@RestController
@RequestMapping("/api/stats") // Ustawiamy GŁÓWNY ADRES API
@RequiredArgsConstructor
public class StatsController {

    // Wstrzykujemy (automatycznie łączymy) stworzony przez nas serwis
    private final StatsService statsService;

    // Ta metoda obsłuży zapytanie HTTP GET na adres /api/stats
    @GetMapping
    public ResponseEntity<StatsResponse> getUserStats() {

        // --- UWAGA NA ID UŻYTKOWNIKA ---
        // Ponieważ nie mamy jeszcze uwierzytelniania, używamy stałego ID użytkownika (1L) do testów.
        // W prawdziwym projekcie ID powinno być pobrane z sesji lub tokenu JWT.
        Long testUserId = 1L;

        // Wywołujemy logikę serwisu, która oblicza statystyki
        StatsResponse stats = statsService.calculateUserStats(testUserId);

        // Zwracamy odpowiedź HTTP z kodem 200 (OK) i danymi JSON
        return ResponseEntity.ok(stats);
    }
}