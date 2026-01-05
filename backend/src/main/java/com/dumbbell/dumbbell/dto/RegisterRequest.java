package com.dumbbell.dumbbell.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record RegisterRequest(
        @NotBlank String username,

        @Email
        @Pattern(regexp = "^[A-Za-z0-9._%+-]+@(gmail\\.com|outlook\\.com|wp\\.pl|onet\\.pl)$",
                message = "Nieobsługiwana domena e-mail")
        String email,

        @NotBlank String password
) {}