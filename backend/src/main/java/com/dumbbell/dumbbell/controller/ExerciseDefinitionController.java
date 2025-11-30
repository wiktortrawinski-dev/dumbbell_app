package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.entity.ExerciseDefinition;
import com.dumbbell.dumbbell.service.ExerciseDefinitionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exercise_definitions")
public class ExerciseDefinitionController {

    @Autowired
    private ExerciseDefinitionService service;

    @GetMapping
    public List<ExerciseDefinition> getAll() {
        return service.getAll();
    }

    @GetMapping("/test")
    public String test() {
        return "Test działa!";
    }
}