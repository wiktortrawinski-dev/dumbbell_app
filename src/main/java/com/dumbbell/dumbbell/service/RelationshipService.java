package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.entity.Relationship;
import com.dumbbell.dumbbell.entity.RelationshipId;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.RelationshipRepository;
import com.dumbbell.dumbbell.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RelationshipService {

    private final RelationshipRepository relationshipRepository;
    private final UserRepository userRepository;

    public RelationshipService(RelationshipRepository relationshipRepository, UserRepository userRepository) {
        this.relationshipRepository = relationshipRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public void followUser(Long followerId, long followedId) {
        if (followerId.equals(followedId)) {
            throw new IllegalArgumentException("Follower and Followed Ids are the same");
        }

        User follower = userRepository.findById(followerId)
                .orElseThrow(() -> new IllegalArgumentException("Follower not found"));
        User followed = userRepository.findById(followedId)
                .orElseThrow(() -> new IllegalArgumentException("Followed not found"));

        if (relationshipRepository.existsByFollowerAndFollowed(follower, followed)) {
            throw new IllegalArgumentException("Follower already follows followed");
        }

        Relationship relationship = Relationship.builder()
                .follower(follower)
                .followed(followed)
                .build();

        relationshipRepository.save(relationship);
    }

    @Transactional
    public void unfollowUser(Long followerId, Long followedId) {
        RelationshipId relationshipId = new RelationshipId(followerId, followedId);

        Relationship relationship = relationshipRepository.findById(relationshipId)
                .orElseThrow(() -> new IllegalArgumentException("Relationship not found"));

        relationshipRepository.delete(relationship);
    }

    public List<Relationship> getRelationshipsByFollower(User currentUser) {
        return relationshipRepository.findByFollower(currentUser);
    }
}
