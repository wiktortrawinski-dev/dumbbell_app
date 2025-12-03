package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.dto.WorkoutUserRequest;
import com.dumbbell.dumbbell.dto.WorkoutUserResponse;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.WorkoutRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.dumbbell.dumbbell.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.NoSuchElementException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkoutService3 {

    private final WorkoutRepository workoutRepository;
    private final UserRepository userRepository;

    @Transactional
    public Workout createWorkout(WorkoutUserRequest workoutUserRequest) {

        Workout workout = Workout.builder()
                .title(workoutUserRequest.getTitle())
                .notes(workoutUserRequest.getNotes())
                .secondsDuration(workoutUserRequest.getSecondsDuration() != null ? workoutUserRequest.getSecondsDuration().intValue() : 0)
                .workoutDate(workoutUserRequest.getWorkoutDate())
                .build();

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        System.out.println("Current username : " + currentUsername);
        User currentUser = userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new NoSuchElementException(
                        "Zalogowany użytkownik (" + currentUsername + ") nie został znaleziony w bazie danych."));
//
        userRepository.save(currentUser);
        workout.setUser(currentUser);
        return workoutRepository.save(workout);
    }

    public List<WorkoutUserResponse> getUserWorkouts(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        User currentUser = userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new NoSuchElementException(
                        "Zalogowany użytkownik (" + currentUsername + ") nie został znaleziony w bazie danych."));
        List<Workout> workouts = workoutRepository.findByUserUserId(currentUser.getUserId());
        return workouts.stream()
                .map(workout -> WorkoutUserResponse.builder()
                        .workoutId(workout.getWorkoutId())
                        .title(workout.getTitle())
                        .notes(workout.getNotes())
                        .secondsDuration(workout.getSecondsDuration())
                        .workoutDate(workout.getWorkoutDate())
                        .build()
                )
                .toList();
    }

}