package com.dumbbell.dumbbell.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.dumbbell.dumbbell.entity.Test;

@Repository
public interface TestRepository extends JpaRepository<Test, Long> {
}