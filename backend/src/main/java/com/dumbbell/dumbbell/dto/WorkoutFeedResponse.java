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
    private Long userId;
    private String username;
    private String profilePictureUrl;

    private String title;
    private LocalDateTime date;
    private int duration;
    private String notes;

    private boolean liked;
    private long likes;
    private long comments;
}