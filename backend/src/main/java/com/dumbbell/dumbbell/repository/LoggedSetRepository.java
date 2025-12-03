package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.LoggedSet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface LoggedSetRepository extends JpaRepository<LoggedSet,Long> {
    @Query("SELECT MAX(ls.weight) FROM LoggedSet ls " +
            "JOIN ls.loggedExercise le " +               // 1. Dołącz do LoggedExercise
            "JOIN le.exerciseDefinition ed " +           // 2. Dołącz do ExerciseDefinition (aby filtrować po nazwie)
            "JOIN le.workout w " +                       // 3. Dołącz do Workout
            "WHERE w.user.id = :userId " +               // 4. Filtruj po ID użytkownika z Workout
            "AND ed.name = :exerciseDefinitionName")
    Optional<Integer> findMaxWeightByUserIdAndExerciseDefinitionName(
            @Param("userId") Long userId,
            @Param("exerciseDefinitionName") String exerciseDefinitionName
    );
}
