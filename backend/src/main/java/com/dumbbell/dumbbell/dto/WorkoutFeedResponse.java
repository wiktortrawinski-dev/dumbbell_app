package com.dumbbell.dumbbell.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class WorkoutFeedResponse {

    private Long workoutId;
    private String username;
    private String title;
    private LocalDateTime date;

    // Optional:
    // private int durationMinutes;
    // private int likeCount;
}