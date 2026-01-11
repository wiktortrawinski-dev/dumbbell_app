package com.dumbbell.dumbbell.dto;

public record LoginRequest(String username, String password) {
    public String getUsername() {
        return username;
    }
}