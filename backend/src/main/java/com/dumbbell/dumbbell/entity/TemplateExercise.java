package com.dumbbell.dumbbell.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@ToString(exclude = {"workoutTemplate", "exerciseDefinition"})
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(
        name = "template_exercise"
)
public class TemplateExercise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long templateExerciseId;

    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name = "workout_template_id",
            referencedColumnName = "workoutTemplateId"
    )
    private WorkoutTemplate workoutTemplate;

    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name = "exercise_definition_id",
            referencedColumnName = "exerciseDefinitionId"
    )
    private ExerciseDefinition exerciseDefinition;

//    private int targetSets;
//
//    private int maxReps;
//
//    private int minReps;

    @Column(nullable = false)
    private int exerciseOrder;
}
