package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.UserRepository;
import com.dumbbell.dumbbell.service.WorkoutLikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/likes")
@RequiredArgsConstructor
public class WorkoutLikeController {

    private final WorkoutLikeService workoutLikeService;
    private final UserRepository userRepository;

    private Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        User currentUser = userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new RuntimeException("Zalogowany użytkownik nie znaleziony"));
        return currentUser.getUserId();
    }

    @PostMapping("/workout/{workoutId}")
    public ResponseEntity<?> likeWorkout(@PathVariable Long workoutId) {
        Long currentUserId = getCurrentUserId();
        workoutLikeService.likeWorkout(currentUserId, workoutId);
        return ResponseEntity.ok("Polubiono trening");
    }

    @DeleteMapping("/workout/{workoutId}")
    public ResponseEntity<?> unlikeWorkout(@PathVariable Long workoutId) {
        Long currentUserId = getCurrentUserId();
        workoutLikeService.unlikeWorkout(currentUserId, workoutId);
        return ResponseEntity.ok("Usunięto polubienie");
    }
}