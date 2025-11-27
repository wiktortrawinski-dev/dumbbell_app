package com.dumbbell.dumbbell.controller;

import com.dumbbell.dumbbell.service.RelationshipService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/relationships")
public class RelationshipController {

    private final RelationshipService relationshipService;

    public RelationshipController(RelationshipService relationshipService) {
        this.relationshipService = relationshipService;
    }

    @PostMapping("/follow/{userId}")
    public String followUser(@PathVariable Long userId) {
        // loading logged userId by currently hardcoded
        Long currentUserId = 1L;

        relationshipService.followUser(currentUserId, userId);

        return "redirect:/users/profile/" + userId;
    }
}
