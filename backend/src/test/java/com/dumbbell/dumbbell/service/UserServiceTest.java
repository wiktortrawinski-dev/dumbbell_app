package com.dumbbell.dumbbell.service;

import com.dumbbell.dumbbell.dto.UserProfile;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.RelationshipRepository;
import com.dumbbell.dumbbell.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock private UserRepository userRepository;
    @Mock private RelationshipRepository relationshipRepository;
    @Mock private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void getUserProfile() {
        User user = User.builder().username("tester").bio("Old bio").build();
        when(userRepository.findByUsername("tester")).thenReturn(Optional.of(user));
        when(relationshipRepository.countByFollowed(user)).thenReturn(10L);
        when(relationshipRepository.countByFollower(user)).thenReturn(5L);

        UserProfile profile = userService.getUserProfile("tester");
        assertEquals("tester", profile.getUsername());
        assertEquals(10L, profile.getFollowersCount());
        assertEquals(5L, profile.getFollowingCount());
    }

    @Test
    void updateUserBio() {
        User user = User.builder().username("tester").bio("Old bio").build();
        when(userRepository.findByUsername("tester")).thenReturn(Optional.of(user));
        userService.updateUserBio("tester", "New gains bio");

        assertEquals("New gains bio", user.getBio());
    }

    @Test
    void changeUserPassword() {
        User user = User.builder().username("tester").passwordHash("oldHash").build();
        when(userRepository.findByUsername("tester")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("oldPass", "oldHash")).thenReturn(true);
        when(passwordEncoder.encode("newPass")).thenReturn("newHash");

        userService.changeUserPassword("tester", "oldPass", "newPass");

        assertEquals("newHash", user.getPasswordHash());
        verify(passwordEncoder).encode("newPass");
    }

    @Test
    void updateUserPhoto() {
        // Arrange
        User user = User.builder().username("tester").profilePictureUrl("old_url").build();
        when(userRepository.findByUsername("tester")).thenReturn(Optional.of(user));

        userService.updateUserPhoto("tester", "new_url");

        assertEquals("new_url", user.getProfilePictureUrl());
    }

    @Test
    void getUserProfileById() {
        User targetUser = User.builder().userId(2L).username("target").build();
        User currentUser = User.builder().userId(1L).username("me").build();

        when(userRepository.findById(2L)).thenReturn(Optional.of(targetUser));
        when(userRepository.findByUsername("me")).thenReturn(Optional.of(currentUser));
        when(relationshipRepository.existsByFollowerAndFollowed(currentUser, targetUser)).thenReturn(true);

        UserProfile profile = userService.getUserProfileById(2L, "me");

        assertEquals("target", profile.getUsername());
        assertTrue(profile.isFollowed());
    }
}