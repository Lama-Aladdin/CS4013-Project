package rules;

import java.util.ArrayList;
import java.util.List;

import model.Enrolment;
import model.Grade;
import model.Module;
import model.ModuleResult;
import model.ProgressionDecision;
import model.ProgressionStatus;
import model.TaughtPostgradProgramme;
import model.QCACalculator;

/**
 * Progression rules for taught postgraduate (master's) programmes
 * (UL Handbook of Academic Regulations 2026/27, MS 2.7.1).
 *
 * <p>
 * A student meets the minimum progression standard if:
 * <ul>
 * <li>their cumulative QCA is at least 2.00,</li>
 * <li>they have no deficient grades, and</li>
 * <li>their dissertation grade is at least C3.</li>
 * </ul>
 *
 * <p>
 * D1 grades may be compensated when the minimum progression
 * standard is met. Students who do not meet the standard may be
 * required to repeat modules or repeat the year.
 *
 * @author Lama
 */
public class TaughtPostgradProgressionRule implements ProgressionRule {

    private static final double MIN_QCA = 2.00;
    private static final int MAX_ANNUAL_REPEATS = 4;
    private static final Grade MIN_DISSERTATION = Grade.C3;

    /**
     * Evaluates a taught postgraduate enrolment and determines
     * the student's progression outcome.
     *
     * @param e the enrolment to evaluate
     * @return a progression decision containing the student's progression status,
     *         QCA, repeat modules and notes
     * @throws IllegalArgumentException if the enrolment has no results
     */
    @Override
    public ProgressionDecision evaluate(Enrolment e) {
        // Step 1: Get best results; throw if empty.
        List<ModuleResult> results = e.getBestResults();

        if (results == null || results.isEmpty())
            throw new IllegalArgumentException("No results recorded for this enrolment");

        // Step 2: Get cumulative and residual QCA, find deficient modules.
        double qca = QCACalculator.cumulativeQCA(e);
        double residualQca = QCACalculator.residualQCA(e);

        List<Module> deficient = findDeficientModules(results);

        // Step 3: Check dissertation.
        boolean dissertationPassed = dissertationPassed(e, results);

        // Step 4: Check minimum standard.
        if (qca >= MIN_QCA && deficient.isEmpty() && dissertationPassed) {

            ProgressionStatus status = isFinalYear(e) ? ProgressionStatus.ELIGIBLE_FOR_AWARD
                    : ProgressionStatus.PROGRESS;

            return new ProgressionDecision(e, e.getAcademicYear(), status, qca, new ArrayList<>(),
                    "Minimum standard met");
        }

        // Step 5: Build repeat list.
        List<Module> repeats = new ArrayList<>(deficient);
        repeats.addAll(findCompensatingFails(results));

        ProgressionStatus status;
        List<Module> modulesForDecision;
        String note;

        // Dissertation is the only issue.
        if (qca >= MIN_QCA && deficient.isEmpty() && !dissertationPassed) {
            status = ProgressionStatus.ANNUAL_REPEATS;
                       modulesForDecision = new ArrayList<>();
            String dissertationCode =
                    ((TaughtPostgradProgramme) e.getProgramme()).getDissertation();
            for (ModuleResult result : results) {
                if (result.getModule().getCode().equals(dissertationCode)) {
                    modulesForDecision.add(result.getModule());
                }
            }
            note = modulesForDecision.isEmpty()
                    ? "Dissertation result missing"
                    : "Dissertation below C3";

            // Step 6: Residual QCA / repeat count.
        } else if (residualQca < MIN_QCA) {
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
            note = "More than " + MAX_ANNUAL_REPEATS + " modules to repeat";
        }

        // Step 7: Return the decision.
        return new ProgressionDecision(e, e.getAcademicYear(), status, qca, modulesForDecision, note);
    }

    /**
     * Determines whether the dissertation requirement has been met.
     *
     * <p>
     * The dissertation is passed when its effective grade is
     * at least {@code MIN_DISSERTATION} (C3). If no dissertation
     * result is present, the method returns {@code true} for
     * non-final-year students and {@code false} for final-year
     * students.
     *
     * @param e       the enrolment being evaluated
     * @param results the student's best module results
     * @return true if the dissertation requirement is satisfied,
     *         otherwise false
     */
    private boolean dissertationPassed(Enrolment e, List<ModuleResult> results) {

        TaughtPostgradProgramme programme = (TaughtPostgradProgramme) e.getProgramme();

        String dissertationCode = programme.getDissertation();

        for (ModuleResult result : results) {
            if (result.getModule().getCode().equals(dissertationCode)) {
                return result.getEffectiveGrade().getQpv() >= MIN_DISSERTATION.getQpv();
            }
        }

        // Dissertation result not found.
        // If final year, it should have been completed.
        // Otherwise it is not due yet.
        return !isFinalYear(e);
    }

    /**
     * Returns all modules with deficient grades.
     *
     * <p>
     * A module is deficient if its effective grade is considered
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
     * <p>
     * A compensating fail is a grade that may be compensated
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