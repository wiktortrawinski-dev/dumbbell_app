package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.entity.WorkoutLike;
import com.dumbbell.dumbbell.repository.UserRepository;
import com.dumbbell.dumbbell.repository.WorkoutLikeRepository;
import com.dumbbell.dumbbell.repository.WorkoutRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WorkoutLikeServiceTest {

    @Mock private WorkoutLikeRepository workoutLikeRepository;
    @Mock private WorkoutRepository workoutRepository;
    @Mock private UserRepository userRepository;

    @InjectMocks
    private WorkoutLikeService workoutLikeService;

    @Test
    void likeWorkout() {
        User user = new User();
        Workout workout = new Workout();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(workoutRepository.findById(10L)).thenReturn(Optional.of(workout));
        when(workoutLikeRepository.existsByWorkoutAndUser(workout, user)).thenReturn(false);

        workoutLikeService.likeWorkout(1L, 10L);

        verify(workoutLikeRepository, times(1)).save(any(WorkoutLike.class));
    }

    @Test
    void unlikeWorkout() {
        User user = new User();
        Workout workout = new Workout();
        WorkoutLike like = new WorkoutLike();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(workoutRepository.findById(10L)).thenReturn(Optional.of(workout));
        when(workoutLikeRepository.findByWorkoutAndUser(workout, user)).thenReturn(Optional.of(like));

        workoutLikeService.unlikeWorkout(1L, 10L);

        verify(workoutLikeRepository, times(1)).delete(like);
    }
}