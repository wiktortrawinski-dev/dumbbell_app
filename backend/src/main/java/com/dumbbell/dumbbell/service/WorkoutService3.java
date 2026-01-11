package com.dumbbell.dumbbell.service;
import java.math.BigDecimal;

import com.dumbbell.dumbbell.dto.*;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.entity.*;
import com.dumbbell.dumbbell.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.NoSuchElementException;
import java.util.List;
import java.util.*;
import java.util.stream.Collectors;
import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
public class WorkoutService3 {

    private final WorkoutRepository workoutRepository;
    private final UserRepository userRepository;
    private final ExerciseDefinitionRepository exerciseDefinitionRepository;
    private final WorkoutLikeRepository workoutLikeRepository;
    private final WorkoutCommentRepository workoutCommentRepository;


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

    public List<WorkoutFeedResponse> getUserWorkouts() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();

        User currentUser = userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new NoSuchElementException(
                        "Zalogowany użytkownik (" + currentUsername + ") nie został znaleziony w bazie danych."));

        List<Workout> workouts = workoutRepository.findByUserUserIdOrderByWorkoutDateDesc(currentUser.getUserId());

        return workouts.stream()
                .map(workout -> mapToFeedResponse(workout, currentUser))
                .collect(Collectors.toList());
    }

    private WorkoutFeedResponse mapToFeedResponse(Workout workout, User currentUser) {
        long likeCount = workoutLikeRepository.countByWorkout(workout);
        long commentCount = workoutCommentRepository.countByWorkout(workout);
        boolean isLikedByMe = workoutLikeRepository.existsByWorkoutAndUser(workout, currentUser);


        return WorkoutFeedResponse.builder()
                .workoutId(workout.getWorkoutId())
                .title(workout.getTitle())
                .notes(workout.getNotes())
                .date(workout.getWorkoutDate())
                .duration(workout.getSecondsDuration())
                .likes(likeCount)
                .comments(commentCount)
                .liked(isLikedByMe)
                .build();
    }

    public WorkoutDetailsDTO getWorkout(Long id) {
        Workout workout = workoutRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Workout not found"));

        // Mapowanie encji na DTO
        return WorkoutDetailsDTO.builder()
                .workoutId(workout.getWorkoutId())
                .title(workout.getTitle())
                .notes(workout.getNotes())
                .secondsDuration(workout.getSecondsDuration())
                .workoutDate(workout.getWorkoutDate().toString())
                .loggedExercises(workout.getExercises().stream()
                        .map(le -> LoggedExerciseRequestDTO.builder()
                                .exerciseName(le.getExerciseDefinition().getName())
                                .bodyPart(le.getExerciseDefinition().getBodyPart())
                                .sets(le.getSets().stream()
                                        .map(set -> new LoggedSetDTO(set.getReps(), set.getWeight()))
                                        .toList())
                                .build())
                        .toList())
                .build();
    }
    public String getLastWorkoutDate() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();

        User currentUser = userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new NoSuchElementException("User not found"));

        return workoutRepository.findTopByUserUserIdOrderByWorkoutDateDesc(currentUser.getUserId())
                .map(workout -> {
                    if (workout.getWorkoutDate() != null) {

                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
                        return workout.getWorkoutDate().format(formatter);
                    }
                    return "No date";
                })
                .orElse("No workouts yet");
    }

//    public WorkoutRecordsDTO getPersonalRecords() {
//        User currentUser = SecurityUtils.getCurrentUser();
//
//
//        Double bench = exerciseRepository.findMaxWeightByNameAndUser("Bench Press", currentUser);
//        Double squat = exerciseRepository.findMaxWeightByNameAndUser("Squat", currentUser);
//        Double deadlift = exerciseRepository.findMaxWeightByNameAndUser("Deadlift", currentUser);
//
//        return new WorkoutRecordsDTO(
//                bench != null ? bench : 0.0,
//                squat != null ? squat : 0.0,
//                deadlift != null ? deadlift : 0.0
//        );
//    }

}