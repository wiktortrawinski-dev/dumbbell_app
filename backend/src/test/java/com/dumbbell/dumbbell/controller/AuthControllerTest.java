package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.dto.LoginRequest;
import com.dumbbell.dumbbell.dto.RegisterRequest;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.PasswordResetTokenRepository;
import com.dumbbell.dumbbell.repository.UserRepository;
import com.dumbbell.dumbbell.service.AuthService;
import com.dumbbell.dumbbell.service.JwtService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuthController.class)
@AutoConfigureMockMvc(addFilters = false)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper; // zamiana obiektów Java na JSON

    @MockBean
    private AuthService authService;

    @MockBean
    private UserRepository userRepository;

    @MockBean
    private JwtService jwtService;

    @MockBean
    private UserDetailsService userDetailsService;

    @MockBean
    private PasswordResetTokenRepository passwordResetTokenRepository;

    @MockBean
    private org.springframework.mail.javamail.JavaMailSender javaMailSender;

    @MockBean
    private org.springframework.security.crypto.password.PasswordEncoder passwordEncoder;

    @Test
    void registerUser_ShouldReturnCreated() throws Exception {
        // GIVEN
        RegisterRequest request = new RegisterRequest(
                "testuser",
                "test@gmail.com",
                "Password123!"
        );

        // WHEN & THEN
        mockMvc.perform(post("/auth/register")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(content().string("Udało się pomyślnie zarejestrować"));
    }

    @Test
    void loginUser_ShouldReturnTokenAndUserData() throws Exception {
        // GIVEN
        LoginRequest loginRequest = new LoginRequest("testuser", "Password123!");
        String fakeToken = "fake-jwt-token";
        User fakeUser = new User();
        fakeUser.setUsername("testuser");

        when(authService.loginUser(any(LoginRequest.class))).thenReturn(fakeToken);
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(fakeUser));

        // WHEN & THEN
        mockMvc.perform(post("/auth/login")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value(fakeToken))
                .andExpect(jsonPath("$.message").value("Logowanie udane!"))
                .andExpect(jsonPath("$.user.username").value("testuser"));
    }

    @Test
    void loginUser_ShouldReturnUnauthorized_WhenCredentialsInvalid() throws Exception {
        // GIVEN
        LoginRequest loginRequest = new LoginRequest("wrong", "wrong");
        when(authService.loginUser(any())).thenThrow(new IllegalArgumentException("Błędne dane logowania"));

        // WHEN & THEN
        mockMvc.perform(post("/auth/login")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginRequest)))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.message").value("Błędne dane logowania"));
    }
}