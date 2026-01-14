package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.UserRepository;
import com.dumbbell.dumbbell.service.JwtService;
import com.dumbbell.dumbbell.service.WorkoutLikeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import java.util.Optional;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(WorkoutLikeController.class)
class WorkoutLikeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private WorkoutLikeService workoutLikeService;

    @MockBean
    private UserRepository userRepository;

    @MockBean
    private JwtService jwtService;

    @MockBean
    private UserDetailsService userDetailsService;

    @Test
    @WithMockUser(username = "activeUser")
    void likeWorkout() throws Exception {
        // GIVEN
        Long workoutId = 100L;
        User activeUser = new User();
        activeUser.setUserId(1L);
        activeUser.setUsername("activeUser");

        when(userRepository.findByUsername("activeUser")).thenReturn(Optional.of(activeUser));

        // WHEN & THEN
        mockMvc.perform(post("/api/likes/workout/" + workoutId)
                        .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(content().string("Polubiono trening"));

        // Weryfikacja wywołania serwisu
        verify(workoutLikeService, times(1)).likeWorkout(1L, workoutId);
    }

    @Test
    @WithMockUser(username = "activeUser")
    void unlikeWorkout() throws Exception {
        // GIVEN
        Long workoutId = 100L;
        User activeUser = new User();
        activeUser.setUserId(1L);
        activeUser.setUsername("activeUser");

        when(userRepository.findByUsername("activeUser")).thenReturn(Optional.of(activeUser));

        // WHEN & THEN
        mockMvc.perform(delete("/api/likes/workout/" + workoutId)
                        .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(content().string("Usunięto polubienie"));

        // Weryfikacja wywołania serwisu
        verify(workoutLikeService, times(1)).unlikeWorkout(1L, workoutId);
    }
}