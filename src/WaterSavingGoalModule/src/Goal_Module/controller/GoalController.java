
package Goal_Module.controller;

import Goal_Module.entity.Goal;
import Goal_Module.service.GoalService;
import Goal_Module.view.GoalView;
import java.util.List;

public class GoalController {

    private GoalService service;
    private GoalView view;

    // Constructor
    public GoalController(GoalService service, GoalView view) {
        this.service = service;
        this.view = view;
    }

    // Main controller method
    public void run() {
        int choice;

        do {
            choice = view.showMenu();

            try {
                switch (choice) {

                    case 1:
                        // Add a new goal
                        Goal goal = view.promptForGoalInput();

                        service.addGoal(goal);

                        view.displayMessage("Water-saving goal added successfully!");
                        break;

                    case 2:
                        // Display all goals
                        List<Goal> goals = service.getAllGoals();

                        view.displayGoals(goals);
                        break;

                    case 3:
                        // Search for a goal
                        int searchId = view.promptForGoalId("Enter Goal ID to search: ");

                        Goal found = service.findGoal(searchId);

                        if (found != null) {
                            view.displayGoal(found);
                        }
                        else {
                            view.displayMessage("Goal not found.");
                        }
                        break;

                    case 4:
                        // Update existing goal
                        int updateId = view.promptForGoalId("Enter Goal ID to update: ");

                        Goal existing = service.findGoal(updateId);

                        if (existing != null) {
                            double baseline = view.promptForBaselineUsage();
                            double reduction = view.promptForReductionPercentage();

                            if (service.updateGoal(updateId, baseline, reduction)) {
                                view.displayMessage("Goal updated successfully!");
                            }
                        }
                        else {
                            view.displayMessage("Goal not found.");
                        }
                        break;

                    case 5:
                        // Delete a goal
                        int deleteId = view.promptForGoalId("Enter Goal ID to delete: ");

                        if (service.removeGoal(deleteId)) {
                            view.displayMessage("Goal deleted successfully!");
                        }
                        else {
                            view.displayMessage("Goal not found.");
                        }
                        break;

                    case 6:
                        // Check goal progress
                        int progressId = view.promptForGoalId("Enter Goal ID to check: ");

                        Goal selected = service.findGoal(progressId);

                        if (selected != null) {
                            double actualUsage = view.promptForActualUsage();
                            view.displayProgress(selected, actualUsage);
                        }
                        else {
                            view.displayMessage("Goal not found.");
                        }
                        break;

                    case 0:
                        view.displayMessage("Returning to main menu...");
                        break;

                    default:
                        view.displayMessage("Invalid choice. Enter 0 to 6.");
                }

            } catch (IllegalArgumentException e) {
                view.displayMessage("Error: " + e.getMessage());
            }

        } while (choice != 0);
    }
}



