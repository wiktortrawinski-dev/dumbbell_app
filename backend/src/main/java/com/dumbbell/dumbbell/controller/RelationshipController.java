package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.UserRepository;
import com.dumbbell.dumbbell.service.RelationshipService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/relationships")
public class RelationshipController {

    private final RelationshipService relationshipService;
    private final UserRepository userRepository;

    public RelationshipController(RelationshipService relationshipService, UserRepository userRepository) {
        this.relationshipService = relationshipService;
        this.userRepository = userRepository;
    }

    // Metoda pomocnicza do wyciągania ID zalogowanego użytkownika
    private Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        User currentUser = userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new RuntimeException("Zalogowany użytkownik nie znaleziony"));
        return currentUser.getUserId();
    }

    @PostMapping("/follow/{userId}")
    public ResponseEntity<?> followUser(@PathVariable Long userId) {
        Long currentUserId = getCurrentUserId();

        relationshipService.followUser(currentUserId, userId);
        return ResponseEntity.ok("Zaobserwowano użytkownika");
    }

    @PostMapping("/unfollow/{userId}")
    public ResponseEntity<?> unfollowUser(@PathVariable Long userId) {
        Long currentUserId = getCurrentUserId();

        relationshipService.unfollowUser(currentUserId, userId);
        return ResponseEntity.ok("Przestano obserwować użytkownika");
    }
}