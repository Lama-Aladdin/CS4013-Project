package cli;

import java.io.IOException;
import java.util.Scanner;
import model.Department;
import model.Faculty;
import model.Student;
import service.RecordsSystem;

/**
 * Starts the UL Student Records System.
 */
public class Main {

  /**
   * Loads all data, logs the user in as a student, faculty member or
   * department, opens their menu, and saves everything when they exit.
   *
   * @param args not used
   */
  public static void main(String[] args) {

        RecordsSystem system = new RecordsSystem("csv/");
        try {
            system.loadAll();
        } catch (IOException ex) {
            System.out.println("Could not load data: " + ex.getMessage());
            return;
        }

        Scanner scanner = new Scanner(System.in);
    
        System.out.println("UL Student Records:");
        System.out.println("1. Student");
        System.out.println("2. Faculty");
        System.out.println("3. Department");
        System.out.print("Choice: ");
        String role = scanner.nextLine().trim();

        System.out.print("Enter your ID: ");
        String id = scanner.nextLine().trim();

        Menu menu = null;
        if (role.equals("1")) {
            Student s = system.findStudent(id);
            if (s != null) {
                menu = new StudentMenu(system, scanner, s);
            }
        } else if (role.equals("2")) {
            Faculty f = system.findFaculty(id);
            if (f != null) {
                menu = new FacultyMenu(system, scanner, f);
            }
        } else if (role.equals("3")) {
            Department d = system.findDepartment(id);
            if (d != null) {
                menu = new DepartmentMenu(system, scanner, d);
            }
        }

    if (menu == null) {
            System.out.println("Unknown choice or ID.");
            return;
        }
        menu.run();

        try {
            system.saveAll();
            System.out.println("Saved. Goodbye!");
        } catch (IOException ex) {
            System.out.println("Could not save data: " + ex.getMessage());
        }
    }
}
        

    
      
  
