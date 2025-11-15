package com.dumbbell.dumbbell.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@ToString(exclude = {"follower", "followed"})
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(
        name = "relationship"
)
@IdClass(RelationshipId.class)
public class Relationship {

    @Id
    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name = "follower",
            referencedColumnName = "userId"
    )
    private User follower;

    @Id
    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name = "followed",
            referencedColumnName = "userId"
    )
    private User followed;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime followedAt;

}
