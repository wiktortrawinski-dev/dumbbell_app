package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.Relationship;
import com.dumbbell.dumbbell.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RelationshipRepository relationshipRepository;

    @Test
    public void shouldFindUsersToFollowExcludingAlreadyFollowed() {
        User ja = User.builder()
                .username("ja_testowy")
                .emailAddress("ja@test.pl")
                .passwordHash("pass")
                .build();

        User kolega = User.builder()
                .username("kolega_testowy")
                .emailAddress("kolega@test.pl")
                .passwordHash("pass")
                .build();

        User obcy = User.builder()
                .username("obcy_testowy")
                .emailAddress("obcy@test.pl")
                .passwordHash("pass")
                .build();

        userRepository.save(ja);
        userRepository.save(kolega);
        userRepository.save(obcy);

        Relationship relacja = Relationship.builder()
                .follower(ja)
                .followed(kolega)
                .followedAt(LocalDateTime.now())
                .build();
        relationshipRepository.save(relacja);

        List<User> doZaobserwowania = userRepository.findUsersToFollow(ja.getUserId());

        assertThat(doZaobserwowania).doesNotContain(ja, kolega);
    }

    @Test
    public void shouldFindUserByUsername() {
        User user = User.builder()
                .username("unikalny_nick")
                .emailAddress("unikalny@test.pl")
                .passwordHash("123")
                .build();

        userRepository.save(user);

        Optional<User> found = userRepository.findByUsername("unikalny_nick");

        assertThat(found).isPresent();
        assertThat(found.get().getEmailAddress()).isEqualTo("unikalny@test.pl");
    }
}