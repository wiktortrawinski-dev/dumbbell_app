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
        if (exerciseRepo.count() == 0) {
            ExerciseDefinition e1 = ExerciseDefinition.builder()
                    .name("Przysiad ze sztangą")
                    .description("Klasyczne przysiady z obciążeniem, angażują nogi i pośladki")
                    .bodyPart("Nogi")
                    .build();

            ExerciseDefinition e2 = ExerciseDefinition.builder()
                    .name("Wyciskanie na ławce poziomej")
                    .description("Ćwiczenie na klatkę piersiową z wykorzystaniem sztangi")
                    .bodyPart("Klatka piersiowa")
                    .build();

            ExerciseDefinition e3 = ExerciseDefinition.builder()
                    .name("Martwy ciąg")
                    .description("Podstawowe ćwiczenie na plecy, pośladki i nogi")
                    .bodyPart("Plecy")
                    .build();

            ExerciseDefinition e4 = ExerciseDefinition.builder()
                    .name("Podciąganie na drążku")
                    .description("Ćwiczenie na szerokie mięśnie grzbietu")
                    .bodyPart("Plecy")
                    .build();

            ExerciseDefinition e5 = ExerciseDefinition.builder()
                    .name("Pompki")
                    .description("Ćwiczenie z masą własnego ciała, angażuje klatkę piersiową i tricepsy")
                    .bodyPart("Klatka piersiowa")
                    .build();


            exerciseRepo.saveAll(java.util.List.of(e1, e2, e3, e4, e5));
        }
    }
}