package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.entity.ExerciseDefinition;
import com.dumbbell.dumbbell.repository.ExerciseDefinitionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExerciseDefinitionService {
    @Autowired
    private ExerciseDefinitionRepository repo;

    public List<ExerciseDefinition> getAll() {
        return repo.findAll();
    }
}