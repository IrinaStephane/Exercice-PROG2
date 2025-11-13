package exo;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GradingSystemTest {

    private Tutor tuteur;
    private Teacher enseignant;
    private Student etudiant;
    private Course cours;
    private Exam examen1;
    private Exam examen2;
    private Grade note1;
    private Grade note2;

    @BeforeEach
    void setUp() {
        tuteur = new Tutor();
        tuteur.setId(10);
        tuteur.setFirstName("Ana");
        tuteur.setLastName("Rabe");
        tuteur.setEmail("ana@example.com");
        tuteur.setDateOfBirth(LocalDate.of(1985, 5, 5));
        tuteur.setPhoneNumber("034-123-4567");
        tuteur.setLinkWithStudentDesc("Parent");

        enseignant = new Teacher();
        enseignant.setId(20);
        enseignant.setFirstName("Bako");
        enseignant.setLastName("Rakoto");
        enseignant.setEmail("bako@example.com");
        enseignant.setDateOfBirth(LocalDate.of(1978, 2, 2));
        enseignant.setPhoneNumber("034-234-5678");
        enseignant.setSpeciality(Speciality.FULL_STACK);

        cours = new Course();
        cours.setId(100);
        cours.setLabel(Label.WEB1);
        cours.setCredit(3.0);
        cours.setTeacher(enseignant);

        examen1 = new Exam();
        examen1.setId(1000);
        examen1.setTitle("Mini Quiz");
        examen1.setCourse(cours);
        examen1.setDate(Instant.parse("2025-10-01T00:00:00Z"));
        examen1.setCoefficient(2.0);

        examen2 = new Exam();
        examen2.setId(1001);
        examen2.setTitle("Devoir 1");
        examen2.setCourse(cours);
        examen2.setDate(Instant.parse("2025-10-02T00:00:00Z"));
        examen2.setCoefficient(1.0);

        etudiant = new Student();
        etudiant.setId(30);
        etudiant.setFirstName("Hery");
        etudiant.setLastName("Raja");
        etudiant.setEmail("hery@example.com");
        etudiant.setDateOfBirth(LocalDate.of(2006, 3, 3));
        etudiant.setPhoneNumber("034-345-6789");
        etudiant.setGroup("G1");
        etudiant.setTutor(tuteur);

        GradeHistory ghEx1_1 = new GradeHistory(12.5, Instant.parse("2025-10-01T00:00:00Z"), "note initiale");
        GradeHistory ghEx1_2 = new GradeHistory(14.0, Instant.parse("2025-10-02T00:00:00Z"), "correction");

        GradeHistory ghEx2_1 = new GradeHistory(10.0, Instant.parse("2025-10-02T00:00:00Z"), "note unique");

        List<GradeHistory> listeHistEx1 = new ArrayList<>();
        listeHistEx1.add(ghEx1_1);
        listeHistEx1.add(ghEx1_2);

        List<GradeHistory> listeHistEx2 = new ArrayList<>();
        listeHistEx2.add(ghEx2_1);

        note1 = new Grade();
        note1.setInitialValue(0.0);
        note1.setExam(examen1);
        note1.setStudent(etudiant);
        note1.setGradeHistoryList(listeHistEx1);

        note2 = new Grade();
        note2.setInitialValue(0.0);
        note2.setExam(examen2);
        note2.setStudent(etudiant);
        note2.setGradeHistoryList(listeHistEx2);

        List<Grade> toutesLesNotes = new ArrayList<>();
        toutesLesNotes.add(note1);
        toutesLesNotes.add(note2);
        etudiant.setGrades(toutesLesNotes);
    }

    @Test
    void test_getGradeByInstant_returns_correct_values() throws Exception {
        assertEquals(12.5, note1.getGradeByInstant(Instant.parse("2025-10-01T00:00:00Z")));
        assertEquals(14.0, note1.getGradeByInstant(Instant.parse("2025-10-02T00:00:00Z")));
        assertEquals(10.0, note2.getGradeByInstant(Instant.parse("2025-10-02T00:00:00Z")));
    }

    @Test
    void test_teacher_getExamGrade_returns_expected_value() throws Exception {
        double noteTrouvee = enseignant.getExamGrade(examen1, etudiant, Instant.parse("2025-10-02T00:00:00Z"));
        assertEquals(14.0, noteTrouvee);
    }

    @Test
    void test_teacher_getCourseGrade_computes_weighted_average() throws Exception {
        double attendu = (14.0 * 2.0 + 10.0) / 3.0;
        double obtenu = enseignant.getCourseGrade(cours, etudiant, Instant.parse("2025-10-02T00:00:00Z"));
        assertEquals(attendu, obtenu);
    }
}
