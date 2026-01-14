package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.service.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ControllerTest.class)
// USUNĘLIŚMY AutoConfigureMockMvc(addFilters = false)
class ControllerTestTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private JwtService jwtService;

    @MockBean
    private UserDetailsService userDetailsService;

    @Test
    @WithMockUser(username = "Pudzian")
    void getSecuredData() throws Exception {
        // GIVEN - dane wejściowe zdefiniowane w @WithMockUser

        // WHEN & THEN
        mockMvc.perform(get("/api/test/secured")
                        .with(csrf())) // Dobre praktyki: dodajemy CSRF przy włączonych filtrach
                .andExpect(status().isOk())
                .andExpect(content().string("Witaj, Pudzian! Dostęp do chronionego zasobu powiódł się."));
    }
}