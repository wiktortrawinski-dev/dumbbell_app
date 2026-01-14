package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.dto.UserProfile;
import com.dumbbell.dumbbell.service.CloudinaryService;
import com.dumbbell.dumbbell.service.JwtService;
import com.dumbbell.dumbbell.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import java.util.Map;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private UserService userService;

    @MockBean
    private CloudinaryService cloudinaryService;

    @MockBean
    private JwtService jwtService;

    @MockBean
    private UserDetailsService userDetailsService;

    @Test
    @WithMockUser(username = "pudzian")
    void getCurrentUser() throws Exception {
        // GIVEN
        UserProfile profile = new UserProfile(
                "pudzian",
                "pudzian@gym.pl",
                "Bio",
                50L, 100L,
                "photo.url",
                false
        );
        when(userService.getUserProfile("pudzian")).thenReturn(profile);

        mockMvc.perform(get("/api/users/me"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("pudzian"));
    }

    @Test
    @WithMockUser(username = "user")
    void updateBio() throws Exception {
        Map<String, String> request = Map.of("bio", "Nowe bio");

        mockMvc.perform(put("/api/users/me/bio")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "user")
    void changePassword() throws Exception {
        Map<String, String> request = Map.of(
                "currentPassword", "oldPass",
                "newPassword", "newPass"
        );

        mockMvc.perform(put("/api/users/me/password")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "user")
    void uploadPhoto() throws Exception {
        // symulacja pliku graficznego
        MockMultipartFile file = new MockMultipartFile(
                "file",
                "test.jpg",
                MediaType.IMAGE_JPEG_VALUE,
                "some-image-data".getBytes()
        );

        when(cloudinaryService.uploadImage(any())).thenReturn("http://cloudinary.com/photo.jpg");

        // WHEN & THEN - używamy multipart() zamiast post()
        mockMvc.perform(multipart("/api/users/me/photo")
                        .file(file)
                        .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.photoUrl").value("http://cloudinary.com/photo.jpg"));
    }

    @Test
    @WithMockUser(username = "tester")
    void getUserById() throws Exception {
        // GIVEN
        UserProfile profile = new UserProfile(
                "user1",
                "user1@test.pl",
                "Bio",
                0L, 0L,
                "url",
                false
        );

        when(userService.getUserProfileById(eq(1L), anyString())).thenReturn(profile);

        mockMvc.perform(get("/api/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("user1"));
    }
}