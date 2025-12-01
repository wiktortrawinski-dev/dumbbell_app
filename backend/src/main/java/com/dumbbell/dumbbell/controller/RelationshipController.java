package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.entity.Relationship;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.UserRepository;
import com.dumbbell.dumbbell.service.RelationshipService;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@Controller
@RequestMapping("/api/relationships")
public class RelationshipController {

    private final RelationshipService relationshipService;
    private final UserRepository userRepository;

    public RelationshipController(RelationshipService relationshipService, UserRepository userRepository) {
        this.relationshipService = relationshipService;
        this.userRepository = userRepository;
    }

    @GetMapping("/find")
    public String find(Model model) {
        List<User> allUsers = userRepository.findAll();
        model.addAttribute("users", allUsers);

        return "find-friends";
    }

    @PostMapping("/follow/{userId}")
    public ResponseEntity<?> followUser(@PathVariable Long userId) {
        // loading logged userId by currently hardcoded
        Long currentUserId = 1L;

        relationshipService.followUser(currentUserId, userId);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/unfollow/{userId}")
    public ResponseEntity<?> unfollowUser(@PathVariable Long userId) {
        Long currentUserId = 1L;

        relationshipService.unfollowUser(currentUserId, userId);

        return ResponseEntity.ok().build();
    }

    // people that user follows
    @GetMapping("/following")
    public String myFollowingPage(Model model) {
        Long currentUserId = 1L;

        User currentUser = userRepository.findById(currentUserId).orElseThrow();
        List<Relationship> myRelationships = relationshipService.getRelationshipsByFollower(currentUser);

        List<User> myFriends = myRelationships.stream()
                .map(Relationship::getFollowed)
                .toList();

        Set<Long> followingIds = myRelationships.stream()
                .map(rel -> rel.getFollowed().getUserId())
                .collect(Collectors.toSet());

        model.addAttribute("users", myFriends);
        model.addAttribute("followingIds", followingIds);
        model.addAttribute("currentUserId", currentUserId);

        return "find-friends";
    }
}
