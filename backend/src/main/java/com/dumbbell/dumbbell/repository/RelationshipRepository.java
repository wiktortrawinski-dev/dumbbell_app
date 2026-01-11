package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.Relationship;
import com.dumbbell.dumbbell.entity.RelationshipId;
import com.dumbbell.dumbbell.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import javax.management.relation.Relation;
import java.util.List;

@Repository
public interface RelationshipRepository extends JpaRepository<Relationship, RelationshipId> {

    List<Relationship> findByFollower(User follower);

    List<Relationship> findByFollowed(User followed);

    // useful to button: follow, unfollow
    boolean existsByFollowerAndFollowed(User follower, User followed);

    long countByFollower(User follower);
    long countByFollowed(User followed);
    long countByFollowerUserId(Long followerId);

    @Query("SELECT r.followed FROM Relationship r WHERE r.follower.userId = :currentUserId")
    List<User> findFriends(Long currentUserId);
}
