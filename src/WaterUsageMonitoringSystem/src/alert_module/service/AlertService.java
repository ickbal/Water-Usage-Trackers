package alert_module.service;

import alert_module.entity.WaterUsageAlert;
import alert_module.utilities.AlertUtils;
import alert_module.view.AlertView;

public class AlertService {

    private static final double WARNING_PERCENTAGE = 0.9;

    private AlertView alertView = new AlertView();

    public void checkUsageThreshold(WaterUsageAlert alert) {

        if (alert.getCurrentUsage() > alert.getUsageThreshold()) {

            displayWarning("Water usage exceeds the limit!");

        } else {

            alertView.displayMessage("Water usage is normal.");
        }
    }

    public void checkGoalLimit(WaterUsageAlert alert) {

        double usage = alert.getCurrentUsage();
        double goal = alert.getWaterSavingGoal();

        if (goal <= 0) {

            displayWarning("Invalid water-saving target!");

        } else if (usage >= goal) {

            displayWarning("Water-saving target reached or exceeded!");

        } else if (usage >= goal * WARNING_PERCENTAGE) {

            displayWarning("Approaching water-saving target!");
        }
    }

    public void displayWarning(String message) {

        alertView.displayMessage(AlertUtils.formatWarning(message));
    }
}