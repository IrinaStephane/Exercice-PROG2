package exo;

import java.util.List;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Setter
@NoArgsConstructor
@Getter
@AllArgsConstructor
public class Student extends Person {
    private String group;
    private Tutor tutor;
    private List<Grade> grades;
}