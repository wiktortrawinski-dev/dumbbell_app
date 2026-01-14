package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.service.JwtService;
import com.dumbbell.dumbbell.service.OpenAiService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(AiController.class)
class AiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private OpenAiService openAiService;

    @MockBean
    private JwtService jwtService;

    // Tutaj kluczowa zmiana: używamy ogólnego interfejsu UserDetailsService
    // Spring zastąpi oba znalezione beany tym jednym mockiem
    @MockBean
    private org.springframework.security.core.userdetails.UserDetailsService userDetailsService;

    @Test
    @WithMockUser
    void getDailyFact_ShouldReturnFactFromService() throws Exception {
        String expectedFact = "Regularne ćwiczenia poprawiają samopoczucie.";
        when(openAiService.getDailyFitnessFact()).thenReturn(expectedFact);

        mockMvc.perform(get("/api/ai/fact")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fact").value(expectedFact));
    }
}