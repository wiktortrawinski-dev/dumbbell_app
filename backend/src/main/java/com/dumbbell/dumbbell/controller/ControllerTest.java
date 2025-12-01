

package com.dumbbell.dumbbell.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class ControllerTest {

    @GetMapping("/secured")
    public ResponseEntity<String> getSecuredData(Authentication authentication) {

        String username = authentication.getName();

        return ResponseEntity.ok("Witaj, " + username + "! Dostęp do chronionego zasobu powiódł się.");
    }
}