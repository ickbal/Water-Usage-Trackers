
import entity.WaterFixture;
import entity.ShowerFixture;
import entity.ToiletFixture;
import entity.ApplianceFixture;

import service.FixtureUsageService;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        // Create the service
        FixtureUsageService service =
                new FixtureUsageService();

        // Set test date
        LocalDate today = LocalDate.of(2026, 11, 12);

        // Create fixture objects
        WaterFixture shower = new ShowerFixture(
                "Bathroom Shower", "Bathroom", 10.0, 8.0
        );

        WaterFixture toilet = new ToiletFixture(
                "Bathroom Toilet", "Bathroom", 6.0, 5
        );

        WaterFixture washingMachine = new ApplianceFixture(
                "Washing Machine", "Laundry Room", 60.0, 3
        );

        // Add water usage records
        service.addUsageRecord(today, shower);
        service.addUsageRecord(today, toilet);
        service.addUsageRecord(today, washingMachine);

        // Display all records
        System.out.println("===== WATER USAGE TRACKER =====");
        service.displayAllRecords();

        // Display summary
        System.out.println("Total Records: "
                + service.getRecordCount());

        System.out.println("Total Water Usage: "
                + service.calculateTotalUsage() + " L");
    }
}
