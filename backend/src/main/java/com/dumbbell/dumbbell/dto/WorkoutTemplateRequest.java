package com.dumbbell.dumbbell.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkoutTemplateRequest {
    private String title;
    private List<Long> exerciseIds; 
}