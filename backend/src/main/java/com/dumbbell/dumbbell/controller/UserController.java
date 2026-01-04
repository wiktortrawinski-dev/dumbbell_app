package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.dto.UserProfile;
import com.dumbbell.dumbbell.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.Map;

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

    @PutMapping("/me/bio")
    public ResponseEntity<?> updateBio(Authentication authentication, @RequestBody Map<String, String> request) {
        String newBio = request.get("bio");

        if (newBio != null && newBio.length() > 200) {
            return ResponseEntity.badRequest().body("Bio jest za długie (max 200 znaków)");
        }
        userService.updateUserBio(authentication.getName(), newBio);

        return ResponseEntity.ok().build();
    }

    @PutMapping("/me/password")
    public ResponseEntity<?> changePassword(Authentication authentication, @RequestBody Map<String, String> request){
        String username = authentication.getName();
        String currentPassword = request.get("currentPassword");
        String newPassword = request.get("newPassword");

        try {
            userService.changeUserPassword(username, currentPassword, newPassword);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}