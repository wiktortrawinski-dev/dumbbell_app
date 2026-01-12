package com.dumbbell.dumbbell.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FriendDto {

    private long userId;

    private String userName;

    private String profilePictureUrl;
}
