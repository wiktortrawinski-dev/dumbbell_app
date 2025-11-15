package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.LoggedSet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoggedSetRepository extends JpaRepository<LoggedSet,Long> {
}
