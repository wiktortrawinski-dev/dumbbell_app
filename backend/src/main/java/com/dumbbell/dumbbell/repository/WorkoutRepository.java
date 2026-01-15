package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.Workout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface WorkoutRepository extends JpaRepository<Workout, Long> {

    @Query("SELECT w FROM Workout w " +
            "WHERE w.user.userId IN " +
            "(SELECT r.followed.userId FROM Relationship r WHERE r.follower.userId = :currentUserId) " +
            "ORDER BY w.workoutDate DESC")
    List<Workout> findFriendsWorkouts(@Param("currentUserId") Long currentUserId);

    List<Workout> findByUserUserId(Long userId);

    int countByUserUserId(Long userId);

    Optional<Workout> findTopByUserUserIdOrderByWorkoutDateDesc(Long userId);

    List<Workout> findByUserUserIdOrderByWorkoutDateDesc(Long userId);

    @Query("SELECT w.workoutDate FROM Workout w WHERE w.user.userId = :userId")
    List<LocalDateTime> findAllStartTimesByUserId(Long userId);

    @Query("SELECT sum(w.secondsDuration) FROM Workout w WHERE w.user.userId = :userId")
    Long sumAllSecondsDurationByUserId(Long userId);

    @Query("SELECT SUM(ls.weight * ls.reps) " +
            "FROM LoggedSet ls " +
            "JOIN ls.loggedExercise le " +
            "JOIN le.workout w " +
            "WHERE w.user.id = :userId")
    BigDecimal getTotalVolumeByUserId(Long userId);
}