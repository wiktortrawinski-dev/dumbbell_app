package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.entity.PasswordResetToken;
import com.dumbbell.dumbbell.repository.PasswordResetTokenRepository;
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
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.LocalDateTime;
import java.util.Random;
@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;
    private final UserRepository userRepository;
    private final PasswordResetTokenRepository tokenRepository; // Musisz stworzyć to repo
    private final JavaMailSender mailSender;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthService authService, UserRepository userRepository,
                          PasswordResetTokenRepository tokenRepository,
                          JavaMailSender mailSender, PasswordEncoder passwordEncoder) {
        this.authService = authService;
        this.userRepository = userRepository;
        this.tokenRepository = tokenRepository;
        this.mailSender = mailSender;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        return userRepository.findByEmailAddress(email).map(user -> {
            // Generuj 6-cyfrowy kod
            String code = String.format("%06d", new Random().nextInt(1000000));

            // Zapisz/Zaktualizuj token w bazie
            PasswordResetToken resetToken = tokenRepository.findByUser(user)
                    .orElse(new PasswordResetToken());
            resetToken.setToken(code);
            resetToken.setUser(user);
            resetToken.setExpiryDate(LocalDateTime.now().plusMinutes(15));
            tokenRepository.save(resetToken);

            // Wyślij maila
            sendEmail(user.getEmailAddress(), code);

            return ResponseEntity.ok(Map.of("message", "Kod został wysłany na Twój e-mail."));
        }).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Nie znaleziono użytkownika z tym mailem.")));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody Map<String, String> request) {
        String code = request.get("token");
        String newPassword = request.get("newPassword");

        return tokenRepository.findByToken(code).map(resetToken -> {
            if (resetToken.getExpiryDate().isBefore(LocalDateTime.now())) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", "Kod wygasł."));
            }

            User user = resetToken.getUser();
            user.setPasswordHash(passwordEncoder.encode(newPassword));
            userRepository.save(user);
            tokenRepository.delete(resetToken); // Usuń kod po użyciu

            return ResponseEntity.ok(Map.of("message", "Hasło zostało pomyślnie zmienione."));
        }).orElse(ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", "Nieprawidłowy kod.")));
    }

    private void sendEmail(String to, String code) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Kod do resetowania hasła");
        message.setText("Twój kod resetujący to: " + code + "\nKod jest ważny przez 15 minut.");
        mailSender.send(message);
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