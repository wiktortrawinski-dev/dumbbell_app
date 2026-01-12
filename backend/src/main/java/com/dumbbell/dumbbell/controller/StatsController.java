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

    @GetMapping("/{userId}")
    public ResponseEntity<StatsResponse> getUserStats(@PathVariable Long userId) {

        StatsResponse stats = statsService.calculateUserStats(userId);

        return ResponseEntity.ok(stats);
    }
}