
package AppModule;

import Goal_Module.controller.GoalController;
import Goal_Module.service.GoalService;
import Goal_Module.view.GoalView;

import java.util.Scanner;

public class Main {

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
