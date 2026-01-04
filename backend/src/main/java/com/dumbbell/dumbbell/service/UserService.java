package com.dumbbell.dumbbell.service;


import com.dumbbell.dumbbell.dto.UserProfile;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.RelationshipRepository;
import com.dumbbell.dumbbell.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService{
    private final UserRepository userRepository;
    private final RelationshipRepository relationshipRepository;

    public UserProfile getUserProfile(String username){
        User user = userRepository.findByUsername(username)
                .orElseThrow(()-> new RuntimeException("User not found"));

        long followersCount = relationshipRepository.countByFollowed(user);
        long followingCount = relationshipRepository.countByFollower(user);

        return new UserProfile(
                user.getUsername(),
                user.getEmailAddress(),
                user.getBio(),
                followersCount,
                followingCount
        );

    }

    @Transactional
    public void updateUserBio(String username, String newBio){
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setBio(newBio);
    }
}