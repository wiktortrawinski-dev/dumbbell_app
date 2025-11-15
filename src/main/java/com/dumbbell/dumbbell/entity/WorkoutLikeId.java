package com.dumbbell.dumbbell.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkoutLikeId implements Serializable {

    private Long user;
    private Long workout;
}
