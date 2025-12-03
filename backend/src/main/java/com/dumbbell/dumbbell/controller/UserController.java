package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.dto.UserProfile;
import com.dumbbell.dumbbell.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<UserProfile> getCurrentUser(Authentication authentication) {
        String username = authentication.getName();
        UserProfile userProfile = userService.getUserProfile(username);
        return ResponseEntity.ok(userProfile);
    }
}