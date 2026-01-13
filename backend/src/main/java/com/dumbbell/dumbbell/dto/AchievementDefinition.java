package com.dumbbell.dumbbell.dto;

public enum AchievementDefinition {

    // --- KATEGORIA: LICZBA TRENINGÓW ---
    FIRST_STEPS("First Steps", "Complete 1 workout", "workout-1.svg", 1, AchievementType.WORKOUT_COUNT),
    HIGH_FIVE("Hight Five", "Complete 5 workouts", "workout-5.svg", 5, AchievementType.WORKOUT_COUNT),
    FLOW("Flow", "Complete 10 workouts", "workout-10.svg", 10, AchievementType.WORKOUT_COUNT),
    GYM_KING("Gym King", "Complete 50 workouts", "workout-50.svg", 50, AchievementType.WORKOUT_COUNT),
    LEGEND("Legend", "Complete 100 workouts", "workout-100.svg", 100, AchievementType.WORKOUT_COUNT),

    // --- KATEGORIA: ZNAJOMI (SOCIAL) ---
    FIRST_FRIEND("First Friend", "Add first friend", "friend-1.svg", 1, AchievementType.FRIEND_COUNT),
    FRIENDLY("Friendly", "Add 3 friends", "friend-3.svg", 3, AchievementType.FRIEND_COUNT),
    SOCIAL_LEADER("Social Leader", "Add 10 friends", "friend-10.svg", 10, AchievementType.FRIEND_COUNT),

    // --- KATEGORIA: INNE (WAGA, PASSA, SZABLONY) ---
    BEAST("Beast", "Lift 100 000kg in total", "trophy.svg", 1000000, AchievementType.TOTAL_WEIGHT),
    ARCHITECT("Architect", "Create your first template", "layout.svg", 1, AchievementType.TEMPLATE_CREATED),
    EARLY_BIRD("Early Bird", "Start workout before 8:00 am", "sun.svg", 8, AchievementType.WORKOUT_BEFORE_HOUR),
    NIGHT_OWL("Night Owl", "Start workout after 10:00 pm", "moon.svg", 22, AchievementType.WORKOUT_AFTER_HOUR);


    // --- POLA ENUMA ---
    private final String name;
    private final String description;
    private final String icon;
    private final long targetValue;
    private final AchievementType type;

    // --- KONSTRUKTOR ---
    AchievementDefinition(String name, String description, String icon, int targetValue, AchievementType type) {
        this.name = name;
        this.description = description;
        this.icon = icon;
        this.targetValue = targetValue;
        this.type = type;
    }

    // --- GETTERY ---
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getIcon() {
        return icon;
    }

    public long getTargetValue() {
        return targetValue;
    }

    public AchievementType getType() {
        return type;
    }

    // --- POMOCNICZY ENUM TYPÓW (Wewnętrzny lub przenieś do osobnego pliku) ---
    public enum AchievementType {
        WORKOUT_COUNT,   // Sprawdzamy: ile user ma treningów?
        FRIEND_COUNT,    // Sprawdzamy: ilu user ma znajomych?
        TOTAL_WEIGHT,    // Sprawdzamy: suma kg z wszystkich serii
        TEMPLATE_CREATED, // Sprawdzamy: czy ma jakieś szablony?
        WORKOUT_BEFORE_HOUR,
        WORKOUT_AFTER_HOUR
    }
}