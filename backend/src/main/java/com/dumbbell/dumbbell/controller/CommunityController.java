package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.dto.CommunityPageResponse;
import com.dumbbell.dumbbell.dto.WorkoutFeedResponse;
import com.dumbbell.dumbbell.service.CommunityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/community")
@RequiredArgsConstructor
public class CommunityController {

    private final CommunityService communityService;

    // Endpoint: GET http://localhost:8080/api/community/feed
    @GetMapping("/feed")
    public ResponseEntity<CommunityPageResponse> getCommunityPage() {

        // Hardcoded id for now until jwt
        Long currentUserId = 1L;

        CommunityPageResponse communityPage = communityService.getCommunityPage(currentUserId);

        return ResponseEntity.ok(communityPage);
    }
}