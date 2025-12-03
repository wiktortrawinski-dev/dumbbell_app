package com.dumbbell.dumbbell.service;
import com.dumbbell.dumbbell.dto.TestDto;
import com.dumbbell.dumbbell.dto.WorkoutFeedResponse;
import com.dumbbell.dumbbell.entity.Test;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.repository.WorkoutRepository;
import org.springframework.stereotype.Service;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.NoSuchElementException;
import com.dumbbell.dumbbell.dto.WorkoutUserRequest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class WorkoutService2 {
    private final WorkoutRepository workoutRepository;
    private final UserRepository userRepository;

    public WorkoutService2(WorkoutRepository workoutRepository, UserRepository userRepository) {
        this.workoutRepository = workoutRepository;
        this.userRepository = userRepository;
    }
    public Workout addWorkout(Workout workout) {
        return workoutRepository.save(workout);
    }

    public List<Workout> getAllWorkouts() {
        return workoutRepository.findAll();
    }

    public List<WorkoutFeedResponse> getFriendsFeed(Long currentUserId) {
        List<Workout> workouts = workoutRepository.findFriendsWorkouts(currentUserId);

        return workouts.stream()
                .map(this::mapToFeedResponse)
                .collect(Collectors.toList());
    }
    private WorkoutFeedResponse mapToFeedResponse(Workout workout) {
        return WorkoutFeedResponse.builder()
                .workoutId(workout.getWorkoutId())
//                .username(workout.getUser().getUsername())
                .title(workout.getTitle())
                .date(workout.getWorkoutDate())
                .build();
    }
//    public Workout createWorkout(WorkoutUserRequest request){
//        System.out.println("XD");
//        Workout workout = Workout.builder()
//                .title(request.getTitle())
//                .notes(request.getNotes())
//                .secondsDuration(request.getSecondsDuration() != null ? request.getSecondsDuration().intValue() : 0)
//                .workoutDate(request.getWorkoutDate())
//                .build();
////        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//
//        // 2. POBRANIE NAZWY UŻYTKOWNIKA (USERNAME)
//        // Nazwa jest w Principalu po pomyślnej weryfikacji tokenu JWT
////        String currentUsername = authentication.getName();
////        System.out.println(currentUsername);
//        // 3. WYSZUKANIE PEŁNEGO OBIEKTU USER W BAZIE DANYCH
////        User currentUser = userRepository.findByUsername(currentUsername)
////                .orElseThrow(() -> new NoSuchElementException("Zalogowany użytkownik (" + currentUsername + ") nie został znaleziony w bazie danych."));
//
////         4. PRZYPISANIE UŻYTKOWNIKA DO TRENINGU I ZAPIS
////        User currentUser = new User()
//        String username = "robert_burneika3";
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
//
//        userRepository.save(robert);
//        workout.setUser(robert);
//        return workoutRepository.save(workout);
//    }
    @Transactional
    public Workout createWorkout(WorkoutUserRequest workoutUserRequest) {
        Workout workout = Workout.builder()
                .title(workoutUserRequest.getTitle())
                .notes(workoutUserRequest.getNotes())
                .secondsDuration(workoutUserRequest.getSecondsDuration() != null ? workoutUserRequest.getSecondsDuration().intValue() : 0)
                .workoutDate(workoutUserRequest.getWorkoutDate())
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
        workout.setUser(currentUser);
        return workoutRepository.save(workout);
    }
}
