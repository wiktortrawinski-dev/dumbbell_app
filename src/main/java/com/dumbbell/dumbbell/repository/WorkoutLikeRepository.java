package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.WorkoutLike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkoutLikeRepository extends JpaRepository<WorkoutLike,Long> {
}
