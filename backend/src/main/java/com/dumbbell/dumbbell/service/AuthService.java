package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dumbbell.dumbbell.dto.RegisterRequest;
import com.dumbbell.dumbbell.dto.LoginRequest;
import java.util.Optional;
import com.dumbbell.dumbbell.service.JwtService;


@Service
public class AuthService {
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }


    @Transactional
    public User registerUser(RegisterRequest request) {

        //  unikalnośc
        if (userRepository.existsByUsername(request.username())) {
            throw new IllegalStateException("User with the username: " + request.username() + " already exists.");

        }
        if (userRepository.existsByEmailAddress(request.email())) {
            throw new IllegalStateException("The email '" + request.email() + "' is already in use.");

        }



        User newUser = User.builder()
                .username(request.username())
                .emailAddress(request.email())

                .passwordHash(passwordEncoder.encode(request.password()))

                .userRole("USER")
                .build();


        return userRepository.save(newUser);
    }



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



        return jwtService.generateToken(user.getUsername());
    }
}