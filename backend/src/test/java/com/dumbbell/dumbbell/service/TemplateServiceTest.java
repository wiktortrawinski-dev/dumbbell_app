package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.dto.WorkoutTemplateRequest;
import com.dumbbell.dumbbell.dto.WorkoutTemplateResponse;
import com.dumbbell.dumbbell.entity.ExerciseDefinition;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.entity.WorkoutTemplate;
import com.dumbbell.dumbbell.repository.ExerciseDefinitionRepository;
import com.dumbbell.dumbbell.repository.UserRepository;
import com.dumbbell.dumbbell.repository.WorkoutTemplateRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TemplateServiceTest {

    @Mock private WorkoutTemplateRepository templateRepository;
    @Mock private ExerciseDefinitionRepository exerciseRepository;
    @Mock private UserRepository userRepository;
    @Mock private Authentication authentication;
    @Mock private SecurityContext securityContext;

    @InjectMocks
    private TemplateService templateService;

    @BeforeEach
    void setUp() {
        SecurityContextHolder.setContext(securityContext);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        lenient().when(authentication.getName()).thenReturn("testUser");
    }

    @Test
    void saveTemplate() {
        WorkoutTemplateRequest request = new WorkoutTemplateRequest();
        request.setTitle("Mój plan FBW");
        request.setExerciseIds(List.of(10L, 11L));

        User user = User.builder().username("testUser").build();
        ExerciseDefinition ex1 = ExerciseDefinition.builder().exerciseDefinitionId(10L).name("Squat").build();
        ExerciseDefinition ex2 = ExerciseDefinition.builder().exerciseDefinitionId(11L).name("Bench Press").build();

        when(userRepository.findByUsername("testUser")).thenReturn(Optional.of(user));
        when(exerciseRepository.findById(10L)).thenReturn(Optional.of(ex1));
        when(exerciseRepository.findById(11L)).thenReturn(Optional.of(ex2));
        when(templateRepository.save(any(WorkoutTemplate.class))).thenAnswer(i -> i.getArguments()[0]);

        templateService.saveTemplate(request);

        verify(templateRepository, atLeastOnce()).save(any(WorkoutTemplate.class));
    }

    @Test
    void getAllTemplatesForUser() {

        WorkoutTemplate template = WorkoutTemplate.builder()
                .workoutTemplateId(1L)
                .name("Plan A")
                .templateExercises(new ArrayList<>())
                .build();

        when(templateRepository.findByUser_Username("testUser")).thenReturn(List.of(template));
        List<WorkoutTemplateResponse> result = templateService.getAllTemplatesForUser();
        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
        assertEquals("Plan A", result.get(0).getName());
        verify(templateRepository).findByUser_Username("testUser");
    }
}