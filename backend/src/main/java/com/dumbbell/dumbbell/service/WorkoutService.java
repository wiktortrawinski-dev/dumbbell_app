package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.dto.WorkoutFeedResponse;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.repository.WorkoutRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class WorkoutService {

    private final WorkoutRepository workoutRepository;

    public WorkoutService(WorkoutRepository workoutRepository) {
        this.workoutRepository = workoutRepository;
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
                .username(workout.getUser().getUsername())
                .title(workout.getTitle())
                .date(workout.getWorkoutDate())
                .build();
    }
}