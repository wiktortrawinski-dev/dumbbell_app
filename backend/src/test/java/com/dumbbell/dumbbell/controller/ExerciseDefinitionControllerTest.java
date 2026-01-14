package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.entity.ExerciseDefinition;
import com.dumbbell.dumbbell.service.ExerciseDefinitionService;
import com.dumbbell.dumbbell.service.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ExerciseDefinitionController.class)
class ExerciseDefinitionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ExerciseDefinitionService service;

    @MockBean
    private JwtService jwtService;

    @MockBean
    private UserDetailsService userDetailsService;

    @Test
    @WithMockUser
    void getAll() throws Exception {
        // GIVEN
        ExerciseDefinition ex1 = new ExerciseDefinition();
        ex1.setName("Push Up");
        ExerciseDefinition ex2 = new ExerciseDefinition();
        ex2.setName("Squat");

        when(service.getAll()).thenReturn(List.of(ex1, ex2));

        // WHEN & THEN
        mockMvc.perform(get("/api/exercise_definitions")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Push Up"))
                .andExpect(jsonPath("$[1].name").value("Squat"));
    }

    @Test
    @WithMockUser
    void test1() throws Exception {
        // WHEN & THEN
        mockMvc.perform(get("/api/exercise_definitions/test"))
                .andExpect(status().isOk())
                .andExpect(content().string("Test działa!"));
    }
}