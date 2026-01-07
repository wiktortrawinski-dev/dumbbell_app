package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.dto.CommentResponse;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.UserRepository;
import com.dumbbell.dumbbell.service.WorkoutCommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class WorkoutCommentController {

    private final WorkoutCommentService commentService;
    private final UserRepository userRepository;

    // Helper do pobierania ID usera z tokena
    private Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        User currentUser = userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return currentUser.getUserId();
    }

    // GET: Pobierz wszystkie komentarze dla treningu
    @GetMapping("/workout/{workoutId}")
    public ResponseEntity<List<CommentResponse>> getComments(@PathVariable Long workoutId) {
        return ResponseEntity.ok(commentService.getCommentsForWorkout(workoutId));
    }


    @PostMapping("/workout/{workoutId}")
    public ResponseEntity<CommentResponse> addComment(
            @PathVariable Long workoutId,
            @RequestBody Map<String, String> payload
    ) {
        Long currentUserId = getCurrentUserId();
        String text = payload.get("text");

        if (text == null || text.trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        CommentResponse newComment = commentService.addComment(workoutId, currentUserId, text);
        return ResponseEntity.ok(newComment);
    }
}