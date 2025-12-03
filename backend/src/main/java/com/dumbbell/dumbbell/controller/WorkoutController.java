package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.dto.WorkoutUserRequest;
import com.dumbbell.dumbbell.entity.Workout;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.dumbbell.dumbbell.service.WorkoutService3;

@RestController
@RequestMapping("/workouts")
@RequiredArgsConstructor
public class WorkoutController {

    private final WorkoutService3 workoutService3;

    @PostMapping
    public Workout createWorkout(@RequestBody WorkoutUserRequest workoutUserRequest) {
        return workoutService3.createWorkout(workoutUserRequest);
    }
}