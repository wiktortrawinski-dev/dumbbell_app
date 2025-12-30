package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.Workout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WorkoutRepository extends JpaRepository<Workout, Long> {

    @Query("SELECT w FROM Workout w " +
            "WHERE w.user.userId IN " +
            "(SELECT r.followed.userId FROM Relationship r WHERE r.follower.userId = :currentUserId) " +
            "ORDER BY w.workoutDate DESC")
    List<Workout> findFriendsWorkouts(Long currentUserId);

    List<Workout> findByUserUserId(Long userId);

    // 1. Zlicza całkowitą liczbę obiektów Workout (treningów) dla danego użytkownika
    int countByUserUserId(Long userId);

    // 2. Znajduje jeden (Top) ostatni trening, sortując po dacie malejąco.
    // Metoda jest używana, aby pobrać datę ostatniego treningu.
    Optional<Workout> findTopByUserUserIdOrderByWorkoutDateDesc(Long userId);

    List<Workout> findByUserUserIdOrderByWorkoutDateDesc(Long userId);
}

