package com.dumbbell.dumbbell.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.dumbbell.dumbbell.repository.WorkoutRepository;
import com.dumbbell.dumbbell.repository.UserRepository;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.entity.User;

@Component
public class WorkoutLoader implements CommandLineRunner {

    private final WorkoutRepository workoutRepository;
    private final UserRepository userRepository;

    public WorkoutLoader(WorkoutRepository workoutRepository, UserRepository userRepository) {
        this.workoutRepository = workoutRepository;
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() != 0) {
            User user1 = userRepository.findById(1L).orElseThrow();
            User user2 = userRepository.findById(2L).orElseThrow();

            workoutRepository.save(new Workout(null, user1, null, "Trening siłowy", "Klatka + Biceps, 60 minut"));
            workoutRepository.save(new Workout(null, user2, null, "Cardio", "Bieganie na bieżni, 30 minut"));
            workoutRepository.save(new Workout(null, user1, null, "Trening nóg", "Przysiady, wykroki, martwy ciąg, 50 minut"));
        }
    }
}