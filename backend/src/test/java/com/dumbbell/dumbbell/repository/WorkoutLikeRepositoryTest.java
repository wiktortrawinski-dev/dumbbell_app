package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.entity.WorkoutLike;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class WorkoutLikeRepositoryTest {

    @Autowired
    private WorkoutLikeRepository workoutLikeRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WorkoutRepository workoutRepository;

    @Test
    public void shouldCountLikesAndCheckIfUserLiked() {
        User autor = User.builder().username("autor").emailAddress("autor@wp.pl").passwordHash("x").build();
        User fan = User.builder().username("fan").emailAddress("fan@wp.pl").passwordHash("x").build();

        userRepository.save(autor);
        userRepository.save(fan);

        Workout trening = Workout.builder()
                .user(autor)
                .title("Martwy ciąg")
                .workoutDate(LocalDateTime.now())
                .secondsDuration(120)
                .build();

        workoutRepository.save(trening);

        WorkoutLike like = WorkoutLike.builder()
                .user(fan)
                .workout(trening)
                .createdAt(LocalDateTime.now())
                .build();

        workoutLikeRepository.save(like);

        boolean czyFanPolubil = workoutLikeRepository.existsByWorkoutAndUser(trening, fan);
        boolean czyAutorPolubil = workoutLikeRepository.existsByWorkoutAndUser(trening, autor);
        long liczbaLajkow = workoutLikeRepository.countByWorkout(trening);

        assertThat(czyFanPolubil).isTrue();
        assertThat(czyAutorPolubil).isFalse();
        assertThat(liczbaLajkow).isEqualTo(1);
    }
}