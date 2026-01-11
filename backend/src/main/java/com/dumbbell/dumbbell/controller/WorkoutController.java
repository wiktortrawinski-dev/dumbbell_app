package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.dto.WorkoutDetailsDTO;
import com.dumbbell.dumbbell.dto.WorkoutUserRequest;
import com.dumbbell.dumbbell.dto.WorkoutFeedResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.dumbbell.dumbbell.service.WorkoutService3;
import java.util.List;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import com.dumbbell.dumbbell.entity.User;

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

    @GetMapping("/last-date")
    public String getLastWorkoutDate() {

        return workoutService3.getLastWorkoutDate();
    }

//    @GetMapping("/records")
//    public WorkoutRecordsDTO getPersonalRecords() {
//        return workoutService3.getPersonalRecords();
//    }
}