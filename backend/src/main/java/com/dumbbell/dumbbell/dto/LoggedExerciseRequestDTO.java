package com.dumbbell.dumbbell.dto;

import lombok.Builder;
import lombok.Data;
import java.util.List;
import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoggedExerciseRequestDTO {
    private String exerciseName;
    private String bodyPart;
//    private int exerciseOrder;
    private List<LoggedSetDTO> sets;
}