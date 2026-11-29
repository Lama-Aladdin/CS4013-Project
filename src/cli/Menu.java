package cli;

public abstract class Menu{
  protected final String title;
  protected final RecordsSystem system;
  protected final Scanner scanner;

  protected Menu(String title, RecordsSystem system, Scanner scanner){
    this.title = title;
    this.system = system;
    this.scanner = scanner;
    
  }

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

  protected abstract void showOptions();

  protected abstract void handleChoice(int choice);
  
}
