package alert_module.demo;

import alert_module.entity.WaterUsageAlert;
import alert_module.controller.AlertController;

public class AlertDemo {

    public static void main(String[] args) {

        WaterUsageAlert alert =
                new WaterUsageAlert(450, 500, 480);

        AlertController controller = new AlertController();

        controller.checkAlerts(alert);
    }
}
