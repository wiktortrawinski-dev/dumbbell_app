package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.ExerciseDefinition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExerciseDefinitionRepository extends JpaRepository<ExerciseDefinition,Long> {
}
