package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.dumbbell.dumbbell.dto.RegisterRequest;
import com.dumbbell.dumbbell.dto.LoginRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import java.util.HashMap;
import java.util.Map;
import com.dumbbell.dumbbell.repository.UserRepository;
import com.dumbbell.dumbbell.entity.User;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;
    private final UserRepository userRepository;

    public AuthController(AuthService authService, UserRepository userRepository) {
        this.authService = authService;
        this.userRepository = userRepository;
    }


    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody RegisterRequest request) {
        try {
            authService.registerUser(request);
            return new ResponseEntity<>("Udało się pomyślnie zarejestrować", HttpStatus.CREATED);

        } catch (IllegalStateException e) {

            Map<String, Object> body = new HashMap<>();
            body.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).body(body);

        } catch (DataIntegrityViolationException e) {

            Map<String, Object> body = new HashMap<>();
            body.put("message", "Użytkownik lub e-mail może już istnieć.");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
        }catch (Exception e) {

            System.err.println("Nieoczekiwany błąd serwera: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Wystąpił nieoczekiwany błąd serwera.");
        }

    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest request) {
        try {
            String token = authService.loginUser(request);
            User user = userRepository.findByUsername(request.getUsername()).orElseThrow(() -> new RuntimeException("Nieznaleziono użytkownika"));
            Map<String, Object> responseBody = new HashMap<>();
            responseBody.put("token", token);
            responseBody.put("message", "Logowanie udane!");
            responseBody.put("user", user);

            return ResponseEntity.ok(responseBody);

        } catch (IllegalArgumentException e) {

            Map<String, Object> body = new HashMap<>();
            body.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(body);
        } catch (Exception e) {
            System.err.println("Nieoczekiwany błąd logowania: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Wystąpił nieoczekiwany błąd serwera.");
        }
    }
}