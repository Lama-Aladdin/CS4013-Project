package rules;

import java.util.ArrayList;
import java.util.List;

import model.Department;
import model.Enrolment;
import model.ModuleResult;
import model.ProgressionDecision;

/**
 * Reviews the progression of students in one department
 * for one academic year and semester.
 *
 * <p>The board evaluates only students belonging to its own
 * department. Students with no recorded results are skipped.
 * Each student's programme supplies its own progression rule,
 * allowing progression decisions to be made using polymorphism.
 *
 * @author Lama
 */
public class ExamBoard {

    private final Department department;
    private final String academicYear;
    private final int semester;

    /**
     * Creates a new exam board.
     *
     * @param department the department being reviewed
     * @param academicYear the academic year
     * @param semester the semester number
     */
    public ExamBoard(Department department,
                     String academicYear,
                     int semester) {

        this.department = department;
        this.academicYear = academicYear;
        this.semester = semester;
    }

    /**
     * Evaluates the progression of each eligible enrolment.
     *
     * <p>Students from other departments and students with
     * no recorded results are skipped.
     *
     * @param enrolments the enrolments to review
     * @return a list of progression decisions
     */
    public List<ProgressionDecision> run(
            List<Enrolment> enrolments) {

        List<ProgressionDecision> decisions =
                new ArrayList<>();

        for (Enrolment e : enrolments) {

            if (!inThisDepartment(e)) {
                continue;
            }

            List<ModuleResult> results = e.getResults();

            if (results == null || results.isEmpty()) {
                continue;
            }

            ProgressionRule rule =
                    e.getProgramme().getProgressionRule();

            ProgressionDecision decision =
                    rule.evaluate(e);

            decisions.add(decision);
        }

        return decisions;
    }

    /**
     * Determines whether an enrolment belongs to this
     * board's department.
     *
     * @param e the enrolment to check
     * @return true if the department codes match,
     *         otherwise false
     */
    private boolean inThisDepartment(Enrolment e) {

        return e.getProgramme()
                .getDepartment()
                .getCode()
                .equals(department.getCode());
    }

    /**
     * Returns the department reviewed by this board.
     *
     * @return the department
     */
    public Department getDepartment() {
        return department;
    }

    /**
     * Returns the academic year.
     *
     * @return the academic year
     */
    public String getAcademicYear() {
        return academicYear;
    }

    /**
     * Returns the semester number.
     *
     * @return the semester number
     */
    public int getSemester() {
        return semester;
    }
}