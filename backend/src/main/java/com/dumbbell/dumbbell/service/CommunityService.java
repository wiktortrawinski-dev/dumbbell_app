package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.dto.CommunityPageResponse;
import com.dumbbell.dumbbell.dto.FriendDto;
import com.dumbbell.dumbbell.dto.RecommendedFriendDto;
import com.dumbbell.dumbbell.dto.WorkoutFeedResponse;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommunityService {

    private final WorkoutRepository workoutRepository;
    private final RelationshipRepository relationshipRepository;
    private final WorkoutLikeRepository workoutLikeRepository;
    private final WorkoutCommentRepository workoutCommentRepository;
    private final UserRepository userRepository;

    public CommunityPageResponse getCommunityPage(Long currentUserId) {
        List<RecommendedFriendDto> recommendedFriends = getRecommendedFriends(currentUserId);
        List<WorkoutFeedResponse> workouts = getFriendsWorkouts(currentUserId);
        List<FriendDto> friends = getFriends(currentUserId);

        return CommunityPageResponse.builder()
                .recommendedFriends(recommendedFriends)
                .workouts(workouts)
                .friends(friends)
                .build();
    }

    public List<RecommendedFriendDto> getRecommendedFriends(Long currentUserId) {
        List<User> potentialFriends = userRepository.findUsersToFollow(currentUserId);
        return potentialFriends.stream()
                .limit(20)
                .map(this::mapToRecommendedDto)
                .collect(Collectors.toList());
    }

    private RecommendedFriendDto mapToRecommendedDto(User user) {
        return RecommendedFriendDto.builder()
                .userId(user.getUserId())
                .userName(user.getUsername())
                .profilePictureUrl(user.getProfilePictureUrl())
                .build();
    }

    public List<WorkoutFeedResponse> getFriendsWorkouts(Long currentUserId) {
        User currentUser = userRepository.findById(currentUserId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Workout> workouts = workoutRepository.findFriendsWorkouts(currentUserId);

        return workouts.stream()
                .map(workout -> mapToFeedResponse(workout, currentUser))
                .collect(Collectors.toList());
    }

    private WorkoutFeedResponse mapToFeedResponse(Workout workout, User currentUser) {
        long likeCount = workoutLikeRepository.countByWorkout(workout);
        long commentCount = workoutCommentRepository.countByWorkout(workout);
        boolean isLikedByMe = workoutLikeRepository.existsByWorkoutAndUser(workout, currentUser);

        return WorkoutFeedResponse.builder()
                .workoutId(workout.getWorkoutId())
                .userId(workout.getUser().getUserId())
                .username(workout.getUser().getUsername())
                .profilePictureUrl(workout.getUser().getProfilePictureUrl())
                .title(workout.getTitle())
                .date(workout.getWorkoutDate())
                .duration(workout.getSecondsDuration())
                .likes(likeCount)
                .comments(commentCount)
                .liked(isLikedByMe)
                .build();
    }

    public List<FriendDto> getFriends(Long currentUserId) {
        List<User> users = relationshipRepository.findFriends(currentUserId);
        return users.stream()
                .map(this::mapToFriendDto)
                .collect(Collectors.toList());
    }

    private FriendDto mapToFriendDto(User user) {
        return FriendDto.builder()
                .userId(user.getUserId())
                .userName(user.getUsername())
                .profilePictureUrl(user.getProfilePictureUrl())
                .build();
    }
}