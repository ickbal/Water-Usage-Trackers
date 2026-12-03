package alert_module.entity;

public class WaterUsageAlert {

    private double currentUsage;
    private double usageThreshold;
    private double waterSavingGoal;

    public WaterUsageAlert(double currentUsage,
                           double usageThreshold,
                           double waterSavingGoal) {
        this.currentUsage = currentUsage;
        this.usageThreshold = usageThreshold;
        this.waterSavingGoal = waterSavingGoal;
    }

    public double getCurrentUsage() {
        return currentUsage;
    }

    public double getUsageThreshold() {
        return usageThreshold;
    }

    public double getWaterSavingGoal() {
        return waterSavingGoal;
    }

    public void setCurrentUsage(double currentUsage) {
        this.currentUsage = currentUsage;
    }

    public void setUsageThreshold(double usageThreshold) {
        this.usageThreshold = usageThreshold;
    }

    public void setWaterSavingGoal(double waterSavingGoal) {
        this.waterSavingGoal = waterSavingGoal;
    }
}