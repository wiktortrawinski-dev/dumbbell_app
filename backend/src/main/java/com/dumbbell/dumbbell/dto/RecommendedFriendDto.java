package com.dumbbell.dumbbell.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RecommendedFriendDto {
    private Long userId;
    private String userName;
    private String profilePictureUrl;
}