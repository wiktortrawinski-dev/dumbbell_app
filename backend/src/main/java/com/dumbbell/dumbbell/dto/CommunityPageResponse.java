package com.dumbbell.dumbbell.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CommunityPageResponse {

    private List<RecommendedFriendDto> recommendedFriends;

    private List<WorkoutFeedResponse> workouts;

    private List<FriendDto> friends;
}
