package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.entity.Relationship;
import com.dumbbell.dumbbell.entity.RelationshipId;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.RelationshipRepository;
import com.dumbbell.dumbbell.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RelationshipServiceTest {

    @Mock
    private RelationshipRepository relationshipRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private RelationshipService relationshipService;

    @Test
    void followUser() {
        // GIVEN
        Long followerId = 1L;
        Long followedId = 2L;
        User follower = new User();
        User followed = new User();

        when(userRepository.findById(followerId)).thenReturn(Optional.of(follower));
        when(userRepository.findById(followedId)).thenReturn(Optional.of(followed));
        when(relationshipRepository.existsByFollowerAndFollowed(follower, followed)).thenReturn(false);

        relationshipService.followUser(followerId, followedId);

        verify(relationshipRepository, times(1)).save(any(Relationship.class));
        verify(userRepository, times(2)).findById(anyLong());
    }

    @Test
    void unfollowUser() {
        // GIVEN
        Long followerId = 1L;
        Long followedId = 2L;
        RelationshipId relId = new RelationshipId(followerId, followedId);
        Relationship relationship = new Relationship();

        when(relationshipRepository.findById(relId)).thenReturn(Optional.of(relationship));

        relationshipService.unfollowUser(followerId, followedId);
        verify(relationshipRepository, times(1)).delete(relationship);
    }

    @Test
    void getRelationshipsByFollower() {
        User currentUser = new User();
        List<Relationship> mockRelationships = List.of(new Relationship(), new Relationship());
        when(relationshipRepository.findByFollower(currentUser)).thenReturn(mockRelationships);

        List<Relationship> result = relationshipService.getRelationshipsByFollower(currentUser);

        assertNotNull(result);
        assertEquals(2, result.size());
        verify(relationshipRepository, times(1)).findByFollower(currentUser);
    }
}