
package Goal_Module.view;

import Goal_Module.entity.Goal;
import Goal_Module.utilities.MenuComponent;

import java.util.List;
import java.util.Scanner;

public class GoalView {

    private final Scanner scanner;
    private final MenuComponent menu;

    public GoalView(Scanner scanner) {
        this.scanner = scanner;
        this.menu = new MenuComponent(scanner);
    }

    public int showMenu() {
        return menu.displayAndGetChoice();
    }

    public Goal promptForGoalInput() {

        int goalId = promptForGoalId("Enter Goal ID: ");
        int householdId = promptForGoalId("Enter Household ID: ");

        double baseline = promptForBaselineUsage();
        double reduction = promptForReductionPercentage();

        return new Goal(
                goalId,
                householdId,
                baseline,
                reduction
        );
    }

    public int promptForGoalId(String message) {
        System.out.print(message);
        return readInt();
    }

    public double promptForBaselineUsage() {
        System.out.print("Enter baseline usage (L): ");
        return readDouble();
    }

    public double promptForReductionPercentage() {
        System.out.print("Enter reduction percentage: ");
        return readDouble();
    }

    public double promptForActualUsage() {
        System.out.print("Enter actual usage (L): ");
        return readDouble();
    }

    public void displayGoal(Goal goal) {

        System.out.println("\n--- Goal Details ---");
        System.out.println("Goal ID: " + goal.getGoalID());
        System.out.println("Household ID: " + goal.getHouseholdID());
        System.out.println("Baseline: " + goal.getBaselineUsage() + " L");
        System.out.println("Reduction: " + goal.getReductionPercentage() + "%");
        System.out.println("Target: " + goal.getTargetUsage() + " L");
    }

    public void displayGoals(List<Goal> goals) {

        if (goals.isEmpty()) {
            displayMessage("No goals found.");
            return;
        }

        for (Goal goal : goals) {
            displayGoal(goal);
        }
    }

    public void displayProgress(
            Goal goal, double actualUsage) {

        if (!Double.isFinite(actualUsage) || actualUsage < 0) {
            throw new IllegalArgumentException("Actual usage must be non-negative.");
        }

        double saved =
                goal.getBaselineUsage() - actualUsage;

        double percentage =
                saved / goal.getBaselineUsage() * 100;

        System.out.println("\n--- Goal Progress ---");
        System.out.println("Target: " + goal.getTargetUsage() + " L");
        System.out.println("Actual Usage: " + actualUsage + " L");
        System.out.println("Water Saved: " + saved + " L");
        System.out.printf("Savings: %.2f%%%n", percentage);

        if (actualUsage <= goal.getTargetUsage()) {
            displayMessage("Goal Status: ACHIEVED!");
        }
        else {
            displayMessage("Goal Status: NOT ACHIEVED!");
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    private int readInt() {
        while (true) {
            try {
                return Integer.parseInt(
                        scanner.nextLine().trim()
                );
            } catch (NumberFormatException e) {
                System.out.print("Invalid integer. Try again: ");
            }
        }
    }

    private double readDouble() {
        while (true) {
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());

                if (!Double.isFinite(value)) {
                    throw new NumberFormatException();
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Try again: ");
            }
        }
    }
}

