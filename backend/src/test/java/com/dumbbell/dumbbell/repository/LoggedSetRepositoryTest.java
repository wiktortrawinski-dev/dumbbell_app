package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class LoggedSetRepositoryTest {

    @Autowired
    private LoggedSetRepository loggedSetRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WorkoutRepository workoutRepository;

    @Autowired
    private ExerciseDefinitionRepository exerciseDefinitionRepository;

    @Autowired
    private LoggedExerciseRepository loggedExerciseRepository;

    @Test
    public void shouldFindMaxWeightForSpecificUserAndExercise() {
        User user = User.builder().username("strongman").emailAddress("strong@gym.pl").passwordHash("x").build();
        userRepository.save(user);

        ExerciseDefinition benchPress = ExerciseDefinition.builder().name("Bench Press").build();
        exerciseDefinitionRepository.save(benchPress);

        Workout workout = Workout.builder().user(user).workoutDate(LocalDateTime.now()).build();
        workoutRepository.save(workout);

        LoggedExercise loggedExercise = LoggedExercise.builder()
                .workout(workout)
                .exerciseDefinition(benchPress)
                .build();
        loggedExerciseRepository.save(loggedExercise);

        LoggedSet set1 = LoggedSet.builder().loggedExercise(loggedExercise).weight(new BigDecimal("100")).reps(5).setNumber(1).build();
        LoggedSet set2 = LoggedSet.builder().loggedExercise(loggedExercise).weight(new BigDecimal("120")).reps(1).setNumber(2).build(); // TO JEST MAX
        LoggedSet set3 = LoggedSet.builder().loggedExercise(loggedExercise).weight(new BigDecimal("80")).reps(10).setNumber(3).build();

        loggedSetRepository.save(set1);
        loggedSetRepository.save(set2);
        loggedSetRepository.save(set3);

        Optional<Integer> maxWeight = loggedSetRepository.findMaxWeightByUserIdAndExerciseDefinitionName(user.getUserId(), "Bench Press");

        assertThat(maxWeight).isPresent();
        assertThat(maxWeight.get()).isEqualTo(120);
    }
}