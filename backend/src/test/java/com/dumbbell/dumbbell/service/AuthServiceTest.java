package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.dto.LoginRequest;
import com.dumbbell.dumbbell.dto.RegisterRequest;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthService authService;

    @Test
    void registerUser_ShouldSaveUser_WhenDataIsUnique() {
        RegisterRequest request = new RegisterRequest("newUser", "test@email.com", "password123");
        when(userRepository.existsByUsername(request.username())).thenReturn(false);
        when(userRepository.existsByEmailAddress(request.email())).thenReturn(false);
        when(passwordEncoder.encode(request.password())).thenReturn("encodedPassword");

        User savedUser = User.builder()
                .username(request.username())
                .passwordHash("encodedPassword")
                .build();
        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        User result = authService.registerUser(request);
        assertNotNull(result);
        assertEquals("newUser", result.getUsername());
        verify(passwordEncoder).encode("password123");
        verify(userRepository).save(any(User.class));
    }

    @Test
    void registerUser_ShouldThrowException_WhenUsernameExists() {
        RegisterRequest request = new RegisterRequest("existingUser", "test@email.com", "password");
        when(userRepository.existsByUsername("existingUser")).thenReturn(true);

        assertThrows(IllegalStateException.class, () -> authService.registerUser(request));
        verify(userRepository, never()).save(any());
    }

    @Test
    void loginUser_ShouldReturnToken_WhenCredentialsAreValid() {
        LoginRequest request = new LoginRequest("validUser", "correctPassword");
        User user = User.builder()
                .username("validUser")
                .passwordHash("hashedPassword")
                .build();

        when(userRepository.findByUsername("validUser")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("correctPassword", "hashedPassword")).thenReturn(true);
        when(jwtService.generateToken("validUser")).thenReturn("mocked-jwt-token");

        String token = authService.loginUser(request);
        assertNotNull(token);
        assertEquals("mocked-jwt-token", token);
    }

    @Test
    void loginUser_ShouldThrowException_WhenPasswordIsIncorrect() {
        LoginRequest request = new LoginRequest("validUser", "wrongPassword");
        User user = User.builder()
                .username("validUser")
                .passwordHash("hashedPassword")
                .build();

        when(userRepository.findByUsername("validUser")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("wrongPassword", "hashedPassword")).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> authService.loginUser(request));
        verify(jwtService, never()).generateToken(anyString());
    }
}