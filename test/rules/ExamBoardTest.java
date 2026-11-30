package rules;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import model.AttemptType;
import model.Department;
import model.Enrolment;
import model.Grade;
import model.Module;
import model.ModuleResult;
import model.Programme;
import model.ProgressionDecision;
import model.ProgressionStatus;
import model.ResearchProgramme;
import model.Student;
import model.TaughtPostgradProgramme;
import model.UndergradProgramme;

/**
 * Tests for {@link ExamBoard}: each student is evaluated by their own
 * programme's rule, and students from other departments or with no
 * results are skipped.
 *
 * @author Lama
 */
class ExamBoardTest {

    private static final String YEAR = "2026/27";

    private Department cs;
    private ExamBoard board;

    @BeforeEach
    void setUp() {
        cs = new Department("CS", "Computer Science");
        board = new ExamBoard(cs, YEAR, 2);
    }

    /** Creates an enrolment with one 6-credit result per module code and grade pair. */
    private Enrolment enrol(String studentId, Programme p, int yearOfStudy,
                            String[] codes, Grade[] grades) {
        Student s = new Student(studentId, "Student " + studentId, studentId + "@ul.ie");
        Enrolment e = new Enrolment(s, p, YEAR, yearOfStudy);
        for (int i = 0; i < codes.length; i++) {
            Module m = new Module(codes[i], "Module " + codes[i], 6, 1, "Dr Test");
            e.addResult(new ModuleResult(m, grades[i], 1, AttemptType.NORMAL, YEAR));
        }
        return e;
    }

    /** Finds the decision for a student, or fails the test if there is none. */
    private ProgressionDecision decisionFor(List<ProgressionDecision> decisions, String id) {
        return decisions.stream()
                .filter(d -> d.getEnrolment().getStudent().getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new AssertionError("No decision for " + id));
    }

    @Test
    @DisplayName("Each programme type is evaluated by its own rule")
    void eachProgrammeUsesItsOwnRule() {
        Programme ug = new UndergradProgramme("LM121", "Computer Science", 4, cs);
        Programme pgt = new TaughtPostgradProgramme("MSC01", "MSc Software", 1, cs, "CS6999");
        Programme res = new ResearchProgramme("PHD01", "PhD Computing", 4, cs);

        Enrolment ugStudent = enrol("U1", ug, 1,
                new String[] {"CS4013", "CS4023"}, new Grade[] {Grade.B2, Grade.F});
        Enrolment pgtStudent = enrol("P1", pgt, 1,
                new String[] {"CS6001", "CS6999"}, new Grade[] {Grade.B1, Grade.B2});
        Enrolment resStudent = enrol("R1", res, 1,
                new String[] {"CS7REV"}, new Grade[] {Grade.P});

        List<ProgressionDecision> decisions =
                board.run(List.of(ugStudent, pgtStudent, resStudent));

        assertEquals(3, decisions.size());
        assertEquals(ProgressionStatus.ANNUAL_REPEATS, decisionFor(decisions, "U1").getStatus());
        assertEquals(ProgressionStatus.ELIGIBLE_FOR_AWARD, decisionFor(decisions, "P1").getStatus());
        assertEquals(ProgressionStatus.PROGRESS, decisionFor(decisions, "R1").getStatus());
        assertEquals(0.0, decisionFor(decisions, "R1").getQCA(), 0.0001);
    }

    @Test
    @DisplayName("Students from other departments are skipped")
    void otherDepartmentSkipped() {
        Department maths = new Department("MA", "Mathematics");
        Programme csProg = new UndergradProgramme("LM121", "Computer Science", 4, cs);
        Programme maProg = new UndergradProgramme("LM060", "Mathematics", 4, maths);

        Enrolment csStudent = enrol("C1", csProg, 1,
                new String[] {"CS4013"}, new Grade[] {Grade.A1});
        Enrolment maStudent = enrol("M1", maProg, 1,
                new String[] {"MA4413"}, new Grade[] {Grade.A1});

        List<ProgressionDecision> decisions = board.run(List.of(csStudent, maStudent));

        assertEquals(1, decisions.size());
        assertEquals("C1", decisions.get(0).getEnrolment().getStudent().getId());
    }

    @Test
    @DisplayName("Students with no results are skipped")
    void noResultsSkipped() {
        Programme ug = new UndergradProgramme("LM121", "Computer Science", 4, cs);
        Enrolment withResults = enrol("W1", ug, 1,
                new String[] {"CS4013"}, new Grade[] {Grade.B2});
        Enrolment noResults = enrol("N1", ug, 1, new String[] {}, new Grade[] {});

        List<ProgressionDecision> decisions = board.run(List.of(withResults, noResults));

        assertEquals(1, decisions.size());
        assertEquals("W1", decisions.get(0).getEnrolment().getStudent().getId());
    }

    @Test
    @DisplayName("No enrolments -> empty list")
    void emptyInput() {
        assertTrue(board.run(List.of()).isEmpty());
    }
}
