package com.dumbbell.dumbbell.config;

import com.dumbbell.dumbbell.entity.Relationship;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.RelationshipRepository;
import com.dumbbell.dumbbell.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RelationshipRepository relationshipRepository;

    public DataLoader(UserRepository userRepository, RelationshipRepository relationshipRepository) {
        this.userRepository = userRepository;
        this.relationshipRepository = relationshipRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {

            User janek = User.builder()
                    .username("janek_dzik")
                    .emailAddress("janek@gym.pl")
                    .passwordHash("haslo123")
                    .build();

            User marek = User.builder()
                    .username("marek_wk")
                    .emailAddress("marek@gym.pl")
                    .passwordHash("haslo123")
                    .build();

            User kasia = User.builder()
                    .username("kasia_fit")
                    .emailAddress("kasia@gym.pl")
                    .passwordHash("haslo123")
                    .build();

            User robert = User.builder()
                    .username("robert_burneika")
                    .emailAddress("hardkorowy@koksu.pl")
                    .passwordHash("stejki")
                    .build();

            List<User> savedUsers = userRepository.saveAll(List.of(janek, marek, kasia, robert));

            janek = savedUsers.get(0);
            marek = savedUsers.get(1);
            kasia = savedUsers.get(2);
            robert = savedUsers.get(3);

            Relationship r1 = Relationship.builder()
                    .follower(janek)
                    .followed(marek)
                    .build();

            Relationship r2 = Relationship.builder()
                    .follower(marek)
                    .followed(janek)
                    .build();


            Relationship r3 = Relationship.builder()
                    .follower(janek)
                    .followed(robert)
                    .build();

            Relationship r4 = Relationship.builder()
                    .follower(kasia)
                    .followed(marek)
                    .build();

            relationshipRepository.saveAll(List.of(r1, r2, r3, r4));
        }
    }
}