package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.dto.StatsResponse;
import com.dumbbell.dumbbell.repository.LoggedExerciseRepository;
import com.dumbbell.dumbbell.repository.LoggedSetRepository;
import com.dumbbell.dumbbell.repository.WorkoutRepository;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StatsService {

    // Wstrzykujemy Repozytoria, aby mieć dostęp do bazy danych
    private final WorkoutRepository workoutRepository;
    private final LoggedExerciseRepository loggedExerciseRepository;
    private final LoggedSetRepository loggedSetRepository;

    // Uproszczony format daty
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    // Metoda obliczająca statystyki dla danego użytkownika (zakładamy, że działa na Long userId)
    public StatsResponse calculateUserStats(Long userId) {

        // --- 1. Całkowita liczba treningów ---
        int totalWorkouts = workoutRepository.countByUserUserId(userId);

        // --- 2. Całkowita liczba ćwiczeń ---
        int totalExercises = loggedExerciseRepository.countByWorkoutUserUserId(userId);

        // --- 3. Maksymalne ciężary (Przysiad i Wyciskanie) ---
        // Z uwagi na złożoność zapytań SQL dla MAX(waga*powtórzenia) na różnych tabelach,
        // to są tylko MOCKOWE (udawane) wartości. W prawdziwym projekcie użyłbyś
        // bardziej zaawansowanych zapytań SQL/JPQL.
        final String SQUAT_NAME = "Przysiad ze sztangą";
        Optional<Integer> maxSquatWeightOptional = loggedSetRepository
                .findMaxWeightByUserIdAndExerciseDefinitionName(userId, SQUAT_NAME);
        Integer maxSquatWeight = maxSquatWeightOptional.orElse(0);

        final String BENCH_NAME = "Wyciskanie na ławce poziomej";
        Optional<Integer> maxBenchWeightOptional = loggedSetRepository
                .findMaxWeightByUserIdAndExerciseDefinitionName(userId, BENCH_NAME);
        Integer maxBenchWeight = maxBenchWeightOptional.orElse(0);


        // --- 4. Ostatnia data treningu ---
        String lastWorkoutDate = workoutRepository.findTopByUserUserIdOrderByWorkoutDateDesc(userId)
                .map(workout -> workout.getWorkoutDate().toLocalDate().format(DATE_FORMATTER))
                .orElse("Brak danych"); // Zwróć "Brak danych", jeśli nie ma treningów

        return new StatsResponse(
                totalWorkouts,
                totalExercises,
                maxSquatWeight,
                maxBenchWeight,
                lastWorkoutDate
        );
    }
}