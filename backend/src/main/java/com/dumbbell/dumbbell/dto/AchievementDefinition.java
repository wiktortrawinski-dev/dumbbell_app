package com.dumbbell.dumbbell.dto;

public enum AchievementDefinition {

    // --- KATEGORIA: LICZBA TRENINGÓW ---
    FIRST_STEPS("Pierwsze kroki", "Wykonaj 1 trening", "workout-1.svg", 1, AchievementType.WORKOUT_COUNT),
    HIGH_FIVE("Przybij Piątkę", "Ukończ 5 treningów", "workout-5.svg", 5, AchievementType.WORKOUT_COUNT),
    STRENGTH_10("Siłacz", "Ukończ 10 treningów", "workout-10.svg", 10, AchievementType.WORKOUT_COUNT),
    GYM_KING("Król Siłowni", "Ukończ 50 treningów", "workout-50.svg", 50, AchievementType.WORKOUT_COUNT),
    LEGEND("Legenda", "Ukończ 100 treningów", "workout-100.svg", 100, AchievementType.WORKOUT_COUNT),

    // --- KATEGORIA: ZNAJOMI (SOCIAL) ---
    FIRST_CONTACT("Pierwszy kontakt", "Dodaj 1 znajomego", "friend-1.svg", 1, AchievementType.FRIEND_COUNT),
    FRIENDLY("Towarzyski", "Dodaj 3 znajomych", "friend-3.svg", 3, AchievementType.FRIEND_COUNT),
    SOCIAL_LEADER("Lider Grupy", "Zdobądź 10 znajomych", "friend-10.svg", 10, AchievementType.FRIEND_COUNT),

    // --- KATEGORIA: INNE (WAGA, PASSA, SZABLONY) ---
    BEAST("Bestia", "Podnieś łącznie 1000kg", "trophy.svg", 1000, AchievementType.TOTAL_WEIGHT),
    ARCHITECT("Architekt", "Stwórz własny szablon", "layout.svg", 1, AchievementType.TEMPLATE_CREATED),
    EARLY_BIRD("Skowronek", "Zrób trening przed 8:00", "sun.svg", 8, AchievementType.WORKOUT_BEFORE_HOUR),
    NIGHT_OWL("Nocny marek", "Zrób trening po 22:00", "moon.svg", 22, AchievementType.WORKOUT_AFTER_HOUR);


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