package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.entity.WorkoutComment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkoutCommentRepository extends JpaRepository<WorkoutComment,Long> {

    List<WorkoutComment> findByWorkoutOrderByCreatedAtAsc(Workout workout);

    long countByWorkout(Workout workout);
}
