package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.dto.WorkoutDetailsDTO;
import com.dumbbell.dumbbell.dto.WorkoutUserRequest;
import com.dumbbell.dumbbell.dto.WorkoutFeedResponse;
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
    public void createWorkout(@RequestBody WorkoutUserRequest workoutUserRequest) {
        System.out.println("workoutcontroller.createWorkout");
        System.out.println(workoutUserRequest.getWorkoutDate());
        workoutService3.createWorkout(workoutUserRequest);
    }
    @GetMapping
    public List<WorkoutFeedResponse> getAllWorkouts() {
        return workoutService3.getUserWorkouts();
    }

    @GetMapping("/{id}")
    public WorkoutDetailsDTO getWorkout(@PathVariable Long id) {
        return workoutService3.getWorkout(id);
    }
}