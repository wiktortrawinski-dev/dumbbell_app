package com.dumbbell.dumbbell.dto;

import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
public class WorkoutDetailsDTO {
    private Long workoutId;
    private String title;
    private String notes;
    private Integer secondsDuration;
    private String workoutDate;
    private List<LoggedExerciseRequestDTO> loggedExercises;
}