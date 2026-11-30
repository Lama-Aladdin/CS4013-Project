package cli;

import java.util.Scanner;
import model.Enrolment;
import model.ProgressionDecision;
import model.Student;
import model.Transcript;
import service.RecordsSystem;

/**
 * The menu a student sees: they can only view their own record.
 */
public class StudentMenu extends Menu {

    private final Student student;

    /**
     * @param system the records system
     * @param scanner the shared keyboard reader
     * @param student the logged-in student
     */
    public StudentMenu(RecordsSystem system, Scanner scanner, Student student) {
        super("Student Menu - " + student.getName(), system, scanner);
        this.student = student;
    }

    /**
     * Prints the student's options.
     */
    @Override
    protected void showOptions() {
        System.out.println("1. View my transcript");
        System.out.println("2. View my QCA for one semester");
        System.out.println("3. View my overall QCA");
        System.out.println("4. View my progression status");
    }

    /**
     * Does the chosen action.
     *
     * @param choice the number the user typed
     */
    @Override
    protected void handleChoice(int choice) {
        Transcript t = system.getTranscript(student);
        if (t == null) {
            System.out.println("You are not enrolled on a programme.");
            return;
        }
        switch (choice) {
            case 1:
                System.out.println(t);
                break;
            case 2:
                String year = ask("Academic year (e.g. 2026/27): ");
                try {
                    int sem = Integer.parseInt(ask("Semester (1 or 2): "));
                    System.out.printf("Semester %d, %s QCA: %.2f%n", sem, year, t.getSemesterQCA(sem, year));
                } catch (NumberFormatException ex) {
                    System.out.println("Semester must be a number.");
                }
                break;
            case 3:
                System.out.printf("Cumulative QCA: %.2f%n", t.getCumulativeQCA());
                System.out.printf("Award QCA: %.2f%n", t.getAwardQCA());
                break;
            case 4:
                Enrolment e = student.getCurrentEnrolment();
                try {
                    ProgressionDecision d = e.getProgramme().getProgressionRule().evaluate(e);
                    System.out.println("Status: " + d.getStatus());
                    System.out.println("Notes: " + d.getNotes());
                } catch (IllegalArgumentException ex) {
                    System.out.println("No results recorded yet.");
                }
                break;
            default:
                System.out.println("Not a valid option.");
        }
    }
}
