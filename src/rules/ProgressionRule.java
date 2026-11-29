package rules;

import model.Enrolment;
import model.ProgressionDecision;

/**
 * A set of progression rules for one programme type.
 * 
 * <p>Each programme type (undergraduate, taught postgraduate and
 * research) provides its own implementation, so an exam board can
 * evaluate any student without knowing which type they are on.
 * 
 * @author Lama
 */
public interface ProgressionRule {
    /**
     * Evaluates a student's enrolment against the progression rules.
     * 
     * @param e the enrolment to evaluate
     * 
     * @return the progression decision for that enrolment
     */
    ProgressionDecision evaluate(Enrolment e);
}