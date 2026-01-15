package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.dto.AchievementDTO;
import com.dumbbell.dumbbell.dto.AchievementDefinition;
import com.dumbbell.dumbbell.dto.StatsResponse;
import com.dumbbell.dumbbell.entity.WorkoutTemplate; // Upewnij się, że importujesz dobrą encję
import com.dumbbell.dumbbell.repository.*;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
public class StatsService {

    // --- Repozytoria (Wstrzykiwane przez Lomboka) ---
    private final WorkoutRepository workoutRepository;
    private final LoggedExerciseRepository loggedExerciseRepository;
    private final LoggedSetRepository loggedSetRepository;
    // Nowe repozytoria potrzebne do osiągnięć:
    private final RelationshipRepository relationshipRepository;
    private final WorkoutTemplateRepository templateRepository;

    // Format daty
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public StatsResponse calculateUserStats(Long userId) {

        // =================================================================================
        // CZĘŚĆ 1: STARE STATYSTYKI (Twoja dotychczasowa logika)
        // =================================================================================

        // 1. Całkowita liczba treningów
        int totalWorkouts = workoutRepository.countByUserUserId(userId);

        // 2. Całkowita liczba ćwiczeń
        int totalExercises = loggedExerciseRepository.countByWorkoutUserUserId(userId);

        // 3. Maksymalne ciężary (Przysiad)
        final String SQUAT_NAME = "Barbell Squat";
        Optional<Integer> maxSquatWeightOptional = loggedSetRepository
                .findMaxWeightByUserIdAndExerciseDefinitionName(userId, SQUAT_NAME);
        Integer maxSquatWeight = maxSquatWeightOptional.orElse(0);

        // 4. Maksymalne ciężary (Wyciskanie)
        final String BENCH_NAME = "Bench Press";
        Optional<Integer> maxBenchWeightOptional = loggedSetRepository
                .findMaxWeightByUserIdAndExerciseDefinitionName(userId, BENCH_NAME);
        Integer maxBenchWeight = maxBenchWeightOptional.orElse(0);

        final String DEADLIFT_NAME = "Deadlift";
        Optional<Integer> maxDeadliftWeightOptional = loggedSetRepository
                .findMaxWeightByUserIdAndExerciseDefinitionName(userId, DEADLIFT_NAME);
        Integer maxDeadliftWeight = maxDeadliftWeightOptional.orElse(0);

        // 5. Ostatnia data treningu
        String lastWorkoutDate = workoutRepository.findTopByUserUserIdOrderByWorkoutDateDesc(userId)
                .map(workout -> workout.getWorkoutDate().toLocalDate().format(DATE_FORMATTER))
                .orElse("No workouts");


        // =================================================================================
        // CZĘŚĆ 2: DANE DO OSIĄGNIĘĆ (Nowa logika)
        // =================================================================================

        // A. Znajomi
        long friendCount = relationshipRepository.countByFollowerUserId(userId);

        // B. Szablony (Pobieramy listę, żeby sprawdzić czy user coś stworzył)
        List<WorkoutTemplate> userTemplates = templateRepository.findAllByUserUserId(userId);
        boolean hasCreatedTemplate = userTemplates != null && !userTemplates.isEmpty();

        // C. Czasy treningów (dla Skowronka i Nocnego Marka)
        // Upewnij się, że masz tę metodę w WorkoutRepository (zwraca List<LocalDateTime>)
        List<LocalDateTime> workoutTimes = workoutRepository.findAllStartTimesByUserId(userId);

        Long totalTime = workoutRepository.sumAllSecondsDurationByUserId(userId);
        long totalWorkoutTime = (totalTime != null) ? totalTime : 0L;

        long averageWorkoutTime = (totalWorkouts > 0) ? (totalWorkoutTime / totalWorkouts) : 0;

        // D. Suma ciężarów (dla Bestii - opcjonalne, na razie 0 jeśli nie masz query)
        // Long totalWeightLifted = workoutRepository.sumTotalWeightLifted(userId);
        BigDecimal volume = workoutRepository.getTotalVolumeByUserId(userId);
        BigDecimal totalWeight = (volume != null) ? volume : BigDecimal.ZERO;


        // =================================================================================
        // CZĘŚĆ 3: WYLICZANIE OSIĄGNIĘĆ (Pętla po Enumie)
        // =================================================================================
        List<AchievementDTO> achievements = new ArrayList<>();

        for (AchievementDefinition def : AchievementDefinition.values()) {
            boolean isUnlocked = false;

            switch (def.getType()) {
                case WORKOUT_COUNT:
                    isUnlocked = totalWorkouts >= def.getTargetValue();
                    break;
                case FRIEND_COUNT:
                    isUnlocked = friendCount >= def.getTargetValue();
                    break;
                case TEMPLATE_CREATED:
                    isUnlocked = hasCreatedTemplate;
                    break;
                case TOTAL_WEIGHT:
                    long target_int = def.getTargetValue();
                    BigDecimal target_volume = BigDecimal.valueOf(target_int);
                    if (totalWeight.compareTo(target_volume) >= 0) {
                        isUnlocked = true;
                    }
                    break;
                case WORKOUT_BEFORE_HOUR:
                    // Sprawdź czy jakikolwiek trening był przed godziną X
                    isUnlocked = workoutTimes.stream()
                            .anyMatch(time -> time.getHour() < def.getTargetValue());
                    break;
                case WORKOUT_AFTER_HOUR:
                    // Sprawdź czy jakikolwiek trening był po godzinie Y
                    isUnlocked = workoutTimes.stream()
                            .anyMatch(time -> time.getHour() >= def.getTargetValue());
                    break;
            }

            achievements.add(new AchievementDTO(
                    def.name(),          // ID
                    def.getName(),       // Nazwa wyświetlana
                    def.getDescription(),
                    def.getIcon(),
                    isUnlocked
            ));
        }

        // Tworzymy obiekt odpowiedzi (używając Twojego konstruktora)
        StatsResponse response = new StatsResponse(
                totalWorkouts,
                totalExercises,
                maxSquatWeight,
                maxBenchWeight,
                maxDeadliftWeight,
                totalWeight,
                totalWorkoutTime,
                averageWorkoutTime,
                lastWorkoutDate,
                achievements
        );

        return response;
    }
}