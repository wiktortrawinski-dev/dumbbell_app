package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.dto.CommunityPageResponse;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.UserRepository;
import com.dumbbell.dumbbell.service.CommunityService;
import com.dumbbell.dumbbell.service.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import java.util.Optional;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CommunityController.class)
@AutoConfigureMockMvc(addFilters = false) // wyłączamy filtry JWT w teście
class CommunityControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CommunityService communityService;

    @MockBean
    private UserRepository userRepository;

    @MockBean
    private JwtService jwtService;

    @MockBean
    private UserDetailsService userDetailsService;

    @Test
    @WithMockUser(username = "testowyUzytkownik")
    void getCommunityPage_ShouldReturnPageResponse() throws Exception {
        // GIVEN
        Long userId = 1L;
        User fakeUser = new User();
        fakeUser.setUserId(userId);
        fakeUser.setUsername("testowyUzytkownik");

        CommunityPageResponse fakeResponse = new CommunityPageResponse();

        when(userRepository.findByUsername("testowyUzytkownik")).thenReturn(Optional.of(fakeUser));
        when(communityService.getCommunityPage(userId)).thenReturn(fakeResponse);

        // WHEN & THEN
        mockMvc.perform(get("/api/community/feed")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }
}