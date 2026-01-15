package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.Relationship;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.entity.Workout;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class WorkoutRepositoryTest {

    @Autowired
    private WorkoutRepository workoutRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RelationshipRepository relationshipRepository;

    @Test
    public void shouldFindOnlyFriendsWorkouts() {
        User ja = User.builder().username("ja_w_feedzie").emailAddress("ja_feed@wp.pl").passwordHash("x").build();
        User przyjaciel = User.builder().username("przyjaciel").emailAddress("przyj@wp.pl").passwordHash("x").build();
        User obcy = User.builder().username("obcy").emailAddress("obcy@wp.pl").passwordHash("x").build();

        userRepository.save(ja);
        userRepository.save(przyjaciel);
        userRepository.save(obcy);

        Relationship r = Relationship.builder().follower(ja).followed(przyjaciel).followedAt(LocalDateTime.now()).build();
        relationshipRepository.save(r);

        Workout treningPrzyjaciela = Workout.builder()
                .user(przyjaciel)
                .title("Klatka")
                .workoutDate(LocalDateTime.now())
                .secondsDuration(3600)
                .build();

        Workout treningObcego = Workout.builder()
                .user(obcy)
                .title("Nogi")
                .workoutDate(LocalDateTime.now())
                .secondsDuration(3600)
                .build();

        workoutRepository.save(treningPrzyjaciela);
        workoutRepository.save(treningObcego);

        List<Workout> feed = workoutRepository.findFriendsWorkouts(ja.getUserId());

        assertThat(feed).hasSize(1);
        assertThat(feed.get(0).getTitle()).isEqualTo("Klatka");
        assertThat(feed.get(0).getUser().getUsername()).isEqualTo("przyjaciel");
    }

    @Test
    public void shouldSumDurationCorrectly() {
        User biegacz = User.builder().username("biegacz").emailAddress("run@wp.pl").passwordHash("x").build();
        userRepository.save(biegacz);

        Workout w1 = Workout.builder().user(biegacz).title("Bieg 1").secondsDuration(100).workoutDate(LocalDateTime.now()).build();
        Workout w2 = Workout.builder().user(biegacz).title("Bieg 2").secondsDuration(200).workoutDate(LocalDateTime.now()).build();

        workoutRepository.save(w1);
        workoutRepository.save(w2);

        long suma = workoutRepository.sumAllSecondsDurationByUserId(biegacz.getUserId());

        assertThat(suma).isEqualTo(300);
    }
}