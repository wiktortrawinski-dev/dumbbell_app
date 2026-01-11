package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.WorkoutTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface WorkoutTemplateRepository extends JpaRepository<WorkoutTemplate,Long> {
    List<WorkoutTemplate> findByUser_Username(String username);
    List<WorkoutTemplate> findAllByUserUserId(Long userId);
}
