package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.dto.WorkoutFeedResponse;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.repository.WorkoutRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommunityService {

    private final WorkoutRepository workoutRepository;

    public List<WorkoutFeedResponse> getFriendsFeed(Long currentUserId) {
        // 1. Używamy tej metody SQL, którą napisałeś wcześniej w repozytorium
        // (Ona sama filtruje po znajomych dzięki podzapytaniu)
        List<Workout> workouts = workoutRepository.findFriendsWorkouts(currentUserId);

        // 2. Mapujemy na DTO (paczka dla Reacta)
        return workouts.stream()
                .map(this::mapToFeedResponse)
                .collect(Collectors.toList());
    }

    // Metoda pomocnicza
    private WorkoutFeedResponse mapToFeedResponse(Workout workout) {
        return WorkoutFeedResponse.builder()
                .workoutId(workout.getWorkoutId())
                .username(workout.getUser().getUsername())
                .title(workout.getTitle())
                .date(workout.getWorkoutDate())
                .build();
    }
}