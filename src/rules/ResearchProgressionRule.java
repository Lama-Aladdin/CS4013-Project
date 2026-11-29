package rules;

import java.util.ArrayList;
import java.util.List;

import model.Enrolment;
import model.Grade;
import model.ModuleResult;
import model.ProgressionDecision;
import model.ProgressionStatus;

/**
 * Progression rules for research programmes.
 *
 * <p>Research students are assessed through an annual review
 * recorded as a pass/fail result (P/N) rather than by QCA.
 * Progression decisions are based on the most recent annual
 * review result.
 *
 * <p>This is a simplifying assumption: the UL Handbook of Academic
 * Regulations 2026/27 (Chapter 5) handles research progression
 * through panel review rather than module grades.
 *
 * @author Lama
 */
public class ResearchProgressionRule implements ProgressionRule {

    /**
     * Evaluates a research enrolment and determines the student's
     * progression outcome.
     *
     * @param e the enrolment to evaluate
     * @return a progression decision containing the student's
     *         progression status and review outcome the QCA is
     *         always 0 because research students do not have one
     * @throws IllegalArgumentException if the enrolment has no results
     */
    @Override
    public ProgressionDecision evaluate(Enrolment e) {

        // Step 1: Get all results.
        List<ModuleResult> results = e.getResults();

        if (results == null || results.isEmpty()) {
            throw new IllegalArgumentException(
                    "No results recorded for this enrolment");
        }

        // Step 2: Find the latest annual review.
        ModuleResult review = findLatestReview(results);

        ProgressionStatus status;
        String note;

        // Step 3: No review found.
        if (review == null) {

            status = ProgressionStatus.REPEAT_YEAR;
            note = "No annual review result";

        // Step 4: Passed review.
        } else if (review.getEffectiveGrade() == Grade.P) {

            status = isFinalYear(e)
                    ? ProgressionStatus.ELIGIBLE_FOR_AWARD
                    : ProgressionStatus.PROGRESS;

            note = "Annual review passed";

        // Step 5: Failed review.
        } else {

            status = ProgressionStatus.REPEAT_YEAR;
            note = "Annual review not passed";
        }

        // Step 6: Return the decision.
        return new ProgressionDecision(
                e,
                e.getAcademicYear(),
                status,
                0.0,
                new ArrayList<>(),
                note
        );
    }

    /**
     * Returns the most recent annual review result.
     *
     * <p>The most recent annual review is the last result whose
     * effective grade is either P or N.
     *
     * @param results results to search
     * @return the latest review result, or null if none exists
     */
    private ModuleResult findLatestReview(List<ModuleResult> results) {

        ModuleResult latestReview = null;

        for (ModuleResult result : results) {

            Grade grade = result.getEffectiveGrade();

            if (grade == Grade.P || grade == Grade.N) {
                latestReview = result;
            }
        }

        return latestReview;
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
        return e.getYearOfStudy()
                == e.getProgramme().getDurationYears();
    }
}