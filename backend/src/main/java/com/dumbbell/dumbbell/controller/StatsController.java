package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.dto.StatsResponse;
import com.dumbbell.dumbbell.service.StatsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*; // Tu jest PathVariable
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/stats")
@RequiredArgsConstructor
@CrossOrigin
public class StatsController {

    private final StatsService statsService;

    // ZMIANA 1: Dodajemy "/{userId}" w nawiasie - to mówi Springowi:
    // "Czekaj na liczbę po ukośniku, np. /api/stats/5"
    @GetMapping("/{userId}")
    public ResponseEntity<StatsResponse> getUserStats(@PathVariable Long userId) {

        // ZMIANA 2: Usuwamy sztywne ID (Long testUserId = 1L)
        // ZMIANA 3: Przekazujemy do serwisu to ID, które przyszło z adresu URL
        StatsResponse stats = statsService.calculateUserStats(userId);

        return ResponseEntity.ok(stats);
    }
}