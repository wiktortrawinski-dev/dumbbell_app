package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.entity.WorkoutLike;
import com.dumbbell.dumbbell.entity.WorkoutLikeId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkoutLikeRepository extends JpaRepository<WorkoutLike, WorkoutLikeId> {

    long countByWorkout(Workout workout);

    boolean existsByUserAndWorkout(User follower, Workout workout);

    List<WorkoutLike> findByWorkout(Workout workout);
}
