package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.entity.Relationship;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.repository.UserRepository;
import com.dumbbell.dumbbell.service.RelationshipService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/relationships")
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
    public String followUser(@PathVariable Long userId) {
        // loading logged userId by currently hardcoded
        Long currentUserId = 1L;

        relationshipService.followUser(currentUserId, userId);

        return "redirect:/users/profile/" + userId;
    }

    @PostMapping("/unfollow/{userId}")
    public String unfollowUser(@PathVariable Long userId) {
        Long currentUserId = 1L;

        relationshipService.unfollowUser(currentUserId, userId);

        return "redirect:/relationships/find/";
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
