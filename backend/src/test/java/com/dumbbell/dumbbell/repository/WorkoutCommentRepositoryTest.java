package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.entity.WorkoutComment;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class WorkoutCommentRepositoryTest {

    @Autowired
    private WorkoutCommentRepository commentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WorkoutRepository workoutRepository;

    @Test
    public void shouldFindCommentsOrderedByDateAndCountThem() throws InterruptedException {
        User autor = User.builder().username("autor").emailAddress("a@a.pl").passwordHash("x").build();
        User komentujacy = User.builder().username("komentator").emailAddress("k@k.pl").passwordHash("x").build();
        userRepository.save(autor);
        userRepository.save(komentujacy);

        Workout trening = Workout.builder().user(autor).workoutDate(LocalDateTime.now()).build();
        workoutRepository.save(trening);

        WorkoutComment c1 = WorkoutComment.builder().user(komentujacy).workout(trening).commentText("First!").build();
        commentRepository.save(c1);

        Thread.sleep(100);

        WorkoutComment c2 = WorkoutComment.builder().user(autor).workout(trening).commentText("Thanks!").build();
        commentRepository.save(c2);

        List<WorkoutComment> comments = commentRepository.findByWorkoutOrderByCreatedAtAsc(trening);
        long count = commentRepository.countByWorkout(trening);

        assertThat(count).isEqualTo(2);
        assertThat(comments).hasSize(2);
        assertThat(comments.get(0).getCommentText()).isEqualTo("First!");
        assertThat(comments.get(1).getCommentText()).isEqualTo("Thanks!");
    }
}