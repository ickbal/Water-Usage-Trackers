
package view;

import entity.WaterUsageRecord;
import java.util.List;

public class FixtureUsageView {

    // Display main menu
    public void displayMenu() {
        System.out.println("\n===== FIXTURE USAGE TRACKER =====");
        System.out.println("1. Record Shower Usage");
        System.out.println("2. Record Toilet Usage");
        System.out.println("3. Record Appliance Usage");
        System.out.println("4. View Usage Records");
        System.out.println("5. View Total Water Usage");
        System.out.println("0. Exit");
    }

    // Display all water usage records
    public void displayRecords(List<WaterUsageRecord> records) {

        System.out.println("\n===== WATER USAGE RECORDS =====");

        if (records.isEmpty()) {
            System.out.println("No water usage records found.");
            return;
        }

        for (WaterUsageRecord record : records) {
            System.out.println("Date: " + record.getDate());
            System.out.println("Fixture: "
                    + record.getFixture().getName());
            System.out.println("Location: "
                    + record.getFixture().getLocation());
            System.out.printf("Water Used: %.2f L%n",
                    record.getLitres());
            System.out.println("------------------------");
        }

        System.out.println("Total Records: " + records.size());
    }

    // Display total water consumption
    public void displayTotalUsage(double total) {
        System.out.println("\n===== TOTAL WATER USAGE =====");
        System.out.printf("Total Water Usage: %.2f L%n", total);
    }

    // Display success message
    public void displaySuccess(String message) {
        System.out.println("Success: " + message);
    }

    // Display error message
    public void displayError(String message) {
        System.out.println("Error: " + message);
    }

    // Display exit message
    public void displayExitMessage() {
        System.out.println("Thank you for using Water Usage Tracker!");
    }
}
