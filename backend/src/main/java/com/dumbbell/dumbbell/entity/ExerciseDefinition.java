package com.dumbbell.dumbbell.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(
        name = "exercise_definition"
)
public class ExerciseDefinition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long exerciseDefinitionId;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;
    private String videoUrl;
    private String bodyPart;
}
