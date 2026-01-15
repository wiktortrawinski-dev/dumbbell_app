package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.ExerciseDefinition;
import com.dumbbell.dumbbell.entity.LoggedExercise;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.entity.Workout;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class LoggedExerciseRepositoryTest {

    @Autowired
    private LoggedExerciseRepository loggedExerciseRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WorkoutRepository workoutRepository;

    @Autowired
    private ExerciseDefinitionRepository exerciseDefinitionRepository;

    @Test
    public void shouldCountExercisesPerformedByUser() {
        User user = User.builder().username("gymrat").emailAddress("gym@rat.pl").passwordHash("x").build();
        userRepository.save(user);

        ExerciseDefinition def = ExerciseDefinition.builder().name("Squat").build();
        exerciseDefinitionRepository.save(def);

        Workout w1 = Workout.builder().user(user).workoutDate(LocalDateTime.now()).build();
        workoutRepository.save(w1);

        LoggedExercise ex1 = LoggedExercise.builder().workout(w1).exerciseDefinition(def).build();
        LoggedExercise ex2 = LoggedExercise.builder().workout(w1).exerciseDefinition(def).build();

        loggedExerciseRepository.save(ex1);
        loggedExerciseRepository.save(ex2);

        int count = loggedExerciseRepository.countByWorkoutUserUserId(user.getUserId());

        assertThat(count).isEqualTo(2);
    }
}