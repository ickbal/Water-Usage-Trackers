package app;

import Goal_Module.controller.GoalController;
import Goal_Module.service.GoalService;
import Goal_Module.view.GoalView;
import alert_module.controller.AlertController;
import alert_module.entity.WaterUsageAlert;
import analytics_module.entity.UsageReport;
import analytics_module.service.AnalyticsService;
import analytics_module.view.AnalyticsView;
import common.ConsoleInput;
import entity.ApplianceFixture;
import entity.ShowerFixture;
import entity.ToiletFixture;
import entity.WaterFixture;
import household_module.controller.HouseholdController;
import household_module.entity.Household;
import household_module.exception.HouseholdNotFoundException;
import household_module.service.HouseholdService;
import household_module.view.HouseholdView;
import service.FixtureUsageService;
import view.FixtureUsageView;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Starts the group modules with one menu and one keyboard reader. */
public final class WaterTrackerApp {
    private final HouseholdService households = new HouseholdService();
    private final Map<String, FixtureUsageService> usageByHousehold = new HashMap<>();
    private final FixtureUsageView fixtureView = new FixtureUsageView();
    private final AnalyticsService analytics = new AnalyticsService();
    private final AnalyticsView reports = new AnalyticsView();
    private final AlertController alerts = new AlertController();
    private final ConsoleInput input;
    private final HouseholdController householdMenu;
    private final GoalController goalMenu;

    private WaterTrackerApp(Scanner scanner) {
        input = new ConsoleInput(scanner);
        householdMenu = new HouseholdController(households, new HouseholdView(input));
        goalMenu = new GoalController(new GoalService(), new GoalView(scanner));
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new WaterTrackerApp(scanner).run();
        } catch (NoSuchElementException e) {
            System.out.println("\nInput ended. Closing Water Usage Tracker.");
        }
    }

    private void run() {
        while (true) {
            System.out.println("\n===== WATER USAGE TRACKER =====");
            System.out.println("1. Household");
            System.out.println("2. Fixture Usage");
            System.out.println("3. Water-Saving Goals");
            System.out.println("4. Analytics and Reports");
            System.out.println("5. Alert Simulation");
            System.out.println("0. Exit");

            try {
                switch (input.readInt("Choose a module", 0, 5)) {
                    case 1: householdMenu.run(); break;
                    case 2: fixtureMenu(); break;
                    case 3: goalMenu.run(); break;
                    case 4: showReport(); break;
                    case 5: checkAlerts(); break;
                    case 0: return;
                    default: break;
                }
            } catch (HouseholdNotFoundException | IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void fixtureMenu() {
        while (true) {
            System.out.println("\n1. Record usage\n2. List usage records\n0. Back");
            int choice = input.readInt("Choose an option", 0, 2);
            if (choice == 0) {
                return;
            }
            try {
                Household household = readHousehold();
                FixtureUsageService records = recordsFor(household);
                if (choice == 1) {
                    LocalDate date = readUsageDate();
                    WaterFixture fixture = readFixture();
                    records.addUsageRecord(date, fixture);
                    HouseholdFixtureLink.link(households, household, records, fixture);
                    System.out.printf("Recorded %.2f L for %s.%n", fixture.calculateWaterUsage(), household.getHouseholdId());
                } else {
                    fixtureView.displayRecords(records.getUsageRecords());
                }
            } catch (HouseholdNotFoundException | IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private Household readHousehold() {
        if (households.getHouseholdCount() == 0) {
            throw new IllegalArgumentException("Register a household in menu option 1 first.");
        }
        String id = input.readText("Household ID (e.g. HH001)", 10);
        return households.getHouseholdById(id);
    }

    private FixtureUsageService recordsFor(Household household) {
        String id = household.getHouseholdId();
        FixtureUsageService records = usageByHousehold.get(id);
        if (records == null) {
            records = new FixtureUsageService();
            usageByHousehold.put(id, records);
        }
        return records;
    }

    private LocalDate readUsageDate() {
        while (true) {
            String date = input.readLine("Usage date (YYYY-MM-DD, Enter for today)");
            if (date.isEmpty()) {
                return LocalDate.now();
            }
            try {
                return LocalDate.parse(date);
            } catch (DateTimeParseException e) {
                System.out.println("Enter a valid date in YYYY-MM-DD format.");
            }
        }
    }

    private WaterFixture readFixture() {
        System.out.println("1. Shower\n2. Toilet\n3. Appliance");
        int type = input.readInt("Fixture type", 1, 3);
        String name = input.readText("Fixture name", 40);
        String location = input.readText("Location", 40);
        switch (type) {
            case 1:
                return new ShowerFixture(name, location,
                        input.readDouble("Litres per minute", 0.01, 10000),
                        input.readDouble("Minutes", 0, 100000));
            case 2:
                return new ToiletFixture(name, location,
                        input.readDouble("Litres per flush", 0.01, 10000),
                        input.readInt("Flushes", 0, 100000));
            default:
                return new ApplianceFixture(name, location,
                        input.readDouble("Litres per cycle", 0.01, 10000),
                        input.readInt("Cycles", 0, 100000));
        }
    }

    private void showReport() {
        Household household = readHousehold();
        LocalDate month = input.readMonth("Report month").atDay(1);
        UsageReport report = analytics.createMonthlyReport(recordsFor(household).getUsageRecords(), month);
        System.out.println("Household: " + household.getHouseholdId() + " - " + household.getHouseholdName());
        reports.displayMonthlyReport(report, month);
    }

    private void checkAlerts() {
        Household household = readHousehold();
        YearMonth month = input.readMonth("Usage month");
        double total = analytics.createMonthlyReport(
                recordsFor(household).getUsageRecords(), month.atDay(1)).getTotalLitres();
        double limit = input.readDouble("Water usage limit (L)", 0.01, 1_000_000_000);
        double goal = input.readDouble("Water-saving target (L)", 0.01, 1_000_000_000);
        System.out.printf("Recorded usage for %s: %.2f L%n", household.getHouseholdId(), total);
        alerts.checkAlerts(new WaterUsageAlert(total, limit, goal));
    }
}
