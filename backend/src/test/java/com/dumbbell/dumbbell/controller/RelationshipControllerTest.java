package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.UserRepository;
import com.dumbbell.dumbbell.service.JwtService;
import com.dumbbell.dumbbell.service.RelationshipService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import java.util.Optional;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(RelationshipController.class)
class RelationshipControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RelationshipService relationshipService;

    @MockBean
    private UserRepository userRepository;

    @MockBean
    private JwtService jwtService;

    @MockBean
    private UserDetailsService userDetailsService;

    @Test
    @WithMockUser(username = "activeUser")
    void followUser() throws Exception {
        // GIVEN
        Long targetUserId = 2L;
        User activeUser = new User();
        activeUser.setUserId(1L);
        activeUser.setUsername("activeUser");

        when(userRepository.findByUsername("activeUser")).thenReturn(Optional.of(activeUser));

        // WHEN & THEN
        mockMvc.perform(post("/api/relationships/follow/" + targetUserId)
                        .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(content().string("Zaobserwowano użytkownika"));


        verify(relationshipService, times(1)).followUser(1L, targetUserId);
    }

    @Test
    @WithMockUser(username = "activeUser")
    void unfollowUser() throws Exception {
        // GIVEN
        Long targetUserId = 3L;
        User activeUser = new User();
        activeUser.setUserId(1L);
        activeUser.setUsername("activeUser");

        when(userRepository.findByUsername("activeUser")).thenReturn(Optional.of(activeUser));

        // WHEN & THEN
        mockMvc.perform(post("/api/relationships/unfollow/" + targetUserId)
                        .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(content().string("Przestano obserwować użytkownika"));


        verify(relationshipService, times(1)).unfollowUser(1L, targetUserId);
    }
}