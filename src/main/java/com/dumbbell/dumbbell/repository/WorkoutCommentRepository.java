package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.WorkoutComment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkoutCommentRepository extends JpaRepository<WorkoutComment,Long> {
}
