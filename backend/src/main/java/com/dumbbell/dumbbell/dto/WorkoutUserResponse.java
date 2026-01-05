package com.dumbbell.dumbbell.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkoutUserResponse {
    private Long workoutId;
    private String username;
    private String title;
    private String notes;
    private LocalDateTime workoutDate;
    private int secondsDuration;
}

