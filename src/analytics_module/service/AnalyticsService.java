package analytics_module.service;

import analytics_module.entity.UsageReport;
import fixture_module.entity.ApplianceFixture;
import fixture_module.entity.ShowerFixture;
import fixture_module.entity.ToiletFixture;
import fixture_module.entity.WaterUsageRecord;

import java.time.LocalDate;
import java.util.List;

public class AnalyticsService {

    private static final double RATE_PER_CUBIC_METRE = 2.00;

    public UsageReport createMonthlyReport(List<WaterUsageRecord> records,
                                           LocalDate reportDate) {
        if (records == null || reportDate == null) {
            throw new IllegalArgumentException("Report information cannot be null.");
        }

        double showerLitres = 0;
        double toiletLitres = 0;
        double applianceLitres = 0;

        for (WaterUsageRecord record : records) {
            if (record.getDate().getMonthValue() == reportDate.getMonthValue()
                    && record.getDate().getYear() == reportDate.getYear()) {

                if (record.getFixture() instanceof ShowerFixture) {
                    showerLitres += record.getLitres();
                } else if (record.getFixture() instanceof ToiletFixture) {
                    toiletLitres += record.getLitres();
                } else if (record.getFixture() instanceof ApplianceFixture) {
                    applianceLitres += record.getLitres();
                }
            }
        }

        double totalLitres = showerLitres + toiletLitres + applianceLitres;
        double averageLitresPerDay = totalLitres / reportDate.lengthOfMonth();
        double estimatedBill = totalLitres / 1000.0 * RATE_PER_CUBIC_METRE;

        String highestUsageType = "No usage recorded";
        double highestUsage = 0;

        if (showerLitres > highestUsage) {
            highestUsage = showerLitres;
            highestUsageType = "Shower";
        }
        if (toiletLitres > highestUsage) {
            highestUsage = toiletLitres;
            highestUsageType = "Toilet";
        }
        if (applianceLitres > highestUsage) {
            highestUsage = applianceLitres;
            highestUsageType = "Appliance";
        }

        double highestUsagePercentage = 0;
        if (totalLitres > 0) {
            highestUsagePercentage = highestUsage / totalLitres * 100;
        }

        String savingTip = getSavingTip(highestUsageType);

        return new UsageReport(showerLitres, toiletLitres, applianceLitres,
                totalLitres, averageLitresPerDay, estimatedBill,
                highestUsageType, highestUsagePercentage, savingTip);
    }

    private String getSavingTip(String highestUsageType) {
        if (highestUsageType.equals("Shower")) {
            return "Try taking shorter showers.";
        } else if (highestUsageType.equals("Toilet")) {
            return "Check for toilet leaks and avoid unnecessary flushing.";
        } else if (highestUsageType.equals("Appliance")) {
            return "Run appliances with full loads when possible.";
        }
        return "Record water use to get a saving tip.";
    }
}
