package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.dto.WorkoutUserRequest;
import com.dumbbell.dumbbell.entity.Test;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.service.WorkoutService2;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.dumbbell.dumbbell.dto.WorkoutFeedResponse;

@RestController
//@RequestMapping("/api/workouts")
//@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/workouts")
@RequiredArgsConstructor
public class WorkoutController {


    private final WorkoutService2 workoutService;




    @GetMapping

    public List<Workout> getAllWorkouts() {
        // Kontroler wywołuje Serwis, a nie bezpośrednio Repo
        return workoutService.getAllWorkouts();
    }


//    @PostMapping
//    @PreAuthorize("isAuthenticated()")

//    public ResponseEntity<Workout> createWorkout(@RequestBody WorkoutUserRequest request) {
//
//        // Kontroler przekazuje DTO do Serwisu.
//        System.out.println("EZ");
//
//        Workout savedWorkout = workoutService.createWorkout(request);
//
//        return new ResponseEntity<>(savedWorkout, HttpStatus.CREATED);
//    }
    @PostMapping
    public Workout create(@RequestBody WorkoutUserRequest workoutUserRequest) {
        return workoutService.createWorkout(workoutUserRequest);
    }

    @GetMapping("/feed/{currentUserId}")
    public List<WorkoutFeedResponse> getFriendsFeed(@PathVariable Long currentUserId) {
        return workoutService.getFriendsFeed(currentUserId);
    }
}