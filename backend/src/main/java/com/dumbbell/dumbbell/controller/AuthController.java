package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.dumbbell.dumbbell.dto.RegisterRequest;
import com.dumbbell.dumbbell.dto.LoginRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import java.util.HashMap;
import java.util.Map;
//kontroler
@RestController
@RequestMapping("/auth")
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
            String responseMessage = authService.loginUser(request);

            return new ResponseEntity<>(responseMessage, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.UNAUTHORIZED);
        } catch (Exception e) {
            return new ResponseEntity<>("Wystąpił nieoczekiwany bład serwera", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}