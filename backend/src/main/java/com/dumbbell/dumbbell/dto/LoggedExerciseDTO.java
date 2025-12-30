package com.dumbbell.dumbbell.dto;
import java.util.List;
import lombok.Data;

@Data
public class LoggedExerciseDTO {
    private Long exerciseDefinitionId;
    private List<LoggedSetDTO> sets;
}
