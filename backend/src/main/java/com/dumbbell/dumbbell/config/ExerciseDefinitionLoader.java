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
            ExerciseDefinition e12 = ExerciseDefinition.builder()
                    .name("Overhead Press")
                    .description("A fundamental barbell exercise targeting the shoulders and upper triceps")
                    .bodyPart("Shoulders")
                    .videoUrl("https://youtu.be/2yjwxtZQD6U")
                    .build();

            ExerciseDefinition e13 = ExerciseDefinition.builder()
                    .name("Lateral Raises")
                    .description("Isolation movement to build the lateral deltoid for broader shoulders")
                    .bodyPart("Shoulders")
                    .build();

            // LEGS (Continued)
            ExerciseDefinition e14 = ExerciseDefinition.builder()
                    .name("Bulgarian Split Squat")
                    .description("Unilateral leg exercise focusing on quads, glutes, and balance")
                    .bodyPart("Legs")
                    .build();

            ExerciseDefinition e15 = ExerciseDefinition.builder()
                    .name("Romanian Deadlift")
                    .description("A deadlift variation specifically targeting hamstrings and glutes")
                    .bodyPart("Legs")
                    .build();

            ExerciseDefinition e16 = ExerciseDefinition.builder()
                    .name("Leg Press")
                    .description("Machine-based exercise for heavy compound leg training")
                    .bodyPart("Legs")
                    .build();

            ExerciseDefinition e17 = ExerciseDefinition.builder()
                    .name("Triceps Pushdown")
                    .description("Cable exercise to isolate and pump the triceps muscles")
                    .bodyPart("Triceps")
                    .build();

            ExerciseDefinition e18 = ExerciseDefinition.builder()
                    .name("Skull Crushers")
                    .description("Lying triceps extensions using an EZ-bar or dumbbells")
                    .bodyPart("Triceps")
                    .build();

            ExerciseDefinition e19 = ExerciseDefinition.builder()
                    .name("Lat Pulldown")
                    .description("Machine alternative to pull-ups for targeting the lats")
                    .bodyPart("Back")
                    .build();

            ExerciseDefinition e20 = ExerciseDefinition.builder()
                    .name("Seated Cable Row")
                    .description("Targets the middle back and improves posture")
                    .bodyPart("Back")
                    .build();

            ExerciseDefinition e21 = ExerciseDefinition.builder()
                    .name("Incline Dumbbell Press")
                    .description("Focuses on the upper portion of the pectoral muscles")
                    .bodyPart("Chest")
                    .build();

            ExerciseDefinition e22 = ExerciseDefinition.builder()
                    .name("Plank")
                    .description("Isometric core exercise that builds stability and endurance")
                    .bodyPart("Abs")
                    .build();

            ExerciseDefinition e23 = ExerciseDefinition.builder()
                    .name("Hanging Leg Raise")
                    .description("Advanced core movement targeting lower abdominals")
                    .bodyPart("Abs")
                    .build();

            ExerciseDefinition e24 = ExerciseDefinition.builder()
                    .name("Standing Calf Raise")
                    .description("Isolation exercise for the gastrocnemius muscle")
                    .bodyPart("Calves")
                    .build();
            exerciseRepo.saveAll(java.util.List.of(
                    e1, e2, e3, e4, e5, e6, e7, e8, e9, e10, e11,
                    e12, e13, e14, e15, e16, e17, e18, e19, e20, e21, e22, e23, e24
            ));
        }
    }
}