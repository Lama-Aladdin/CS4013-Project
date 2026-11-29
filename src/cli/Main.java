package cli;

import java.io.IOException;
import java.util.Scanner;
import model.Department;
import model.Faculty;
import model.Student;
import service.RecordsSystem;


public class Main {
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

      
  
