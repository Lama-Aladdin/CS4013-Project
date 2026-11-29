package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Calculates Quality Credit Averages (QCA) for students.
 * QCA = Sum of QCS / (Attempted Hours - Non-Quality Hours)
 *
 * @author Hugh
 */
public class QCACalculator {

    private QCACalculator() {
    }

    /**
     * Core QCA formula. For each result, multiplies effective QPV by credits
     * to get QCS. Rounds to 2 decimal places to avoid floating-point errors.
     */
    public static double calculateQCA(List<ModuleResult> results) {
        double totalQCS = 0.0;
        int attemptedHours = 0;
        int nonQualityHours = 0;

        for (ModuleResult r : results) {
            int credits = r.getModule().getCredits();
            Grade effective = r.getEffectiveGrade();

            totalQCS += effective.getQpv() * credits;
            attemptedHours += credits;

            if (!effective.countsInQca()) {
                nonQualityHours += credits;
            }
        }

        int qualityHours = attemptedHours - nonQualityHours;

        if (qualityHours == 0) {
            return 0.0;
        }

        double qca = totalQCS / qualityHours;
        return Math.round(qca * 100.0) / 100.0;
    }

    /**
     * QCA for a single semester in a given academic year.
     */
    public static double semesterQCA(Enrolment enrolment, int semester, String year) {
        List<ModuleResult> filtered = new ArrayList<>();

        for (ModuleResult r : enrolment.getResults()) {
            if (r.getSemester() == semester && r.getAcademicYear().equals(year)) {
                filtered.add(r);
            }
        }

        return calculateQCA(filtered);
    }

    /**
     * Cumulative QCA across all modules, using best attempt per module.
     */
    public static double cumulativeQCA(Enrolment enrolment) {
        return calculateQCA(enrolment.getBestResults());
    }

    /**
     * Award QCA with year weighting: Year 1 excluded,
     * Year 2 weight 1, Years 3+ weight 2.
     */
    public static double awardQCA(Enrolment enrolment) {
        List<ModuleResult> weighted = new ArrayList<>();

        for (ModuleResult r : enrolment.getBestResults()) {
            int year = yearFromAcademicYear(r.getAcademicYear(), enrolment.getStartYear());

            if (year == 1) {
                continue;
            }

            int factor = (year == 2) ? 1 : 2;

            for (int i = 0; i < factor; i++) {
                weighted.add(r);
            }
        }

        return calculateQCA(weighted);
    }

    /**
     * Residual QCA — excludes deficient and compensatable grades.
     * Used by progression rules to decide if repeats can help.
     */
    public static double residualQCA(Enrolment enrolment) {
        List<ModuleResult> filtered = new ArrayList<>();

        for (ModuleResult r : enrolment.getBestResults()) {
            Grade g = r.getEffectiveGrade();
            if (!g.isDeficient() && !g.canBeCompensated()) {
                filtered.add(r);
            }
        }

        return calculateQCA(filtered);
    }

    /**
     * Works out the year of study from academic year strings.
     */
    private static int yearFromAcademicYear(String academicYear, String startYear) {
        int resultStart = Integer.parseInt(academicYear.substring(0, 4));
        int enrolStart = Integer.parseInt(startYear.substring(0, 4));
        return resultStart - enrolStart + 1;
    }
}
