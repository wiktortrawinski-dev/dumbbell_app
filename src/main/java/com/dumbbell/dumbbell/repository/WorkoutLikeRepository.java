package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.WorkoutLike;
import com.dumbbell.dumbbell.entity.WorkoutLikeId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkoutLikeRepository extends JpaRepository<WorkoutLike, WorkoutLikeId> {
}
