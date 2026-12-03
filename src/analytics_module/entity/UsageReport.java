package analytics_module.entity;

// Stores the values shown in the monthly report.
public class UsageReport {

    private final double showerLitres;
    private final double toiletLitres;
    private final double applianceLitres;
    private final double totalLitres;
    private final double averageLitresPerDay;
    private final double estimatedBill;
    private final String highestUsageType;
    private final double highestUsagePercentage;
    private final String savingTip;

    public UsageReport(double showerLitres, double toiletLitres,
                       double applianceLitres, double totalLitres,
                       double averageLitresPerDay, double estimatedBill,
                       String highestUsageType, double highestUsagePercentage,
                       String savingTip) {
        this.showerLitres = showerLitres;
        this.toiletLitres = toiletLitres;
        this.applianceLitres = applianceLitres;
        this.totalLitres = totalLitres;
        this.averageLitresPerDay = averageLitresPerDay;
        this.estimatedBill = estimatedBill;
        this.highestUsageType = highestUsageType;
        this.highestUsagePercentage = highestUsagePercentage;
        this.savingTip = savingTip;
    }

    public double getShowerLitres() {
        return showerLitres;
    }

    public double getToiletLitres() {
        return toiletLitres;
    }

    public double getApplianceLitres() {
        return applianceLitres;
    }

    public double getTotalLitres() {
        return totalLitres;
    }

    public double getAverageLitresPerDay() {
        return averageLitresPerDay;
    }

    public double getEstimatedBill() {
        return estimatedBill;
    }

    public String getHighestUsageType() {
        return highestUsageType;
    }

    public double getHighestUsagePercentage() {
        return highestUsagePercentage;
    }

    public String getSavingTip() {
        return savingTip;
    }
}
