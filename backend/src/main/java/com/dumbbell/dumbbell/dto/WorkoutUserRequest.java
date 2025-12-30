package com.dumbbell.dumbbell.dto;

import lombok.*;
import java.time.LocalDateTime;
import com.dumbbell.dumbbell.dto.LoggedExerciseDTO;
import java.util.List;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkoutUserRequest {
    private String title;
    private String notes;
    private LocalDateTime workoutDate;
    private int secondsDuration;
    private List<LoggedExerciseDTO> exercises;
}
