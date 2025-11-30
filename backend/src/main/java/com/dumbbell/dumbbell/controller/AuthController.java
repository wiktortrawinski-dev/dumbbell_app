package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.dumbbell.dumbbell.dto.RegisterRequest;
import com.dumbbell.dumbbell.dto.LoginRequest;


//kontroler
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }


    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequest request) {
        try {
            authService.registerUser(request);
            return new ResponseEntity<>("Udało się pomyślnie zarejestrować", HttpStatus.CREATED);

        } catch (IllegalStateException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST); //user juz istnieje

        } catch (Exception e) {
            return new ResponseEntity<>("Wystąpił nieoczekiwany bład serwera", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest request) {
        try {
            String responseMessage = authService.loginUser(request);

            return new ResponseEntity<>(responseMessage, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.UNAUTHORIZED);
        } catch (Exception e) {
            return new ResponseEntity<>("Wystąpił nieoczekiwany bład serwera", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}