package com.dumbbell.dumbbell.service;
import com.dumbbell.dumbbell.dto.*;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.entity.*;
import com.dumbbell.dumbbell.repository.ExerciseDefinitionRepository;
import com.dumbbell.dumbbell.repository.WorkoutTemplateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.dumbbell.dumbbell.repository.UserRepository;
import java.util.List;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TemplateService {

    private final WorkoutTemplateRepository templateRepository;
    private final ExerciseDefinitionRepository exerciseRepository;
    private final UserRepository userRepository;

    @Transactional
    public void saveTemplate(WorkoutTemplateRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        User currentUser = userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new NoSuchElementException(
                        "Zalogowany użytkownik (" + currentUsername + ") nie został znaleziony w bazie danych."));


        WorkoutTemplate template = WorkoutTemplate.builder()
                .name(request.getTitle())
                .user(currentUser)
                .build();

        WorkoutTemplate savedTemplate = templateRepository.save(template);

        List<TemplateExercise> templateExercises = new ArrayList<>();
        for (int i = 0; i < request.getExerciseIds().size(); i++) {
            Long exId = request.getExerciseIds().get(i);
            ExerciseDefinition def = exerciseRepository.findById(exId)
                    .orElseThrow(() -> new RuntimeException("Exercise not found: " + exId));

            TemplateExercise te = TemplateExercise.builder()
                    .workoutTemplate(savedTemplate)
                    .exerciseDefinition(def)
                    .exerciseOrder(i + 1)
                    .build();

            templateExercises.add(te);
        }

        savedTemplate.setTemplateExercises(templateExercises);
        templateRepository.save(savedTemplate);
    }
    public List<WorkoutTemplateResponse> getAllTemplatesForUser() {
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();

        List<WorkoutTemplate> templates = templateRepository.findByUser_Username(currentUsername);

        return templates.stream().map(template -> {

            List<WorkoutTemplateResponse.TemplateExerciseDTO> exerciseDtos = template.getTemplateExercises()
                    .stream()
                    .map(te -> WorkoutTemplateResponse.TemplateExerciseDTO.builder()
                            .exerciseId(te.getExerciseDefinition().getExerciseDefinitionId())
                            .exerciseName(te.getExerciseDefinition().getName())
                            .bodyPart(te.getExerciseDefinition().getBodyPart())
                            .order(te.getExerciseOrder())
                            .build())
                    .collect(Collectors.toList());

            return WorkoutTemplateResponse.builder()
                    .id(template.getWorkoutTemplateId())
                    .name(template.getName())
                    .exercises(exerciseDtos)
                    .build();
        }).collect(Collectors.toList());
    }
}