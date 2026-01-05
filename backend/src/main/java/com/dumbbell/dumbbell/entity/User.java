package com.dumbbell.dumbbell.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(
        name = "tbl_user"
)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    @Column(unique = true)
    private String username;
    private String passwordHash;

    @Column(
            name = "email_address",
            nullable = false,
            unique = true
    )
    private String emailAddress;
    private String userRole;
    private String profilePictureUrl;

    @Column(
            name = "bio",
            length = 400,
            columnDefinition = "TEXT"
    )
    private String bio;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
