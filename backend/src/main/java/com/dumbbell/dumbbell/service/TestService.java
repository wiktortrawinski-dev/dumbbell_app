package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.entity.Test;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.repository.TestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.dumbbell.dumbbell.repository.UserRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.NoSuchElementException;
import com.dumbbell.dumbbell.dto.TestDto;

@Service
@RequiredArgsConstructor
public class TestService {

    private final TestRepository testRepository;
    private final UserRepository userRepository;

    @Transactional
    public Test save(TestDto testDto) {
        Test test = Test.builder()
                .title(testDto.getTitle())
                .notes(testDto.getNotes())
                .secondsDuration(testDto.getSecondsDuration() != null ? testDto.getSecondsDuration().intValue() : 0)
                .workoutDate(testDto.getWorkoutDate())
                .build();
        String username = "robert_burneika3";
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        System.out.println("Current username : " + currentUsername);
        User currentUser = userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new NoSuchElementException(
                        "Zalogowany użytkownik (" + currentUsername + ") nie został znaleziony w bazie danych."));
//        User robert = userRepository.findByUsername(username)
//                .orElseGet(() -> {
//                    // Jeśli nie istnieje, tworzymy nowego
//                    User newUser = User.builder()
//                            .username(username)
//                            .emailAddress("hardkorowy@koksu3.pl")
//                            .passwordHash("stejki3")
//                            .build();
//                    return userRepository.save(newUser);
//                });
        userRepository.save(currentUser);
        test.setUser(currentUser);
        return testRepository.save(test);
    }


}