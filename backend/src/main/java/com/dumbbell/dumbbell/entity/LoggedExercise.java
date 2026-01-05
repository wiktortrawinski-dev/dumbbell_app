package com.dumbbell.dumbbell.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@ToString(exclude = {"workout", "exerciseDefinition"})
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(
        name = "logged_exercise"
)
public class LoggedExercise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loggedExerciseId;

    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name = "workout_id",
            referencedColumnName = "workoutId"
    )
    private Workout workout;

    @ManyToOne(
            optional = false
    )
    @JoinColumn(
            name = "exercise_definition_id",
            referencedColumnName = "exerciseDefinitionId"
    )
    private ExerciseDefinition exerciseDefinition;

    private int exerciseOrder;

    @OneToMany(mappedBy = "loggedExercise", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    @OrderBy("setNumber ASC")
    private List<LoggedSet> sets = new ArrayList<>();
}
