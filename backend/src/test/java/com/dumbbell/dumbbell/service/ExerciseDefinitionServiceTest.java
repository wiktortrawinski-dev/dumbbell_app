package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.entity.ExerciseDefinition;
import com.dumbbell.dumbbell.repository.ExerciseDefinitionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExerciseDefinitionServiceTest {

    @Mock
    private ExerciseDefinitionRepository repo;

    @InjectMocks
    private ExerciseDefinitionService exerciseDefinitionService;

    @Test
    void getAll() {
        ExerciseDefinition ex1 = new ExerciseDefinition();
        ex1.setName("Push Up");

        ExerciseDefinition ex2 = new ExerciseDefinition();
        ex2.setName("Pull Up");

        List<ExerciseDefinition> mockList = Arrays.asList(ex1, ex2);

        when(repo.findAll()).thenReturn(mockList);

        List<ExerciseDefinition> result = exerciseDefinitionService.getAll();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Push Up", result.get(0).getName());
        verify(repo, times(1)).findAll();
    }
}