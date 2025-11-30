package com.dumbbell.dumbbell.repository;

import com.dumbbell.dumbbell.entity.Relationship;
import com.dumbbell.dumbbell.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class RelationshipRepositoryTest {

    @Autowired
    private RelationshipRepository relationshipRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    public void shouldSaveAndFindRelationship() {

        User janek = User.builder()
                .username("janek_koks")
                .emailAddress("janek@wp.pl")
                .passwordHash("123456")
                .build();

        User marek = User.builder()
                .username("marek_silacz")
                .emailAddress("marek@wp.pl")
                .passwordHash("abcdef")
                .build();

        userRepository.save(janek);
        userRepository.save(marek);

        Relationship follow = Relationship.builder()
                .follower(janek)
                .followed(marek)
                .followedAt(LocalDateTime.now())
                .build();

        relationshipRepository.save(follow);

        List<Relationship> janekFollows = relationshipRepository.findByFollower(janek);
        List<Relationship> marekFollowers = relationshipRepository.findByFollowed(marek);

        assertThat(janekFollows).hasSize(1);
        assertThat(janekFollows.get(0).getFollowed().getUsername()).isEqualTo("marek_silacz");

        assertThat(marekFollowers).hasSize(1);
        assertThat(marekFollowers.get(0).getFollower().getUsername()).isEqualTo("janek_koks");
    }
}