package exo;

import lombok.*;

@Setter
@NoArgsConstructor
@Getter
@AllArgsConstructor
public class Course {
    private int id;
    private Label label;
    private double credit;
    private Teacher teacher;
}