package Goal_Module.utilities;

import java.util.Scanner;

public class MenuComponent {

    private final Scanner scanner;

    public MenuComponent(Scanner scanner) {
        this.scanner = scanner;
    }

    public int displayAndGetChoice() {

        System.out.println("\n===== GOAL SETTING MENU =====");
        System.out.println("1. Add Goal");
        System.out.println("2. View All Goals");
        System.out.println("3. Search Goal");
        System.out.println("4. Update Goal");
        System.out.println("5. Delete Goal");
        System.out.println("6. Check Goal Progress");
        System.out.println("0. Return to Main Menu");

        while (true) {
            System.out.print("Enter choice: ");

            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}


