package cli;

import java.util.List;
import java.util.Scanner;
import model.AttemptType;
import model.Faculty;
import model.InvalidGradeException;
import model.Module;
import model.Student;
import model.Transcript;
import service.RecordsSystem;

/**
 * The menu a lecturer sees: they can submit results for their own
 * modules and look up any student's transcript.
 */
public class FacultyMenu extends Menu {

    private final Faculty faculty;

    /**
     * @param system the records system
     * @param scanner the shared keyboard reader
     * @param faculty the logged-in faculty member
     */
    public FacultyMenu(RecordsSystem system, Scanner scanner, Faculty faculty) {
        super("Faculty Menu - " + faculty.getName(), system, scanner);
        this.faculty = faculty;
    }

    /**
     * Prints the faculty member's options.
     */
    @Override
    protected void showOptions() {
        System.out.println("1. List my modules");
        System.out.println("2. Submit results for one of my modules");
        System.out.println("3. Look up a student's transcript");
    }

    /**
     * Does the chosen action.
     *
     * @param choice the number the user typed
     */
    @Override
    protected void handleChoice(int choice) {
        switch (choice) {
            case 1:
                listMyModules();
                break;
            case 2:
                submitResults();
                break;
            case 3:
                lookUpTranscript();
                break;
            default:
                System.out.println("Not a valid option.");
        }
    }

    /** Prints the modules this lecturer teaches. */
    private void listMyModules() {
        List<Module> mine = system.getModulesTaughtBy(faculty);
        if (mine.isEmpty()) {
            System.out.println("You are not listed as the lecturer for any module.");
        }
        for (Module m : mine) {
            System.out.println(m.getCode() + " - " + m.getTitle() + " (semester " + m.getSemester() + ")");
        }
    }

    /**
     * Asks for a module the lecturer teaches, then records grades one
     * student at a time until a blank ID is entered.
     */
    private void submitResults() {
        String code = ask("Module code: ").toUpperCase();
        Module m = system.findModule(code);
        if (m == null || !system.getModulesTaughtBy(faculty).contains(m)) {
            System.out.println("You don't teach a module with that code.");
            return;
        }
        String year = ask("Academic year (e.g. 2026/27): ");
        while (true) {
            String id = ask("Student ID (leave blank to finish): ");
            if (id.isEmpty()) {
                break;
            }
            String grade = ask("Grade (e.g. B2): ");
            String type = ask("Attempt: 1 = normal, 2 = annual repeat, 3 = link-in: ");
            AttemptType attempt = type.equals("2") ? AttemptType.ANNUAL_REPEAT
                    : type.equals("3") ? AttemptType.LINK_IN : AttemptType.NORMAL;
            try {
                system.recordResult(id, code, grade, attempt, year);
                System.out.println("Saved.");
            } catch (InvalidGradeException | IllegalArgumentException ex) {
                System.out.println("Not saved: " + ex.getMessage());
            }
        }
    }

    /** Prints any student's transcript. */
    private void lookUpTranscript() {
        Student s = system.findStudent(ask("Student ID: "));
        if (s == null) {
            System.out.println("No student with that ID.");
            return;
        }
        Transcript t = system.getTranscript(s);
        System.out.println(t == null ? "That student is not enrolled." : t.toString());
    }
}
