package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Wraps an Enrolment and provides methods for viewing
 * a student's academic record and QCA calculations.
 *
 * @author Hugh
 */
public class Transcript {

    private final Enrolment enrolment;

    public Transcript(Enrolment enrolment) {
        this.enrolment = enrolment;
    }

    public Enrolment getEnrolment() {
        return enrolment;
    }

    /**
     * Returns results for a specific semester and academic year.
     */
    public List<ModuleResult> getSemesterResults(int semester, String year) {
        List<ModuleResult> filtered = new ArrayList<>();

        for (ModuleResult r : enrolment.getResults()) {
            if (r.getSemester() == semester && r.getAcademicYear().equals(year)) {
                filtered.add(r);
            }
        }

        return filtered;
    }

    /**
     * QCA for a single semester.
     */
    public double getSemesterQCA(int semester, String year) {
        return QCACalculator.semesterQCA(enrolment, semester, year);
    }

    /**
     * Cumulative QCA across all modules to date.
     */
    public double getCumulativeQCA() {
        return QCACalculator.cumulativeQCA(enrolment);
    }

    /**
     * Award QCA with year weighting for degree classification.
     */
    public double getAwardQCA() {
        return QCACalculator.awardQCA(enrolment);
    }

    /**
     * Total credits earned — only counts modules where the grade earns credits.
     */
    public int getTotalCreditsEarned() {
        int total = 0;

        for (ModuleResult r : enrolment.getBestResults()) {
            if (r.getGrade().earnsCredits()) {
                total += r.getModule().getCredits();
            }
        }

        return total;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Transcript for: ").append(enrolment.getStudent().getName()).append("\n");
        sb.append("Programme: ").append(enrolment.getProgramme().getName()).append("\n");
        sb.append("Year of Study: ").append(enrolment.getYearOfStudy()).append("\n");
        sb.append("-------------------------------------------\n");

        for (ModuleResult r : enrolment.getBestResults()) {
            sb.append(r.getModule().getCode())
              .append(" - ")
              .append(r.getModule().getTitle())
              .append(" | Grade: ").append(r.getGrade())
              .append(" | Credits: ").append(r.getModule().getCredits())
              .append("\n");
        }

        sb.append("-------------------------------------------\n");
        sb.append("Credits Earned: ").append(getTotalCreditsEarned()).append("\n");
        sb.append("Cumulative QCA: ").append(getCumulativeQCA()).append("\n");

        return sb.toString();
    }
}
