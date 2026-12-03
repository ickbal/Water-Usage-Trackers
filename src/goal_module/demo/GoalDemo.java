package goal_module.demo;

import goal_module.controller.GoalController;
import goal_module.service.GoalService;
import goal_module.view.GoalView;

import java.util.Scanner;

public class GoalDemo {

    public static void main(String[] args) {

        // Create Scanner for user input
        Scanner scanner = new Scanner(System.in);

        // Create the Service object
        GoalService service = new GoalService();

        // Create the View object
        GoalView view = new GoalView(scanner);

        // Create the Controller object
        GoalController controller =
                new GoalController(service, view);

        // Start the Water-Saving Goal-Setting Module
        controller.run();
    }
}
