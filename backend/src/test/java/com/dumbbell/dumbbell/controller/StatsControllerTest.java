package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.dto.StatsResponse;
import com.dumbbell.dumbbell.service.JwtService;
import com.dumbbell.dumbbell.service.StatsService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Collections;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StatsController.class)
class StatsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StatsService statsService;

    @MockBean
    private JwtService jwtService;

    @MockBean
    private UserDetailsService userDetailsService;

    @Test
    @WithMockUser
    void getUserStats() throws Exception {
        // GIVEN
        Long userId = 1L;
        // DTO
        StatsResponse mockStats = new StatsResponse(
                10,
                5,                  // int
                2,                  // int
                100,                // int
                50,                 // int
                new BigDecimal("67.5"), // BigDecimal
                1000L,              // long
                500L,               // long
                "Beast Mode",       // String
                Collections.emptyList() // List<AchievementDTO>
        );

        when(statsService.calculateUserStats(userId)).thenReturn(mockStats);

        // WHEN & THEN
        mockMvc.perform(get("/api/stats/" + userId)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));

    }
}