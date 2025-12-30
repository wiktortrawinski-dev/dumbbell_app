package com.dumbbell.dumbbell.service;
import java.math.BigDecimal;
import com.dumbbell.dumbbell.dto.LoggedExerciseDTO;
import com.dumbbell.dumbbell.dto.LoggedSetDTO;
import com.dumbbell.dumbbell.dto.WorkoutUserRequest;
import com.dumbbell.dumbbell.dto.WorkoutUserResponse;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.entity.*;
import com.dumbbell.dumbbell.repository.ExerciseDefinitionRepository;
import com.dumbbell.dumbbell.repository.WorkoutRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.dumbbell.dumbbell.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.NoSuchElementException;
import java.util.List;
import java.util.*;
@Service
@RequiredArgsConstructor
public class WorkoutService3 {

    private final WorkoutRepository workoutRepository;
    private final UserRepository userRepository;
    private final ExerciseDefinitionRepository exerciseDefinitionRepository;

    @Transactional
    public void createWorkout(WorkoutUserRequest workoutUserRequest) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String currentUsername = authentication.getName();

        User currentUser = userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new NoSuchElementException(
                        "Zalogowany użytkownik (" + currentUsername + ") nie został znaleziony w bazie danych."));

        int secondsDuration = workoutUserRequest.getSecondsDuration();

        Workout workout = Workout.builder()
                .title(workoutUserRequest.getTitle())
                .notes(workoutUserRequest.getNotes())
                .secondsDuration(secondsDuration)
                .workoutDate(workoutUserRequest.getWorkoutDate())
                .user(currentUser)
                .build();

        if (workoutUserRequest.getExercises() != null) {
            int orderCounter = 1;
            for (LoggedExerciseDTO exReq : workoutUserRequest.getExercises()) {

                ExerciseDefinition def = exerciseDefinitionRepository.findById(exReq.getExerciseDefinitionId())
                        .orElseThrow(() -> new NoSuchElementException("Nie znaleziono definicji ćwiczenia ID: " + exReq.getExerciseDefinitionId()));

                LoggedExercise loggedExercise = LoggedExercise.builder()
                        .exerciseDefinition(def)
                        .exerciseOrder(orderCounter++)
                        .workout(workout)
                        .build();
                if (exReq.getSets() != null) {
                    int setCounter = 1;
                    for (LoggedSetDTO setReq : exReq.getSets()) {
                        LoggedSet loggedSet = LoggedSet.builder()
                                .reps(setReq.getReps())
                                .weight(setReq.getWeight()) // Konwersja z double/float na BigDecimal
                                .setNumber(setCounter++) // Używamy Twojej nazwy pola: setNumber
                                .loggedExercise(loggedExercise)
                                .build();

                        loggedExercise.getSets().add(loggedSet);
                    }
                }
                workout.getExercises().add(loggedExercise);
            }
        }
        workoutRepository.save(workout);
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