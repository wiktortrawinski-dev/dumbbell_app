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

            ExerciseDefinition e6 = ExerciseDefinition.builder()
                    .name("Squat")
                    .description("A fundamental lower-body exercise that strengthens the quadriceps, hamstrings, and glutes")
                    .bodyPart("Legs")
                    .videoUrl("https://www.youtube.com/watch?v=pOqfEyhx22s")
                    .build();

            ExerciseDefinition e7 = ExerciseDefinition.builder()
                    .name("Dips")
                    .description("A powerful compound movement targeting the chest, triceps, and front shoulders")
                    .bodyPart("Chest")
                    .videoUrl("https://youtu.be/VTFqnbgaIDk")
                    .build();

            ExerciseDefinition e8 = ExerciseDefinition.builder()
                    .name("Barbell row")
                    .description("A key strength exercise for developing thickness in the mid and upper back")
                    .bodyPart("Back")
                    .videoUrl("https://youtu.be/B3S29TnLll0")
                    .build();

            ExerciseDefinition e9 = ExerciseDefinition.builder()
                    .name("Bicep curls")
                    .description("An isolation exercise focused on building the strength and size of the biceps")
                    .bodyPart("Biceps")
                    .videoUrl("https://youtu.be/6hUlaI0NtD4")
                    .build();

            ExerciseDefinition e10 = ExerciseDefinition.builder()
                    .name("L sit")
                    .description("A demanding static hold that builds incredible core strength and hip flexor endurance")
                    .bodyPart("Abs")
                    .videoUrl("https://youtu.be/KZJpy8z_lnI")
                    .build();

            ExerciseDefinition e11 = ExerciseDefinition.builder()
                    .name("Cable crunch")
                    .description("An effective weighted abdominal exercise to target and define the rectus abdominis")
                    .bodyPart("Abs")
                    .videoUrl("https://youtu.be/q9ZM3dhu7_o")
                    .build();

            exerciseRepo.saveAll(java.util.List.of(e1, e2, e3, e4, e5, e6, e7, e8, e9, e10, e11));
        }
    }
}