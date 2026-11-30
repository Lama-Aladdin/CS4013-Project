package cli;

import java.util.List;
import java.util.Scanner;
import model.Department;
import model.Module;
import model.Programme;
import model.ProgressionDecision;
import model.ProgressionStatus;
import model.ResearchProgramme;
import model.Student;
import model.TaughtPostgradProgramme;
import model.UndergradProgramme;
import service.RecordsSystem;

/**
 * The menu a department sees: it runs the admin tasks (adding students,
 * programmes and modules, registering students) and holds exam boards.
 */
public class DepartmentMenu extends Menu {

    private final Department department;

    /**
     * @param system the records system
     * @param scanner the shared keyboard reader
     * @param department the logged-in department
     */
    public DepartmentMenu(RecordsSystem system, Scanner scanner, Department department) {
        super("Department Menu - " + department.getName(), system, scanner);
        this.department = department;
    }

    /**
     * Prints the department's options.
     */
    @Override
    protected void showOptions() {
        System.out.println("1. Add a student");
        System.out.println("2. Add a programme");
        System.out.println("3. Add a module");
        System.out.println("4. Register a student on a programme");
        System.out.println("5. Hold an exam board");
        System.out.println("6. Show students not meeting the minimum standard");
        System.out.println("7. List our programmes");
    }

    /**
     * Does the chosen action.
     *
     * @param choice the number the user typed
     */
    @Override
    protected void handleChoice(int choice) {
        try {
            switch (choice) {
                case 1: addStudent(); break;
                case 2: addProgramme(); break;
                case 3: addModule(); break;
                case 4: registerStudent(); break;
                case 5: holdExamBoard(false); break;
                case 6: holdExamBoard(true); break;
                case 7: listProgrammes(); break;
                default: System.out.println("Not a valid option.");
            }
        } catch (NumberFormatException ex) {
            System.out.println("That should have been a number. Nothing was saved.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Not saved: " + ex.getMessage());
        }
    }

    /** Adds a new student. */
    private void addStudent() {
        String id = ask("Student ID: ");
        if (system.findStudent(id) != null) {
            System.out.println("A student with that ID already exists.");
            return;
        }
        system.addStudent(new Student(id, ask("Full name: "), ask("Email: ")));
        System.out.println("Student added.");
    }

    /** Adds a new programme run by this department. */
    private void addProgramme() {
        String code = ask("Programme code: ").toUpperCase();
        if (system.findProgramme(code) != null) {
            System.out.println("A programme with that code already exists.");
            return;
        }
        String name = ask("Programme name: ");
        String type = ask("Type: 1 = undergraduate, 2 = taught postgraduate, 3 = research: ");
        int years = Integer.parseInt(ask("Duration in years: "));
        Programme p;
        if (type.equals("1")) {
            p = new UndergradProgramme(code, name, years, department);
        } else if (type.equals("2")) {
            p = new TaughtPostgradProgramme(code, name, years, department,
                    ask("Dissertation module code: ").toUpperCase());
        } else if (type.equals("3")) {
            p = new ResearchProgramme(code, name, years, department);
        } else {
            System.out.println("Not a valid type.");
            return;
        }
        system.addProgramme(p);
        System.out.println("Programme added.");
    }

    /** Adds a new module. */
    private void addModule() {
        String code = ask("Module code: ").toUpperCase();
        if (system.findModule(code) != null) {
            System.out.println("A module with that code already exists.");
            return;
        }
        String title = ask("Title: ");
        int credits = Integer.parseInt(ask("Credits: "));
        int semester = Integer.parseInt(ask("Semester (1 or 2): "));
        String lecturer = ask("Lecturer's full name: ");
        system.addModule(new Module(code, title, credits, semester, lecturer));
        System.out.println("Module added.");
    }

    /** Registers an existing student on an existing programme. */
    private void registerStudent() {
        String id = ask("Student ID: ");
        String code = ask("Programme code: ").toUpperCase();
        String year = ask("Start year (e.g. 2026/27): ");
        system.registerStudent(id, code, year);
        System.out.println("Student registered.");
    }

    /**
     * Holds an exam board for this department and prints the decisions.
     *
     * @param onlyProblems true to show only students who did not meet the minimum standard
     */
    private void holdExamBoard(boolean onlyProblems) {
        String year = ask("Academic year (e.g. 2026/27): ");
        int semester = Integer.parseInt(ask("Semester (1 or 2): "));
        List<ProgressionDecision> decisions = system.runExamBoard(department, year, semester);
        int shown = 0;
        for (ProgressionDecision d : decisions) {
            boolean metStandard = d.getStatus() == ProgressionStatus.PROGRESS
                    || d.getStatus() == ProgressionStatus.ELIGIBLE_FOR_AWARD;
            if (!onlyProblems || !metStandard) {
                System.out.println(d);
                shown++;
            }
        }
        if (shown == 0) {
            System.out.println(onlyProblems ? "Every student met the minimum standard." : "No students with results to review.");
        }
    }

    /** Lists the programmes this department runs. */
    private void listProgrammes() {
        for (Programme p : department.getProgrammes()) {
            System.out.println(p.getCode() + " - " + p.getName() + " (" + p.getLevel() + ", "
                    + p.getDurationYears() + " years)");
        }
    }
}
