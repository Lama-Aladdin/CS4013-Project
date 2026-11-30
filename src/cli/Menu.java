package cli;

import java.util.Scanner;
import service.RecordsSystem;

/**
 * A text menu: shows numbered options, reads the user's choice,
 * and repeats until they pick 0. Each subclass supplies its own options.
 */
public abstract class Menu{
  protected final String title;
  protected final RecordsSystem system;
  protected final Scanner scanner;

  /**
   * Creates a menu.
   *
   * @param title shown at the top of the menu
   * @param system the records system
   * @param scanner the one keyboard reader shared by the whole program
   */
  protected Menu(String title, RecordsSystem system, Scanner scanner){
    this.title = title;
    this.system = system;
    this.scanner = scanner;
    
  }

  /**
   * Shows the menu and handles choices until the user picks 0.
   * Typing something that isn't a number shows a message instead of crashing.
   */
  public void run() {
        while (true){
            System.out.println();
            System.out.println("=== " + title + " ===");
            showOptions();
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim()); 
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a number.");
                continue;
            }

            if (choice == 0) {
                break;
            }
            handleChoice(choice);
        }
    }

  /**
   * Prints a prompt and reads one line of input.
   *
   * @param prompt the text to show, e.g. "Student ID: "
   * @return what the user typed, without spaces at either end
   */
  protected String ask(String prompt){
    System.out.print(prompt);
    return scanner.nextLine().trim();
  }

  /**
   * Prints this menu's numbered options.
   */
  protected abstract void showOptions();

  /**
   * Does the action for the chosen option.
   *
   * @param choice the number the user typed
   */
  protected abstract void handleChoice(int choice);
  
}
