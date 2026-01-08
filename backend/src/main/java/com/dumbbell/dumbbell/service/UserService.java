package com.dumbbell.dumbbell.service;


import com.dumbbell.dumbbell.dto.UserProfile;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.RelationshipRepository;
import com.dumbbell.dumbbell.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService{
    private final UserRepository userRepository;
    private final RelationshipRepository relationshipRepository;
    private final PasswordEncoder passwordEncoder;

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
                followingCount,
                user.getProfilePictureUrl(),
                false
        );

    }

    @Transactional
    public void updateUserBio(String username, String newBio){
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setBio(newBio);
    }


    @Transactional
    public void changeUserPassword(String username, String currentPassword, String newPassword) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Użytkownik nie znaleziony"));


        if (!passwordEncoder.matches(currentPassword, user.getPasswordHash())) {
            throw new RuntimeException("Obecne hasło jest nieprawidłowe");
        }


        user.setPasswordHash(passwordEncoder.encode(newPassword));
    }

    @Transactional
    public void updateUserPhoto(String username, String photoUrl) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Użytkownik nie znaleziony"));
        user.setProfilePictureUrl(photoUrl);

    }

    public UserProfile getUserProfileById(Long targetUserId, String currentUsername) {
        User targetUser = userRepository.findById(targetUserId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        User currentUser = userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new RuntimeException("Current user not found"));

        long followersCount = relationshipRepository.countByFollowed(targetUser);
        long followingCount = relationshipRepository.countByFollower(targetUser);

        boolean isFollowed = relationshipRepository.existsByFollowerAndFollowed(currentUser, targetUser);

        return new UserProfile(
                targetUser.getUsername(),
                targetUser.getEmailAddress(),
                targetUser.getBio(),
                followersCount,
                followingCount,
                targetUser.getProfilePictureUrl(),
                isFollowed
        );
    }
}