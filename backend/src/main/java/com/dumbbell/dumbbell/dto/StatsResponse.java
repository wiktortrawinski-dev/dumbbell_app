package com.dumbbell.dumbbell.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@AllArgsConstructor
public class StatsResponse {

    private final int totalWorkouts; // Całkowita liczba ukończonych treningów
    private final int totalExercises; // Całkowita liczba wykonanych ćwiczeń
    private final int maxSquatWeight; // Największy ciężar w przysiadzie
    private final int maxBenchWeight; // Największy ciężar w wyciskaniu
    private final int maxDeadliftWeight;
    private final BigDecimal totalWeight;
    private final long totalWorkoutTime;
    private final long averageWorkoutTime;
    private final String lastWorkoutDate; // Data ostatniego treningu
    private final List<AchievementDTO> achievements;
}