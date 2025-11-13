package exo;

import java.time.Instant;
import lombok.*;

@Setter
@NoArgsConstructor
@Getter
@AllArgsConstructor
public class Exam {
    private int id;
    private String title;
    private Course course;
    private Instant date;
    private double coefficient;
}