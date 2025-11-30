package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dumbbell.dumbbell.dto.RegisterRequest;
import com.dumbbell.dumbbell.dto.LoginRequest;
import java.util.Optional;



@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Logika rejestracji nowego użytkownika.
     */
    @Transactional
    public User registerUser(RegisterRequest request) {

        //  unikalnośc
        if (userRepository.existsByUsername(request.username())) {
            throw new IllegalStateException("Użytkownik o nazwie: " + request.username() + " już istnieje.");
        }
        if (userRepository.existsByEmailAddress(request.email())) {
            throw new IllegalStateException("Adres e-mail '" + request.email() + "' jest już używany.");
        }


        // --- 2. Tworzenie i hashowanie hasła ---
        User newUser = User.builder()
                .username(request.username())
                .emailAddress(request.email())

                .passwordHash(passwordEncoder.encode(request.password()))

                .userRole("USER")
                .build();


        return userRepository.save(newUser);
    }

    /**
     * logowanie użytkownika.
     * W przypadku Spring Security, ta metoda często zwraca JWT.
     * @param request DTO z danymi logowania
     * @return String z informacją o powodzeniu. W docelowej aplikacji: Token JWT.
     */
    public String loginUser(LoginRequest request) {

       //znalezienie uzytkownika
        Optional<User> userOptional = userRepository.findByUsername(request.username());

        if (userOptional.isEmpty()) {
            throw new IllegalArgumentException("Nieprawidłowa nazwa użytkownika lub hasło.");
        }

        User user = userOptional.get();

        // weryfikacja hasła

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Nieprawidłowa nazwa użytkownika lub hasło.");
        }

        // sukces-> generowanie tokenu

        return "Użytkownik " + user.getUsername() + " został pomyślnie zalogowany. (Tutaj byłby token JWT)";
    }
}