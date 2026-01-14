package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.dto.WorkoutDetailsDTO;
import com.dumbbell.dumbbell.dto.WorkoutFeedResponse;
import com.dumbbell.dumbbell.dto.WorkoutUserRequest;
import com.dumbbell.dumbbell.service.JwtService;
import com.dumbbell.dumbbell.service.WorkoutService3;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(WorkoutController.class)
class WorkoutControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private WorkoutService3 workoutService3;

    @MockBean
    private JwtService jwtService;

    @MockBean
    private UserDetailsService userDetailsService;

    @Test
    @WithMockUser
    void createWorkout() throws Exception {
        // GIVEN
        WorkoutUserRequest request = new WorkoutUserRequest();
        request.setWorkoutDate(LocalDateTime.now());

        doNothing().when(workoutService3).createWorkout(any(WorkoutUserRequest.class));

        // WHEN & THEN
        mockMvc.perform(post("/api/workouts")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser
    void getAllWorkouts() throws Exception {
        // GIVEN
        WorkoutFeedResponse response = WorkoutFeedResponse.builder()
                .workoutId(1L)
                .username("pudzian")
                .title("Klatka")
                .date(LocalDateTime.now())
                .duration(3600)
                .liked(false)
                .likes(0L)
                .comments(0L)
                .build();

        when(workoutService3.getUserWorkouts()).thenReturn(List.of(response));

        // WHEN & THEN
        mockMvc.perform(get("/api/workouts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].username").value("pudzian"))
                .andExpect(jsonPath("$[0].title").value("Klatka"));
    }

    @Test
    @WithMockUser
    void getWorkout() throws Exception {
        // GIVEN
        Long workoutId = 1L;

        WorkoutDetailsDTO details = WorkoutDetailsDTO.builder()
                .workoutId(workoutId)
                .title("Klatka")
                .notes("Dobry trening")
                .secondsDuration(3600)
                .workoutDate("2026-01-14")
                .loggedExercises(Collections.emptyList())
                .build();

        when(workoutService3.getWorkout(workoutId)).thenReturn(details);

        // WHEN & THEN
        mockMvc.perform(get("/api/workouts/" + workoutId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.workoutId").value(workoutId))
                .andExpect(jsonPath("$.title").value("Klatka"));
    }

    @Test
    @WithMockUser
    void getLastWorkoutDate() throws Exception {
        // GIVEN
        String expectedDate = "2026-01-14";
        when(workoutService3.getLastWorkoutDate()).thenReturn(expectedDate);

        // WHEN & THEN
        mockMvc.perform(get("/api/workouts/last-date"))
                .andExpect(status().isOk())
                .andExpect(content().string(expectedDate));
    }
}