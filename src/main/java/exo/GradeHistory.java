package exo;

import java.time.Instant;

import lombok.*;

@Setter
@NoArgsConstructor
@Getter
@AllArgsConstructor
public class GradeHistory {
    private double grade;
    private Instant dateOfModification;
    private String changeReason;
}