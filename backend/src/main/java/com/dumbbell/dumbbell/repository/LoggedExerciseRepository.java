package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.LoggedExercise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoggedExerciseRepository extends JpaRepository<LoggedExercise,Long> {

    int countByWorkoutUserUserId(Long userId);
}
