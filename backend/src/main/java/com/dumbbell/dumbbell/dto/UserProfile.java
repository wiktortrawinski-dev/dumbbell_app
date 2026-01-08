package com.dumbbell.dumbbell.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserProfile{
    private String username;
    private String email;
    private String bio;
    private long followersCount;
    private long followingCount;
    private String profilePictureUrl;
    boolean isFollowed;
}