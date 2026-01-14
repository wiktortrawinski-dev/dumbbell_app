package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.dto.CommentResponse;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.UserRepository;
import com.dumbbell.dumbbell.service.JwtService;
import com.dumbbell.dumbbell.service.WorkoutCommentService;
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
import java.util.List;
import java.util.Map;
import java.util.Optional;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(WorkoutCommentController.class)
class WorkoutCommentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private WorkoutCommentService commentService;

    @MockBean
    private UserRepository userRepository;

    @MockBean
    private JwtService jwtService;

    @MockBean
    private UserDetailsService userDetailsService;

    @Test
    @WithMockUser(username = "pudzian")
    void getComments() throws Exception {
        // GIVEN
        Long workoutId = 100L;
        CommentResponse comment = new CommentResponse(1L, "pudzian", "Super trening!", LocalDateTime.now());

        when(commentService.getCommentsForWorkout(workoutId)).thenReturn(List.of(comment));

        // WHEN & THEN
        mockMvc.perform(get("/api/comments/workout/" + workoutId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].text").value("Super trening!"));
    }

    @Test
    @WithMockUser(username = "pudzian")
    void addComment() throws Exception {
        // GIVEN
        Long workoutId = 100L;
        Map<String, String> payload = Map.of("text", "Dobra robota!");

        User activeUser = new User();
        activeUser.setUserId(1L);
        activeUser.setUsername("pudzian");

        CommentResponse savedComment = new CommentResponse(1L, "pudzian", "Dobra robota!", LocalDateTime.now());

        when(userRepository.findByUsername("pudzian")).thenReturn(Optional.of(activeUser));
        when(commentService.addComment(eq(workoutId), eq(1L), anyString())).thenReturn(savedComment);

        // WHEN & THEN
        mockMvc.perform(post("/api/comments/workout/" + workoutId)
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.text").value("Dobra robota!"));
    }

    @Test
    @WithMockUser(username = "pudzian")
    void addComment_ShouldReturnBadRequest_WhenTextIsEmpty() throws Exception {
        // GIVEN
        Map<String, String> payload = Map.of("text", "   ");


        User activeUser = new User();
        activeUser.setUserId(1L);
        activeUser.setUsername("pudzian");
        when(userRepository.findByUsername("pudzian")).thenReturn(Optional.of(activeUser));

        // WHEN & THEN
        mockMvc.perform(post("/api/comments/workout/100")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isBadRequest());
    }
}