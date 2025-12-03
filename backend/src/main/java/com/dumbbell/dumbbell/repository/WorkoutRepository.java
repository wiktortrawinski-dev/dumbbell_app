package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.Workout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkoutRepository extends JpaRepository<Workout, Long> {

    @Query("SELECT w FROM Workout w " +
            "WHERE w.user.userId IN " +
            "(SELECT r.followed.userId FROM Relationship r WHERE r.follower.userId = :currentUserId) " +
            "ORDER BY w.workoutDate DESC")
    List<Workout> findFriendsWorkouts(Long currentUserId);

    List<Workout> findByUserUserId(Long userId);
}

