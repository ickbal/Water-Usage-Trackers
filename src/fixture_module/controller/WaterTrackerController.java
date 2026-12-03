
package controller;

import entity.WaterFixture;
import entity.ShowerFixture;
import entity.ToiletFixture;
import entity.ApplianceFixture;

import service.FixtureUsageService;
import utilities.InputHelper;
import view.FixtureUsageView;

import java.time.LocalDate;

public class WaterTrackerController {

    private final FixtureUsageService service;
    private final FixtureUsageView view;

    // Constructor
    public WaterTrackerController(FixtureUsageService service) {
        this.service = service;
        this.view = new FixtureUsageView();
    }

    // Start application
    public void start() {

        int choice;

        do {
            view.displayMenu();

            choice = InputHelper.readInt("Enter your choice: ");

            try {
                switch (choice) {

                    case 1:
                        recordShowerUsage();
                        break;

                    case 2:
                        recordToiletUsage();
                        break;

                    case 3:
                        recordApplianceUsage();
                        break;

                    case 4:
                        view.displayRecords(
                                service.getUsageRecords()
                        );
                        break;

                    case 5:
                        view.displayTotalUsage(
                                service.calculateTotalUsage()
                        );
                        break;

                    case 0:
                        view.displayExitMessage();
                        break;

                    default:
                        view.displayError("Invalid choice.");
                }

            } catch (IllegalArgumentException e) {
                view.displayError(e.getMessage());
            }

        } while (choice != 0);
    }

    // Record shower usage
    private void recordShowerUsage() {

        String name = InputHelper.readString(
                "Enter shower name: ");

        String location = InputHelper.readString(
                "Enter location: ");

        double flowRate = InputHelper.readDouble(
                "Enter flow rate (L/min): ");

        double minutes = InputHelper.readDouble(
                "Enter shower duration (minutes): ");

        WaterFixture shower = new ShowerFixture(
                name, location, flowRate, minutes
        );

        service.addUsageRecord(LocalDate.now(), shower);

        view.displaySuccess("Shower usage recorded.");
    }

    // Record toilet usage
    private void recordToiletUsage() {

        String name = InputHelper.readString(
                "Enter toilet name: ");

        String location = InputHelper.readString(
                "Enter location: ");

        double litresPerFlush = InputHelper.readDouble(
                "Enter litres per flush: ");

        int flushCount = InputHelper.readInt(
                "Enter number of flushes: ");

        WaterFixture toilet = new ToiletFixture(
                name, location, litresPerFlush, flushCount
        );

        service.addUsageRecord(LocalDate.now(), toilet);

        view.displaySuccess("Toilet usage recorded.");
    }

    // Record appliance usage
    private void recordApplianceUsage() {

        String name = InputHelper.readString(
                "Enter appliance name: ");

        String location = InputHelper.readString(
                "Enter location: ");

        double litresPerCycle = InputHelper.readDouble(
                "Enter litres per cycle: ");

        int cycleCount = InputHelper.readInt(
                "Enter number of cycles: ");

        WaterFixture appliance = new ApplianceFixture(
                name, location, litresPerCycle, cycleCount
        );

        service.addUsageRecord(LocalDate.now(), appliance);

        view.displaySuccess("Appliance usage recorded.");
    }
}
