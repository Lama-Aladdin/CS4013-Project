package model;

public class ModuleResult {

    private final Module module;
    private final Grade grade;
    private final int semester;
    private final AttemptType attemptType;
    private final String academicYear;

    public ModuleResult(Module module, Grade grade, int semester, AttemptType attemptType, String academicYear) {
        this.module = module;
        this.grade = grade;
        this.semester = semester;
        this.attemptType = attemptType;
        this.academicYear = academicYear;
    }

    public Module getModule() {
        return module;
    }

    public Grade getGrade() {
        return grade;
    }

    public int getSemester() {
        return semester;
    }

    public AttemptType getAttemptType() {
        return attemptType;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public Grade getEffectiveGrade() {
        if (attemptType == AttemptType.ANNUAL_REPEAT && grade.getQpv() > Grade.C3.getQpv()) {
            return Grade.C3;
        }
        return grade;
    }
}