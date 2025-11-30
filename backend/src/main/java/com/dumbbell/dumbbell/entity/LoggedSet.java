package com.dumbbell.dumbbell.entity.workout;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.core.log.LogDelegateFactory;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@ToString(exclude = "loggedExercise")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(
        name = "logged_set"
)
public class LoggedSet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loggedSetId;

    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name = "logged_exercise_id",
            referencedColumnName = "loggedExerciseId"
    )
    private LoggedExercise loggedExercise;

    private int setNumber;

    private int reps;

    private BigDecimal weight;
}
