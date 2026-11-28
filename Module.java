package model;

public class Module {

    private final String code;
    private final String title;
    private final int credits;
    private final int semester;
    private final String lecturer;

    public Module(String code, String title, int credits, int semester, String lecturer) {
        this.code = code;
        this.title = title;
        this.credits = credits;
        this.semester = semester;
        this.lecturer = lecturer;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getCredits() {
        return credits;
    }

    public int getSemester() {
        return semester;
    }

    public String getLecturer() {
        return lecturer;
    }

    @Override
    public String toString() {
        return code + " - " + title;
    }
}