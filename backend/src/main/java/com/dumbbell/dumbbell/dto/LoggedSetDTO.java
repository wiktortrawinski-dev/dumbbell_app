package com.dumbbell.dumbbell.dto;
import java.math.BigDecimal;
import lombok.Data;
import lombok.*;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoggedSetDTO {
    private int reps;
    private BigDecimal weight;
}
