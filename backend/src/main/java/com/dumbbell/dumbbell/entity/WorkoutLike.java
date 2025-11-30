package com.dumbbell.dumbbell.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@ToString(exclude = {"user", "workout"})
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(
        name = "workout_like"
)
@IdClass(WorkoutLikeId.class)
public class WorkoutLike {

    @Id
    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name = "user_id",
            referencedColumnName = "userId"
    )
    private User user;

    @Id
    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name = "workout_id",
            referencedColumnName = "workoutId"
    )
    private Workout workout;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
