package com.dumbbell.dumbbell.config;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.data.domain.PageRequest;
import com.dumbbell.dumbbell.repository.WorkoutRepository;
import com.dumbbell.dumbbell.repository.UserRepository;
import com.dumbbell.dumbbell.entity.Workout;
import com.dumbbell.dumbbell.entity.User;
import com.dumbbell.dumbbell.service.WorkoutService3;

@Component
public class WorkoutLoader implements CommandLineRunner {

    private final WorkoutRepository workoutRepository;
    private final UserRepository userRepository;
    private final WorkoutService3 workoutService3;

    public WorkoutLoader(WorkoutRepository workoutRepository, UserRepository userRepository, WorkoutService3 workoutService3) {
        this.workoutRepository = workoutRepository;
        this.userRepository = userRepository;
        this.workoutService3 = workoutService3;
    }

    @Override
    public void run(String... args) throws Exception {

//        workoutRepository.deleteAll();
        System.out.println("Wyczyszczono istniejące treningi z bazy danych.");


        if (userRepository.count() >= 2) {


            List<User> users = userRepository.findAll(PageRequest.of(0, 2)).getContent();

            User user1 = users.get(0);
            User user2 = users.get(1);


            if (user1 != null && user2 != null) {

                LocalDateTime dataTreningu = LocalDateTime.parse("2026-01-01T15:30");
                LocalDateTime teraz = LocalDateTime.now();

//                if(workoutRepository.count() == 0) {
//                    workoutRepository.save(new Workout(null, user1, teraz, 0, "Trening siłowy", "Klatka + Biceps, 60 minut"));
//                    workoutRepository.save(new Workout(null, user2, teraz, 0, "Cardio", "Bieganie na bieżni, 30 minut"));
//                    workoutRepository.save(new Workout(null, user1, dataTreningu, 3, "Trening nóg", "Przysiady, wykroki, martwy ciąg, 50 minut"));
//                }
                System.out.println("Załadowano 3 treningi startowe.");

            }
        } else {
            System.out.println("Brak wystarczającej liczby użytkowników (wymagane co najmniej 2). Treningi nie zostały załadowane.");
        }
    }
}