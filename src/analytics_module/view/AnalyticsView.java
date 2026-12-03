package analytics_module.view;

import analytics_module.entity.UsageReport;
import java.time.LocalDate;

public class AnalyticsView {

    public void displayMonthlyReport(UsageReport report, LocalDate reportDate) {
        System.out.println("\n===== MONTHLY WATER REPORT =====");
        System.out.println("Month: " + reportDate.getMonth() + " " + reportDate.getYear());
        System.out.printf("Shower       : %.2f L%n", report.getShowerLitres());
        System.out.printf("Toilet        : %.2f L%n", report.getToiletLitres());
        System.out.printf("Appliance     : %.2f L%n", report.getApplianceLitres());
        System.out.printf("Total         : %.2f L%n", report.getTotalLitres());
        System.out.printf("Average/day   : %.2f L%n", report.getAverageLitresPerDay());
        System.out.printf("Estimated bill: RM %.2f%n", report.getEstimatedBill());
        System.out.printf("Highest usage : %s (%.1f%%)%n",
                report.getHighestUsageType(), report.getHighestUsagePercentage());
        System.out.println("Tip: " + report.getSavingTip());
    }

    public void displayNoRecordsMessage() {
        System.out.println("No water usage records found for this month.");
    }
}
