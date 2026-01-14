package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.dto.*;
import com.dumbbell.dumbbell.entity.*;
import com.dumbbell.dumbbell.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WorkoutService3Test {

    @Mock private WorkoutRepository workoutRepository;
    @Mock private UserRepository userRepository;
    @Mock private ExerciseDefinitionRepository exerciseDefinitionRepository;
    @Mock private WorkoutLikeRepository workoutLikeRepository;
    @Mock private WorkoutCommentRepository workoutCommentRepository;

    @Mock private Authentication authentication;
    @Mock private SecurityContext securityContext;

    @InjectMocks
    private WorkoutService3 workoutService;

    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = User.builder()
                .userId(1L)
                .username("test_user")
                .build();


        SecurityContextHolder.setContext(securityContext);
        lenient().when(securityContext.getAuthentication()).thenReturn(authentication);
        lenient().when(authentication.getName()).thenReturn("test_user");
    }

    @Test
    @DisplayName("Should create and save workout properly")
    void createWorkout_Success() {
        // Arrange
        WorkoutUserRequest request = new WorkoutUserRequest();
        request.setTitle("FBW");
        request.setSecondsDuration(3600);
        request.setWorkoutDate(LocalDateTime.now());

        LoggedExerciseDTO exDto = new LoggedExerciseDTO();
        exDto.setExerciseDefinitionId(10L);
        exDto.setSets(List.of(new LoggedSetDTO(10, new BigDecimal("60.0"))));
        request.setExercises(List.of(exDto));

        ExerciseDefinition def = ExerciseDefinition.builder()
                .exerciseDefinitionId(10L)
                .name("Squat")
                .bodyPart("Legs")
                .build();

        when(userRepository.findByUsername("test_user")).thenReturn(Optional.of(testUser));
        when(exerciseDefinitionRepository.findById(10L)).thenReturn(Optional.of(def));

        // Act
        workoutService.createWorkout(request);

        // Assert
        ArgumentCaptor<Workout> workoutCaptor = ArgumentCaptor.forClass(Workout.class);
        verify(workoutRepository).save(workoutCaptor.capture());

        Workout savedWorkout = workoutCaptor.getValue();
        assertEquals("FBW", savedWorkout.getTitle());
        assertEquals(testUser, savedWorkout.getUser());
        assertEquals(1, savedWorkout.getExercises().size());
        assertEquals("Squat", savedWorkout.getExercises().get(0).getExerciseDefinition().getName());
    }

    @Test
    @DisplayName("Should return list of workouts")
    void getUserWorkouts_Success() {
        // Arrange
        Workout workout = Workout.builder().workoutId(1L).title("Trening A").build();
        when(userRepository.findByUsername("test_user")).thenReturn(Optional.of(testUser));
        when(workoutRepository.findByUserUserIdOrderByWorkoutDateDesc(1L)).thenReturn(List.of(workout));
        when(workoutLikeRepository.countByWorkout(workout)).thenReturn(5L);
        when(workoutLikeRepository.existsByWorkoutAndUser(workout, testUser)).thenReturn(true);

        // Act
        List<WorkoutFeedResponse> result = workoutService.getUserWorkouts();

        // Assert
        assertFalse(result.isEmpty());
        assertEquals(1L, result.get(0).getWorkoutId());
        assertEquals(5L, result.get(0).getLikes());
        assertTrue(result.get(0).isLiked());
    }

    @Test
    @DisplayName("Should return workout details")
    void getWorkout_Success() {
        ExerciseDefinition def = ExerciseDefinition.builder()
                .exerciseDefinitionId(100L)
                .name("Bench Press")
                .bodyPart("Chest")
                .build();

        LoggedExercise le = LoggedExercise.builder()
                .exerciseDefinition(def)
                .sets(new ArrayList<>())
                .build();

        LoggedSet s1 = LoggedSet.builder()
                .loggedSetId(1L)
                .reps(10)
                .weight(new BigDecimal("100"))
                .setNumber(1)
                .loggedExercise(le)
                .build();

        le.getSets().add(s1);

        Long workoutId = 1L;
        Workout workout = Workout.builder()
                .workoutId(workoutId)
                .title("Chest Day")
                .workoutDate(LocalDateTime.of(2023, 10, 10, 10, 0))
                .exercises(new ArrayList<>(List.of(le)))
                .build();

        when(workoutRepository.findById(workoutId)).thenReturn(Optional.of(workout));

        // Act
        WorkoutDetailsDTO result = workoutService.getWorkout(workoutId);

        // Assert
        assertNotNull(result);
        assertEquals("Chest Day", result.getTitle());
        assertEquals(1, result.getLoggedExercises().size());
        assertEquals("Bench Press", result.getLoggedExercises().get(0).getExerciseName());
        assertEquals(1, result.getLoggedExercises().get(0).getSets().size());
    }

    @Test
    @DisplayName("Should format date of latest workout")
    void getLastWorkoutDate_Success() {
        // Arrange
        LocalDateTime date = LocalDateTime.of(2023, 12, 24, 18, 0);
        Workout workout = Workout.builder().workoutDate(date).build();

        when(userRepository.findByUsername("test_user")).thenReturn(Optional.of(testUser));
        when(workoutRepository.findTopByUserUserIdOrderByWorkoutDateDesc(1L)).thenReturn(Optional.of(workout));

        // Act
        String result = workoutService.getLastWorkoutDate();

        // Assert
        assertEquals("24-12-2023 18:00", result);
    }

    @Test
    @DisplayName("Should raise error when user doesnt exist")
    void createWorkout_UserNotFound_ThrowsException() {
        // Arrange
        when(userRepository.findByUsername("test_user")).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(java.util.NoSuchElementException.class, () ->
                workoutService.createWorkout(new WorkoutUserRequest())
        );
    }
}