package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.dto.WorkoutTemplateRequest;
import com.dumbbell.dumbbell.dto.WorkoutTemplateResponse;
import com.dumbbell.dumbbell.service.JwtService;
import com.dumbbell.dumbbell.service.TemplateService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import java.util.Collections;
import java.util.List;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TemplateController.class)
class TemplateControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private TemplateService templateService;

    @MockBean
    private JwtService jwtService;

    @MockBean
    private UserDetailsService userDetailsService;

    @Test
    @WithMockUser
    void createTemplate() throws Exception {
        // GIVEN
        WorkoutTemplateRequest request = new WorkoutTemplateRequest("Moja Klatka", Collections.emptyList());

        doNothing().when(templateService).saveTemplate(any(WorkoutTemplateRequest.class));

        // WHEN & THEN
        mockMvc.perform(post("/api/templates")
                        .with(csrf()) // Ważne przy POST
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Template saved successfully"));
    }

    @Test
    @WithMockUser
    void getAllTemplates() throws Exception {
        // GIVEN
        WorkoutTemplateResponse response = new WorkoutTemplateResponse(
                1L,
                "Plan FBW",
                Collections.emptyList()
        );
        when(templateService.getAllTemplatesForUser()).thenReturn(List.of(response));

        // WHEN & THEN
        mockMvc.perform(get("/api/templates")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Plan FBW"));
    }
}