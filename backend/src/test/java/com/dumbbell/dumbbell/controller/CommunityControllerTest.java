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
@AutoConfigureMockMvc(addFilters = false) // Wyłączamy filtry, by uniknąć problemów z JWT w teście
class CommunityControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CommunityService communityService;

    @MockBean
    private UserRepository userRepository;

    @MockBean
    private JwtService jwtService; // Wymagane do startu kontekstu

    @MockBean
    private UserDetailsService userDetailsService; // Wymagane do startu kontekstu

    @Test
    @WithMockUser(username = "testowyUzytkownik") // Symulujemy zalogowanego usera
    void getCommunityPage_ShouldReturnPageResponse() throws Exception {
        // GIVEN
        Long userId = 1L;
        User fakeUser = new User();
        fakeUser.setUserId(userId);
        fakeUser.setUsername("testowyUzytkownik");

        // Przygotowujemy sztuczną odpowiedź DTO (załóżmy, że ma pusty konstruktor lub używamy mocka)
        CommunityPageResponse fakeResponse = new CommunityPageResponse();
        // Ustaw pola w fakeResponse jeśli Twoje DTO na to pozwala

        when(userRepository.findByUsername("testowyUzytkownik")).thenReturn(Optional.of(fakeUser));
        when(communityService.getCommunityPage(userId)).thenReturn(fakeResponse);

        // WHEN & THEN
        mockMvc.perform(get("/api/community/feed")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }
}