package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.dto.CommentResponse;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.entity.WorkoutComment;
import com.dumbbell.dumbbell.repository.UserRepository;
import com.dumbbell.dumbbell.repository.WorkoutCommentRepository;
import com.dumbbell.dumbbell.repository.WorkoutRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WorkoutCommentService {

    private final WorkoutCommentRepository commentRepository;
    private final WorkoutRepository workoutRepository;
    private final UserRepository userRepository;

    public List<CommentResponse> getCommentsForWorkout(Long workoutId) {
        Workout workout = workoutRepository.findById(workoutId)
                .orElseThrow(() -> new RuntimeException("Workout not found"));

        return commentRepository.findByWorkoutOrderByCreatedAtAsc(workout)
                .stream()
                .map(comment -> CommentResponse.builder()
                        .commentId(comment.getWorkoutCommentId())
                        .username(comment.getUser().getUsername())
                        .text(comment.getCommentText())
                        .createdAt(comment.getCreatedAt())
                        .build())
                .collect(Collectors.toList());
    }

    @Transactional
    public CommentResponse addComment(Long workoutId, Long userId, String text) {
        Workout workout = workoutRepository.findById(workoutId)
                .orElseThrow(() -> new RuntimeException("Workout not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        WorkoutComment comment = WorkoutComment.builder()
                .workout(workout)
                .user(user)
                .commentText(text)
                .build();

        WorkoutComment savedComment = commentRepository.save(comment);

        return CommentResponse.builder()
                .commentId(savedComment.getWorkoutCommentId())
                .username(user.getUsername())
                .text(savedComment.getCommentText())
                .createdAt(savedComment.getCreatedAt())
                .build();
    }
}