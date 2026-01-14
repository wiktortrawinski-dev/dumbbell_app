package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.dto.CommentResponse;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.entity.WorkoutComment;
import com.dumbbell.dumbbell.repository.UserRepository;
import com.dumbbell.dumbbell.repository.WorkoutCommentRepository;
import com.dumbbell.dumbbell.repository.WorkoutRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WorkoutCommentServiceTest {

    @Mock private WorkoutCommentRepository commentRepository;
    @Mock private WorkoutRepository workoutRepository;
    @Mock private UserRepository userRepository;

    @InjectMocks
    private WorkoutCommentService workoutCommentService;

    @Test
    void getCommentsForWorkout() {
        Long workoutId = 1L;
        Workout workout = new Workout();
        User user = User.builder().username("testUser").build();
        WorkoutComment comment = WorkoutComment.builder()
                .workoutCommentId(10L)
                .user(user)
                .commentText("Świetny trening!")
                .build();

        when(workoutRepository.findById(workoutId)).thenReturn(Optional.of(workout));
        when(commentRepository.findByWorkoutOrderByCreatedAtAsc(workout)).thenReturn(List.of(comment));

        List<CommentResponse> results = workoutCommentService.getCommentsForWorkout(workoutId);

        assertFalse(results.isEmpty());
        assertEquals(1, results.size());
        assertEquals("Świetny trening!", results.get(0).getText());
        assertEquals("testUser", results.get(0).getUsername());
    }

    @Test
    void addComment() {
        Long workoutId = 1L;
        Long userId = 2L;
        String commentText = "Dobra robota!";

        User user = User.builder().userId(userId).username("janusz_silowni").build();
        Workout workout = Workout.builder().workoutId(workoutId).build();
        WorkoutComment savedComment = WorkoutComment.builder()
                .workoutCommentId(100L)
                .user(user)
                .commentText(commentText)
                .build();

        when(workoutRepository.findById(workoutId)).thenReturn(Optional.of(workout));
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(commentRepository.save(any(WorkoutComment.class))).thenReturn(savedComment);

        CommentResponse response = workoutCommentService.addComment(workoutId, userId, commentText);

        assertNotNull(response);
        assertEquals(100L, response.getCommentId());
        assertEquals("janusz_silowni", response.getUsername());
        assertEquals(commentText, response.getText());
        verify(commentRepository, times(1)).save(any(WorkoutComment.class));
    }
}