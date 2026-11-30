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
import model.ProgressionDecision;
import model.ProgressionStatus;
import model.Student;
import model.UndergradProgramme;

/**
 * Tests for {@link UndergradProgressionRule}: one test student
 * for each possible progression outcome.
 *
 * <p>Every test module is worth 6 credits, so the QCA is the
 * simple average of the grades' QPVs.
 *
 * @author Lama
 */
class UndergradProgressionRuleTest {

    private static final String YEAR = "2026/27";

    private UndergradProgressionRule rule;
    private UndergradProgramme programme;

    @BeforeEach
    void setUp() {
        rule = new UndergradProgressionRule();
        Department cs = new Department("CS", "Computer Science");
        programme = new UndergradProgramme("LM121", "Computer Science", 4, cs);
    }

    /**
     * Creates an enrolment in the given year of study with one
     * 6-credit module per grade (CS0, CS1, CS2, ...).
     */
    private Enrolment enrolmentWith(int yearOfStudy, Grade... grades) {
        Student s = new Student("24000001", "Test Student", "test@ul.ie");
        Enrolment e = new Enrolment(s, programme, YEAR, yearOfStudy);
        for (int i = 0; i < grades.length; i++) {
            Module m = new Module("CS" + i, "Module " + i, 6, 1, "Dr Test");
            e.addResult(new ModuleResult(m, grades[i], 1, AttemptType.NORMAL, YEAR));
        }
        return e;
    }

    /** Returns the module codes in a decision's repeat list. */
    private List<String> codesToRepeat(ProgressionDecision d) {
        return d.getModulesToRepeat().stream().map(Module::getCode).toList();
    }

    @Test
    @DisplayName("All modules passed -> PROGRESS")
    void allPassed() {
        Enrolment e = enrolmentWith(1, Grade.B2, Grade.B2, Grade.B1, Grade.A2);

        ProgressionDecision d = rule.evaluate(e);

        assertEquals(ProgressionStatus.PROGRESS, d.getStatus());
        assertTrue(d.getModulesToRepeat().isEmpty());
    }

    @Test
    @DisplayName("One D1 with QCA >= 2.00 -> PROGRESS (compensated)")
    void d1Compensated() {
        // QCA = (3.00 + 3.00 + 3.00 + 1.60) / 4 = 2.65
        Enrolment e = enrolmentWith(1, Grade.B2, Grade.B2, Grade.B2, Grade.D1);

        ProgressionDecision d = rule.evaluate(e);

        assertEquals(ProgressionStatus.PROGRESS, d.getStatus());
        assertTrue(d.getModulesToRepeat().isEmpty());
        assertEquals("Compensating fail(s) accepted", d.getNotes());
    }

    @Test
    @DisplayName("Final year, all passed -> ELIGIBLE_FOR_AWARD")
    void finalYearPassed() {
        Enrolment e = enrolmentWith(4, Grade.B2, Grade.B2, Grade.B2);

        ProgressionDecision d = rule.evaluate(e);

        assertEquals(ProgressionStatus.ELIGIBLE_FOR_AWARD, d.getStatus());
    }

    @Test
    @DisplayName("2 F grades, residual QCA >= 2.00 -> ANNUAL_REPEATS for those 2")
    void twoFails() {
        // Modules CS4 and CS5 are the fails
        Enrolment e = enrolmentWith(1, Grade.B2, Grade.B2, Grade.B2, Grade.B2,
                Grade.F, Grade.F);

        ProgressionDecision d = rule.evaluate(e);

        assertEquals(ProgressionStatus.ANNUAL_REPEATS, d.getStatus());
        assertEquals(List.of("CS4", "CS5"), codesToRepeat(d));
    }

    @Test
    @DisplayName("D1 with QCA below 2.00 -> D1 is added to the repeat list")
    void d1NotCompensated() {
        // QCA = (2.00 + 2.00 + 1.60 + 0.00) / 4 = 1.40, residual = 2.00
        Enrolment e = enrolmentWith(1, Grade.C3, Grade.C3, Grade.D1, Grade.F);

        ProgressionDecision d = rule.evaluate(e);

        assertEquals(ProgressionStatus.ANNUAL_REPEATS, d.getStatus());
        List<String> codes = codesToRepeat(d);
        assertEquals(2, codes.size());
        assertTrue(codes.contains("CS2"), "the D1 module should be repeated");
        assertTrue(codes.contains("CS3"), "the F module should be repeated");
    }

    @Test
    @DisplayName("More than 4 modules to repeat -> REPEAT_YEAR")
    void tooManyFails() {
        Enrolment e = enrolmentWith(1, Grade.A1, Grade.A1, Grade.A1,
                Grade.F, Grade.F, Grade.F, Grade.F, Grade.F);

        ProgressionDecision d = rule.evaluate(e);

        assertEquals(ProgressionStatus.REPEAT_YEAR, d.getStatus());
        assertTrue(d.getModulesToRepeat().isEmpty());
        assertEquals("More than 4 modules to repeat", d.getNotes());
    }

    @Test
    @DisplayName("Residual QCA below 2.00 -> REPEAT_YEAR")
    void residualTooLow() {
        // No module passed, so the residual QCA is 0.00
        Enrolment e = enrolmentWith(1, Grade.F, Grade.F, Grade.NG);

        ProgressionDecision d = rule.evaluate(e);

        assertEquals(ProgressionStatus.REPEAT_YEAR, d.getStatus());
        assertEquals("Residual QCA below 2.00", d.getNotes());
    }

    @Test
    @DisplayName("No results -> IllegalArgumentException")
    void noResults() {
        Enrolment e = enrolmentWith(1);

        assertThrows(IllegalArgumentException.class, () -> rule.evaluate(e));
    }
}
