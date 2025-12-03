package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.dto.WorkoutUserRequest;
import com.dumbbell.dumbbell.dto.WorkoutUserResponse;
import com.dumbbell.dumbbell.entity.Workout;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.dumbbell.dumbbell.service.WorkoutService3;
import java.util.List;
@RestController
@RequestMapping("/api/workouts")
@RequiredArgsConstructor
public class WorkoutController {

    private final WorkoutService3 workoutService3;

    @PostMapping
    public Workout createWorkout(@RequestBody WorkoutUserRequest workoutUserRequest) {
        System.out.println("workoutcontroller.createWorkout");
        System.out.println(workoutUserRequest.getWorkoutDate());
        return workoutService3.createWorkout(workoutUserRequest);
    }
    @GetMapping
    public List<WorkoutUserResponse> getAllWorkouts() {
        return workoutService3.getUserWorkouts();
    }
}