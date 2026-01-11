package com.dumbbell.dumbbell.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AchievementDTO {

    // --- POLA ---
    private String id;          // Unikalny identyfikator, np. "STRENGTH_10"
    private String name;        // Nazwa wyświetlana, np. "Siłacz"
    private String description; // Opis, np. "Ukończ 10 treningów"
    private String icon;        // Nazwa pliku ikony, np. "workout-10.svg"
    @JsonProperty("isUnlocked")
    private boolean isUnlocked; // Status: czy zdobyte (true/false)

    // --- KONSTRUKTORY ---

    // 1. Konstruktor bezargumentowy (Wymagany przez biblioteki JSON, np. Jackson)
    public AchievementDTO() {
    }

    // 2. Konstruktor pełny (Dla Twojej wygody w serwisie)
    public AchievementDTO(String id, String name, String description, String icon, boolean isUnlocked) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.icon = icon;
        this.isUnlocked = isUnlocked;
    }

    // --- GETTERY I SETTERY ---

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    // W Javie getter dla typu boolean zaczyna się zazwyczaj od "is", a nie "get"
    public boolean isUnlocked() {
        return isUnlocked;
    }

    public void setUnlocked(boolean unlocked) {
        isUnlocked = unlocked;
    }
}