package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
    Optional<User> findByEmailAddress(String emailAddress);
    boolean existsByUsername(String username);
    boolean existsByEmailAddress(String emailAddress);

    @Query("SELECT u FROM User u WHERE u.userId != :currentUserId AND u.userId NOT IN " +
            "(SELECT r.followed.userId FROM Relationship r WHERE r.follower.userId = :currentUserId)")
    List<User> findUsersToFollow(Long currentUserId);
}
