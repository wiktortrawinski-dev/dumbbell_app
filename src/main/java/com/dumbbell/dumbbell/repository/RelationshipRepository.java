package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.Relationship;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RelationshipRepository extends JpaRepository<Relationship,Long> {
}
