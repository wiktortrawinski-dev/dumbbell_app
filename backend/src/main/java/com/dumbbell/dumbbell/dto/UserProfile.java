package com.dumbbell.dumbbell.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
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

    @JsonProperty("isFollowed")
    private boolean isFollowed;
}