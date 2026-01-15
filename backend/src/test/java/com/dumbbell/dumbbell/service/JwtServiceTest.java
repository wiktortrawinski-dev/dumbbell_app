package com.dumbbell.dumbbell.service;

import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Collections;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {

    private JwtService jwtService;

    private final String SECRET = "404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970";
    private final long EXPIRATION = 3600000;
    private final String USERNAME = "testUser";

    @BeforeEach
    void setUp() {
        jwtService = new JwtService();
        ReflectionTestUtils.setField(jwtService, "SECRET", SECRET);
        ReflectionTestUtils.setField(jwtService, "EXPIRATION_TIME", EXPIRATION);
    }

    @Test
    void generateToken() {
        String token = jwtService.generateToken(USERNAME);

        assertNotNull(token);
        assertFalse(token.isEmpty());
    }

    @Test
    void extractUsername() {
        String token = jwtService.generateToken(USERNAME);

        String extracted = jwtService.extractUsername(token);
        assertEquals(USERNAME, extracted);
    }

    @Test
    void isTokenValid() {
        String token = jwtService.generateToken(USERNAME);
        UserDetails userDetails = new User(USERNAME, "password", Collections.emptyList());

        boolean isValid = jwtService.isTokenValid(token, userDetails);

        assertTrue(isValid);
    }

    @Test
    void extractClaim() {

        String token = jwtService.generateToken(USERNAME);
        Date issuedAt = jwtService.extractClaim(token, Claims::getIssuedAt);
        assertNotNull(issuedAt);

        assertTrue(issuedAt.before(new Date(System.currentTimeMillis() + 1000)));
    }
}