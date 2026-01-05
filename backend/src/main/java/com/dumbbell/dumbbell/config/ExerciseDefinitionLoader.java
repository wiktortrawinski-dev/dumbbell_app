package com.dumbbell.dumbbell.config;

import com.dumbbell.dumbbell.entity.ExerciseDefinition;
import com.dumbbell.dumbbell.repository.ExerciseDefinitionRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class ExerciseDefinitionLoader {

    private final ExerciseDefinitionRepository exerciseRepo;

    public ExerciseDefinitionLoader(ExerciseDefinitionRepository exerciseRepo) {
        this.exerciseRepo = exerciseRepo;
    }

    @PostConstruct
    public void init() {
//        exerciseRepo.deleteAll();
        if (exerciseRepo.count() == 0) {
            ExerciseDefinition e1 = ExerciseDefinition.builder()
                    .name("Barbell Squat")
                    .description("Classic weighted squats targeting the legs and glutes")
                    .bodyPart("Legs")
                    .build();

            ExerciseDefinition e2 = ExerciseDefinition.builder()
                    .name("Bench Press")
                    .description("A fundamental chest exercise using a barbell and a flat bench")
                    .bodyPart("Chest")
                    .videoUrl("https://youtu.be/KVnYHgsz22I")
                    .build();

            ExerciseDefinition e3 = ExerciseDefinition.builder()
                    .name("Deadlift")
                    .description("A compound exercise that works the back, glutes, and legs")
                    .bodyPart("Back")
                    .build();

            ExerciseDefinition e4 = ExerciseDefinition.builder()
                    .name("Pull-ups")
                    .description("A bodyweight exercise focusing on the latissimus dorsi (back muscles)")
                    .bodyPart("Back")
                    .build();

            ExerciseDefinition e5 = ExerciseDefinition.builder()
                    .name("Push-ups")
                    .description("A classic bodyweight exercise that targets the chest and triceps")
                    .bodyPart("Chest")
                    .build();


            exerciseRepo.saveAll(java.util.List.of(e1, e2, e3, e4, e5));
        }
    }
}