package com.dumbbell.dumbbell.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class WorkoutTemplateResponse {
    private Long id;
    private String name;
    private List<TemplateExerciseDTO> exercises;

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class TemplateExerciseDTO {
        private Long exerciseId;
        private String exerciseName;
        private String bodyPart;
        private int order;
    }
}