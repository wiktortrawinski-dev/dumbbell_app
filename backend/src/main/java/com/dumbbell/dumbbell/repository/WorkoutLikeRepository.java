package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.entity.WorkoutLike;
import com.dumbbell.dumbbell.entity.WorkoutLikeId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WorkoutLikeRepository extends JpaRepository<WorkoutLike, WorkoutLikeId> {

    long countByWorkout(Workout workout);

    boolean existsByWorkoutAndUser(Workout workout, User user);

    List<WorkoutLike> findByWorkout(Workout workout);

    Optional<WorkoutLike> findByWorkoutAndUser(Workout workout, User user);
}
