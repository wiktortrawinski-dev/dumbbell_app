package com.dumbbell.dumbbell.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@ToString(exclude = {"user", "workout"})
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(
        name = "workout_comment"
)
public class WorkoutComment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long workoutCommentId;

    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name = "user_id",
            referencedColumnName = "userId"
    )
    private User user;

    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name = "workout_id",
            referencedColumnName = "workoutId"
    )
    private Workout workout;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String commentText;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
