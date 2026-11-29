package rules;

import java.util.ArrayList;
import java.util.List;

import model.Enrolment;
import model.Module;
import model.ModuleResult;
import model.ProgressionDecision;
import model.ProgressionStatus;
import model.QCACalculator;

/**
 * Progression rules for undergraduate programmes
 * (UL Handbook of Academic Regulations 2026/27, AR 1.5.3 and SP 3.3.6).
 *
 * <p>A student progresses if:
 * <ul>
 *   <li>their cumulative QCA is at least 2.00, and</li>
 *   <li>they have no deficient grades (F, NG, I, I2, M, N).</li>
 * </ul>
 * A D1 grade is compensated when these conditions are met.
 *
 * <p>Students who do not meet the standard are given annual repeats
 * for up to 4 modules (deficient and D1 grades), provided their
 * residual QCA is at least 2.00. Otherwise, they must repeat the year.
 *
 * @author Lama
 */
public class UndergradProgressionRule implements ProgressionRule {

    private static final double MIN_QCA = 2.00;
    private static final int MAX_ANNUAL_REPEATS = 4;

    /**
     * Evaluates an undergraduate enrolment and determines
     * the student's progression outcome.
     *
     * @param e the enrolment to evaluate
     * @return a progression decision containing the student's
     *         progression status, QCA, repeat modules and notes
     * @throws IllegalArgumentException if the enrolment has no results
     */
    @Override
    public ProgressionDecision evaluate(Enrolment e) {

        List<ModuleResult> results = e.getBestResults();
        if (results == null || results.isEmpty()) {
            throw new IllegalArgumentException("No results recorded for this enrolment");
        }

        double qca = QCACalculator.cumulativeQCA(e);
        double residualQca = QCACalculator.residualQCA(e);
        List<Module> deficient = findDeficientModules(results);

        // Student meets the minimum progression standard.
        if (qca >= MIN_QCA && deficient.isEmpty()) {

            ProgressionStatus status =
                    isFinalYear(e) ? ProgressionStatus.ELIGIBLE_FOR_AWARD : ProgressionStatus.PROGRESS;

            List<Module> compensatingFails =
                    findCompensatingFails(results);

            String note;

            if (compensatingFails.isEmpty())
                note = "Minimum progression standard met";
            else
                note = "Compensating fail(s) accepted";

            return new ProgressionDecision( e, e.getAcademicYear(), status, qca, new ArrayList<>(), note);
        }

        // Student did not meet the progression standard.
        List<Module> repeats = new ArrayList<>(deficient);
        repeats.addAll(findCompensatingFails(results));

        ProgressionStatus status;
        List<Module> modulesForDecision;
        String note;

        if (residualQca < MIN_QCA) {

            status = ProgressionStatus.REPEAT_YEAR;
            modulesForDecision = new ArrayList<>();
            note = "Residual QCA below " + String.format("%.2f", MIN_QCA);

        } else if (repeats.size() <= MAX_ANNUAL_REPEATS) {

            status = ProgressionStatus.ANNUAL_REPEATS;
            modulesForDecision = repeats;
            note = "Modules to repeat: " + repeats.size();

        } else {

            status = ProgressionStatus.REPEAT_YEAR;
            modulesForDecision = new ArrayList<>();
            note = "More than " + MAX_ANNUAL_REPEATS
                    + " modules to repeat";
        }

        return new ProgressionDecision(e, e.getAcademicYear(), status, qca, modulesForDecision, note);
    }

    /**
     * Returns all modules with deficient grades.
     *
     * <p>A module is deficient if its effective grade is considered
     * deficient by the grading rules (e.g. F, NG, I, I2, M, N).
     *
     * @param results module results to inspect
     * @return list of deficient modules
     */
    private List<Module> findDeficientModules(List<ModuleResult> results) {

        List<Module> deficientModules = new ArrayList<>();

        for (ModuleResult result : results) {
            if (result.getEffectiveGrade().isDeficient()) {
                deficientModules.add(result.getModule());
            }
        }

        return deficientModules;
    }

    /**
     * Returns all modules with compensating fail grades.
     *
     * <p>A compensating fail is a grade that may be compensated
     * by sufficient overall academic performance (only D1).
     *
     * @param results module results to inspect
     * @return list of compensating-fail modules
     */
    private List<Module> findCompensatingFails(List<ModuleResult> results) {

        List<Module> compensatingFails = new ArrayList<>();

        for (ModuleResult result : results) {
            if (result.getEffectiveGrade().canBeCompensated()) {
                compensatingFails.add(result.getModule());
            }
        }

        return compensatingFails;
    }

    /**
     * Determines whether the student is in the final year
     * of their programme.
     *
     * @param e the enrolment being evaluated
     * @return true if the year of study is equal to the
     *         programme duration, otherwise false
     */
    private boolean isFinalYear(Enrolment e) {
        return e.getYearOfStudy() == e.getProgramme().getDurationYears();
    }
}