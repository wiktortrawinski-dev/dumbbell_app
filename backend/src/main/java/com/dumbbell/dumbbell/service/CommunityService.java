package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.dto.CommunityPageResponse;
import com.dumbbell.dumbbell.dto.FriendDto;
import com.dumbbell.dumbbell.dto.WorkoutFeedResponse;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.repository.RelationshipRepository;
import com.dumbbell.dumbbell.repository.UserRepository;
import com.dumbbell.dumbbell.repository.WorkoutRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommunityService {

    private final WorkoutRepository workoutRepository;
    private final RelationshipRepository relationshipRepository;

    public CommunityPageResponse getCommunityPage(Long currentUserId) {

        List<WorkoutFeedResponse> workouts = getFriendsWorkouts(currentUserId);

        List<FriendDto> friends = getFriends(currentUserId);

        return CommunityPageResponse.builder()
                .workouts(workouts)
                .friends(friends)
                .build();
    }

    public List<WorkoutFeedResponse> getFriendsWorkouts(Long currentUserId) {

        List<Workout> workouts = workoutRepository.findFriendsWorkouts(currentUserId);

        return workouts.stream()
                .map(this::mapToFeedResponse)
                .collect(Collectors.toList());
    }

    private WorkoutFeedResponse mapToFeedResponse(Workout workout) {
        return WorkoutFeedResponse.builder()
                .workoutId(workout.getWorkoutId())
                .username(workout.getUser().getUsername())
                .title(workout.getTitle())
                .date(workout.getWorkoutDate())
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
                .build();
    }
}