package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.entity.WorkoutTemplate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class WorkoutTemplateRepositoryTest {

    @Autowired
    private WorkoutTemplateRepository templateRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    public void shouldFindTemplatesByUser() {
        User user = User.builder().username("planer").emailAddress("plan@plan.pl").passwordHash("x").build();
        userRepository.save(user);

        WorkoutTemplate t1 = WorkoutTemplate.builder().user(user).name("FBW A").build();
        WorkoutTemplate t2 = WorkoutTemplate.builder().user(user).name("FBW B").build();
        templateRepository.save(t1);
        templateRepository.save(t2);

        List<WorkoutTemplate> byId = templateRepository.findAllByUserUserId(user.getUserId());

        List<WorkoutTemplate> byName = templateRepository.findByUser_Username("planer");

        assertThat(byId).hasSize(2);
        assertThat(byName).hasSize(2);
        assertThat(byName.get(0).getName()).isEqualTo("FBW A");
    }
}