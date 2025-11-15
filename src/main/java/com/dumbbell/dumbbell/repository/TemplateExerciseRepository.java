package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.TemplateExercise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TemplateExerciseRepository extends JpaRepository<TemplateExercise,Long> {
}
