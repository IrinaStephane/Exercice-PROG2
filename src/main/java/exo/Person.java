package exo;

import java.time.LocalDate;

import lombok.*;

@Setter
@NoArgsConstructor
@Getter
@AllArgsConstructor
public class Person {
    private int id;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String email;
    private String phoneNumber;
}