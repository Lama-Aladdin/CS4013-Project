package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the progression decision for a student's enrolment
 * in a particular academic year.
 *
 * <p>Stores the student's progression status, calculated QCA,
 * any modules that must be repeated, and explanatory notes.
 * A decision cannot be changed once it has been created.
 * 
 * @author Lama
 */
public class ProgressionDecision {
    private final Enrolment enrolment;
    private final String academicYear;
    private final ProgressionStatus status;
    private final double qca;
    private final List<Module> modulesToRepeat;
    private final String notes;

    /**
     * Creates a progression decision.
     * 
     * @param enrolment         the student's enrolment
     * @param academicYear      the academic year for which the decision applies
     * @param status            the progression outcome
     * @param qca               the student's cumulative QCA (0 for research students)
     * @param modulesToRepeat   the modules that must be repeated; may be null or empty
     * @param notes             additional comments explaining the decision
     */
    public ProgressionDecision(Enrolment enrolment, String academicYear,
                               ProgressionStatus status, double qca,
                               List<Module> modulesToRepeat, String notes) {
        this.enrolment = enrolment;
        this.academicYear = academicYear;
        this.status = status;
        this.qca = qca;
        if (modulesToRepeat == null) {
            this.modulesToRepeat = new ArrayList<>();
        } else {
            this.modulesToRepeat = new ArrayList<>(modulesToRepeat);
        }
        this.notes = notes;
    }

    /**
     * Returns the student's enrolment.
     *
     * @return the enrolment associated with this decision
     */
    public Enrolment getEnrolment() {
        return enrolment;
    }

    /**
     * Returns the academic year for which the decision applies.
     *
     * @return the academic year
     */
    public String getAcademicYear() { 
        return academicYear;
    }

    /**
     * Returns the progression status.
     *
     * @return the progression status
     */
    public ProgressionStatus getStatus() {
        return status;
    }

    /**
     * Returns the student's Quality Credit Average (QCA).
     *
     * @return the QCA
     */
    public double getQCA() {
        return qca;
    }

    /**
     * Returns a copy of the modules that must be repeated.
     * Changes to the returned list do not affect this decision.
     *
     * @return a copy of the modules to be repeated; empty if none
     */
    public List<Module> getModulesToRepeat() {
        return new ArrayList<>(modulesToRepeat);
    }

    /**
     * Returns any additional notes about the decision.
     *
     * @return the notes associated with this decision
     */
    public String getNotes() {
        return notes;
    }

    /**
     * Returns a readable one-line summary of this decision,
     * for use in exam board reports.
     *
     * @return the student ID, academic year, status, QCA,
     *         module codes to repeat, and notes
     */
    @Override
    public String toString() {
        List<String> codes = new ArrayList<>();
        for (Module m : modulesToRepeat) {
            codes.add(m.getCode());
        }
        return enrolment.getStudent().getID()
                + " | " + academicYear
                + " | " + status
                + " | QCA " + String.format("%.2f", qca)
                + " | Repeat: " + (codes.isEmpty() ? "none" : String.join(", ", codes))
                + " | " + notes;
    }
}