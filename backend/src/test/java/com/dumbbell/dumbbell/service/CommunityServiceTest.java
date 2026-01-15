package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.dto.CommunityPageResponse;
import com.dumbbell.dumbbell.dto.FriendDto;
import com.dumbbell.dumbbell.dto.RecommendedFriendDto;
import com.dumbbell.dumbbell.dto.WorkoutFeedResponse;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.repository.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CommunityServiceTest {

    @Mock
    private WorkoutRepository workoutRepository;
    @Mock
    private RelationshipRepository relationshipRepository;
    @Mock
    private WorkoutLikeRepository workoutLikeRepository;
    @Mock
    private WorkoutCommentRepository workoutCommentRepository;
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private CommunityService communityService;

    private final Long userId = 1L;

    @Test
    void getCommunityPage() {
        User mockUser = User.builder().userId(userId).username("me").build();
        User potentialFriend = User.builder().userId(2L).username("recommended").build();
        User friend = User.builder().userId(3L).username("friend").build();
        Workout workout = Workout.builder().workoutId(10L).user(friend).title("Morning Workout").build();

        when(userRepository.findUsersToFollow(userId)).thenReturn(List.of(potentialFriend));
        when(userRepository.findById(userId)).thenReturn(Optional.of(mockUser));
        when(workoutRepository.findFriendsWorkouts(userId)).thenReturn(List.of(workout));
        when(relationshipRepository.findFriends(userId)).thenReturn(List.of(friend));

        when(workoutLikeRepository.countByWorkout(workout)).thenReturn(5L);
        when(workoutCommentRepository.countByWorkout(workout)).thenReturn(2L);
        when(workoutLikeRepository.existsByWorkoutAndUser(workout, mockUser)).thenReturn(true);

        CommunityPageResponse response = communityService.getCommunityPage(userId);

        assertNotNull(response);
        assertEquals(1, response.getRecommendedFriends().size());
        assertEquals(1, response.getWorkouts().size());
        assertEquals(1, response.getFriends().size());

        assertEquals("recommended", response.getRecommendedFriends().get(0).getUserName());
        assertEquals("friend", response.getFriends().get(0).getUserName());
        assertTrue(response.getWorkouts().get(0).isLiked());
    }

    @Test
    void getRecommendedFriends() {
        User user = User.builder().userId(2L).username("recUser").build();
        when(userRepository.findUsersToFollow(userId)).thenReturn(List.of(user));

        List<RecommendedFriendDto> result = communityService.getRecommendedFriends(userId);

        assertEquals(1, result.size());
        assertEquals("recUser", result.get(0).getUserName());
        verify(userRepository).findUsersToFollow(userId);
    }

    @Test
    void getFriendsWorkouts() {
        User currentUser = User.builder().userId(userId).build();
        User friend = User.builder().userId(2L).username("friend").build();
        Workout workout = Workout.builder().workoutId(100L).user(friend).build();

        when(userRepository.findById(userId)).thenReturn(Optional.of(currentUser));
        when(workoutRepository.findFriendsWorkouts(userId)).thenReturn(List.of(workout));
        List<WorkoutFeedResponse> result = communityService.getFriendsWorkouts(userId);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(100L, result.get(0).getWorkoutId());
        verify(workoutLikeRepository).countByWorkout(any());
    }

    @Test
    void getFriends() {
        User friend = User.builder().userId(5L).username("buddy").build();
        when(relationshipRepository.findFriends(userId)).thenReturn(List.of(friend));

        List<FriendDto> result = communityService.getFriends(userId);

        assertEquals(1, result.size());
        assertEquals("buddy", result.get(0).getUserName());
        verify(relationshipRepository).findFriends(userId);
    }
}