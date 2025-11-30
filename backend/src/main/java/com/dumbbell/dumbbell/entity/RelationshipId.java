package com.dumbbell.dumbbell.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class RelationshipId implements Serializable {

    private Long follower;
    private Long followed;
}