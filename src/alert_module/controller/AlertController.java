package alert_module.controller;

import alert_module.entity.WaterUsageAlert;
import alert_module.service.AlertService;

public class AlertController {

    private AlertService alertService = new AlertService();

    public void checkAlerts(WaterUsageAlert alert) {

        alertService.checkUsageThreshold(alert);
        alertService.checkGoalLimit(alert);
    }
}