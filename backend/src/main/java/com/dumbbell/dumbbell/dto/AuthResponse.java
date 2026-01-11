package com.dumbbell.dumbbell.dto;

import com.dumbbell.dumbbell.entity.User;

public record AuthResponse(String message, String token, User user) {}