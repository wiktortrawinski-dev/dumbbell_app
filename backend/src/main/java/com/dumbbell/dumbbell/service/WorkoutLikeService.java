package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.entity.WorkoutLike;
import com.dumbbell.dumbbell.repository.UserRepository;
import com.dumbbell.dumbbell.repository.WorkoutLikeRepository;
import com.dumbbell.dumbbell.repository.WorkoutRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class WorkoutLikeService {

    private final WorkoutLikeRepository workoutLikeRepository;
    private final WorkoutRepository workoutRepository;
    private final UserRepository userRepository;

    @Transactional
    public void likeWorkout(Long userId, Long workoutId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Workout workout = workoutRepository.findById(workoutId)
                .orElseThrow(() -> new RuntimeException("Workout not found"));

        if (workoutLikeRepository.existsByWorkoutAndUser(workout, user)) {
            return;
        }

        WorkoutLike like = WorkoutLike.builder()
                .user(user)
                .workout(workout)
                .build();

        workoutLikeRepository.save(like);
    }

    @Transactional
    public void unlikeWorkout(Long userId, Long workoutId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Workout workout = workoutRepository.findById(workoutId)
                .orElseThrow(() -> new RuntimeException("Workout not found"));

        workoutLikeRepository.findByWorkoutAndUser(workout, user)
                .ifPresent(workoutLikeRepository::delete);
    }
}