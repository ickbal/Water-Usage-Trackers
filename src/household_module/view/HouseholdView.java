package household_module.view;

import common.ConsoleFormat;
import common.ConsoleInput;
import common.ConsoleMenu;
import common.WaterConsumer;
import household_module.entity.Address;
import household_module.entity.ApartmentHousehold;
import household_module.entity.Household;
import household_module.entity.HouseholdStatistics;
import household_module.entity.LandedHousehold;
import household_module.entity.Resident;
import household_module.entity.ResidentRole;

import java.util.List;

/** Reads Household form fields and displays details, lists and reports. */
public class HouseholdView {

    public static final int TYPE_LANDED = 1;
    public static final int TYPE_APARTMENT = 2;

    public static final int UPDATE_CANCEL = 0;
    public static final int UPDATE_NAME = 1;
    public static final int UPDATE_ADDRESS = 2;
    public static final int UPDATE_PROPERTY = 3;

    private final ConsoleInput input;

    public HouseholdView(ConsoleInput input) {
        if (input == null) {
            throw new IllegalArgumentException("ConsoleInput cannot be null.");
        }
        this.input = input;
    }

    // =====================================================================================================
    // Menu
    // =====================================================================================================

    /** Prints every menu option from the enum (through the shared ConsoleMenu) and returns the one picked. */
    public HouseholdMenuOption showMenu() {
        return ConsoleMenu.choose(input, "HOUSEHOLD MANAGEMENT", HouseholdMenuOption.values());
    }

    // =====================================================================================================
    // Prompts. A "current" argument of null means "new record"; otherwise Enter keeps the current value.
    // =====================================================================================================

    public int promptHouseholdType() {
        System.out.println("  Property type:");
        System.out.println("    1. Landed house (terrace, semi-D, bungalow) with a garden or yard");
        System.out.println("    2. Apartment, condominium or flat");
        return input.readInt("  Choose type", TYPE_LANDED, TYPE_APARTMENT);
    }

    public String promptHouseholdName(String currentName) {
        return input.readTextOrKeep("  Household name (e.g. Tan Family)", Household.MAX_NAME_LENGTH, currentName);
    }

    /** Builds a new Address from the user's answers. When updating, Enter keeps each current part. */
    public Address promptAddress(Address current) {
        boolean updating = current != null;
        String street = input.readTextOrKeep("  Street", Address.MAX_STREET_LENGTH,
                updating ? current.getStreet() : null);
        String city = input.readTextOrKeep("  City", Address.MAX_CITY_LENGTH,
                updating ? current.getCity() : null);
        String postcode = input.readMatchingOrKeep("  Postcode (5 digits)", Address.POSTCODE_PATTERN,
                "Postcode must be exactly 5 digits, e.g. 47500.", updating ? current.getPostcode() : null);
        String state = input.readTextOrKeep("  State", Address.MAX_STATE_LENGTH,
                updating ? current.getState() : null);
        return new Address(street, city, postcode, state);
    }

    public double promptGardenArea(Double currentArea) {
        return input.readDoubleOrKeep("  Garden area in m2 (0 if none)", 0, LandedHousehold.MAX_GARDEN_AREA_SQM, currentArea);
    }

    public String promptUnitNumber(String currentUnit) {
        return input.readMatchingOrKeep("  Unit number (e.g. B-12-03)", ApartmentHousehold.UNIT_NUMBER_PATTERN,
                "Use letters, digits and dashes only (max 12 characters), e.g. B-12-03.", currentUnit);
    }

    public int promptFloorLevel(Integer currentFloor) {
        return input.readIntOrKeep("  Floor level (0 = ground floor)", 0, ApartmentHousehold.MAX_FLOOR_LEVEL, currentFloor);
    }

    public String promptHouseholdId(String action) {
        return input.readText("  Household ID to " + action + " (e.g. HH001)", 10);
    }

    /**
     * Asks for a new resident's details.
     *
     * @param headAllowed false when the household already has a head, so the role question is skipped
     */
    public Resident promptNewResident(boolean headAllowed) {
        String name = input.readText("  Resident name", Resident.MAX_NAME_LENGTH);
        ResidentRole role = ResidentRole.MEMBER;
        if (headAllowed && input.readYesNo("  Is " + name + " the head of household?")) {
            role = ResidentRole.HEAD;
        }
        int age;
        if (role == ResidentRole.HEAD) {
            age = input.readInt("  Age (head of household must be 18+)", Resident.ADULT_AGE, Resident.MAX_AGE);
        } else {
            age = input.readInt("  Age", Resident.MIN_AGE, Resident.MAX_AGE);
        }
        String phone = input.readOptionalMatching("  Mobile number (optional, e.g. 012-3456789, Enter to skip)",
                Resident.PHONE_PATTERN, "Mobile number must look like 012-3456789, or press Enter to skip.");
        return new Resident(name, age, phone, role);
    }

    /** Shows a numbered list of residents. Returns the chosen resident, or null if the user cancels with 0. */
    public Resident promptResidentToRemove(Household household) {
        List<Resident> residents = household.getResidents();
        System.out.println("  Residents of " + household.getHouseholdName() + ":");
        for (int i = 0; i < residents.size(); i++) {
            System.out.printf("    %d. %s%n", i + 1, residents.get(i));
        }
        System.out.println("    0. Cancel");
        int choice = input.readInt("  Resident to remove", 0, residents.size());
        return choice == 0 ? null : residents.get(choice - 1);
    }

    public int promptUpdateChoice(Household household) {
        System.out.println("  What would you like to update for " + household.getHouseholdName() + "?");
        System.out.println("    1. Household name");
        System.out.println("    2. Address");
        System.out.println("    3. Property details (" + household.getPropertyDetails() + ")");
        System.out.println("    0. Cancel");
        System.out.println("  Tip: press Enter on any field to keep the value shown in [brackets].");
        return input.readInt("  Choose", UPDATE_CANCEL, UPDATE_PROPERTY);
    }

    public String promptSearchKeyword() {
        return input.readText("  Search for (part of a name, ID, city, state or type)", 30);
    }

    public boolean confirm(String question) {
        return input.readYesNo("  " + question);
    }

    // =====================================================================================================
    // Displays
    // =====================================================================================================

    /** Table of households. Expected output: one row per household, or a short note if the list is empty. */
    public void showHouseholdTable(String title, List<Household> households) {
        System.out.println();
        ConsoleFormat.title(title);
        if (households.isEmpty()) {
            System.out.println("  No households to show.");
            return;
        }
        String format = "  %-6s %-24s %-10s %9s  %-18s %15s%n";
        System.out.printf(format, "ID", "Household", "Type", "Residents", "City", "Recommended/day");
        System.out.printf(format, ConsoleFormat.line('-', 6), ConsoleFormat.line('-', 24), ConsoleFormat.line('-', 10), ConsoleFormat.line('-', 9), ConsoleFormat.line('-', 18), ConsoleFormat.line('-', 15));
        for (Household household : households) {
            System.out.printf(format,
                    household.getHouseholdId(),
                    ConsoleFormat.fit(household.getHouseholdName(), 24),
                    household.getHouseholdType(),               // polymorphic call
                    household.getOccupantCount(),
                    ConsoleFormat.fit(household.getAddress().getCity(), 18),
                    ConsoleFormat.litres(household.calculateRecommendedDailyUsage())); // polymorphic call
        }
        System.out.println("  " + households.size() + " household(s) listed.");
    }

    /** Full profile of one household, including residents, recommendation and any linked fixtures. */
    public void showHouseholdDetails(Household household) {
        System.out.println();
        ConsoleFormat.title("HOUSEHOLD " + household.getHouseholdId());
        ConsoleFormat.field("Name", household.getHouseholdName());
        ConsoleFormat.field("Type", household.getHouseholdType() + " - " + household.getPropertyDetails());
        ConsoleFormat.field("Address", household.getAddress().toString());
        ConsoleFormat.field("Registered on", household.getRegisteredDate().toString());

        Resident contact = household.getPrimaryContact();
        ConsoleFormat.field("Primary contact", contact == null ? "none yet"
                : contact.getName() + (contact.hasPhoneNumber() ? " (" + contact.getPhoneNumber() + ")" : ""));

        List<Resident> residents = household.getResidents();
        ConsoleFormat.field("Residents", residents.isEmpty() ? "none yet" : String.valueOf(residents.size()));
        for (int i = 0; i < residents.size(); i++) {
            ConsoleFormat.indented((i + 1) + ". " + residents.get(i));
        }

        ConsoleFormat.field("Recommended / day", ConsoleFormat.litres(household.calculateRecommendedDailyUsage())
                + "  (" + household.explainRecommendedDailyUsage() + ")");
        ConsoleFormat.field("Recommended / month", ConsoleFormat.litres(household.calculateRecommendedMonthlyUsage()));

        if (!household.hasFixtures()) {
            ConsoleFormat.field("Linked fixtures", "none yet (added by the Fixture Usage module)");
            return;
        }
        ConsoleFormat.field("Linked fixtures", String.valueOf(household.getFixtures().size()));
        for (WaterConsumer fixture : household.getFixtures()) {
            ConsoleFormat.indented(String.format("- %-26s %14s", ConsoleFormat.fit(fixture.getFixtureName(), 26), ConsoleFormat.litres(fixture.calculateWaterUsage())));
        }
        ConsoleFormat.field("Actual / month", ConsoleFormat.litres(household.calculateActualMonthlyUsage()) + "  " + describeStatus(household));
    }

    /**
     * Recommended-usage report for every household, followed by totals and one tip.
     * The tip is chosen with if / else-if, based on the statistics calculated by the service.
     */
    public void showUsageReport(List<Household> households, HouseholdStatistics statistics, Household highest) {
        System.out.println();
        ConsoleFormat.title("RECOMMENDED WATER USAGE REPORT");
        System.out.printf("  Example target: %.0f L per person per day. Landed homes add %.1f L per m2 of garden per day.%n",
                Household.DAILY_TARGET_PER_PERSON_LITRES, LandedHousehold.OUTDOOR_LITRES_PER_SQM_PER_DAY);
        if (households.isEmpty()) {
            System.out.println("  No households registered yet.");
            return;
        }
        System.out.println();
        String format = "  %-6s %-20s %-10s %4s %12s %13s  %-16s%n";
        System.out.printf(format, "ID", "Household", "Type", "Res.", "Rec./month", "Actual/month", "Status");
        System.out.printf(format, ConsoleFormat.line('-', 6), ConsoleFormat.line('-', 20), ConsoleFormat.line('-', 10), ConsoleFormat.line('-', 4), ConsoleFormat.line('-', 12), ConsoleFormat.line('-', 13), ConsoleFormat.line('-', 16));
        for (Household household : households) {
            System.out.printf(format,
                    household.getHouseholdId(),
                    ConsoleFormat.fit(household.getHouseholdName(), 20),
                    household.getHouseholdType(),
                    household.getOccupantCount(),
                    ConsoleFormat.litres(household.calculateRecommendedMonthlyUsage()),
                    household.hasRecordedUsageThisMonth() ? ConsoleFormat.litres(household.calculateActualMonthlyUsage()) : "-",
                    describeStatus(household));
        }
        System.out.println("  " + ConsoleFormat.line('-', ConsoleFormat.SCREEN_WIDTH - 2));
        ConsoleFormat.field("Households", String.valueOf(statistics.getHouseholdCount()));
        ConsoleFormat.field("Total residents", String.valueOf(statistics.getTotalResidents()));
        ConsoleFormat.field("Average size", String.format("%.1f people per household", statistics.getAverageHouseholdSize()));
        ConsoleFormat.field("Recommended total", ConsoleFormat.litres(statistics.getTotalRecommendedMonthlyLitres()) + " per month");
        if (highest != null) {
            ConsoleFormat.field("Highest need", highest.getHouseholdName() + " - "
                    + ConsoleFormat.litres(highest.calculateRecommendedDailyUsage()) + " per day");
        }
        if (statistics.getHouseholdsWithUsageData() == 0) {
            ConsoleFormat.field("Above target", "no water usage recorded this month");
        } else {
            ConsoleFormat.field("Above target", statistics.getHouseholdsAboveRecommended() + " of "
                    + statistics.getHouseholdsWithUsageData() + " household(s) with fixture data");
        }

        if (statistics.getHouseholdsAboveRecommended() > 0) {
            System.out.println("  Tip: start with the biggest fixtures in those homes. A 2-minute shorter shower at");
            System.out.println("       9.5 L/min saves about 570 L per person per month.");
        } else if (statistics.getHouseholdsWithUsageData() == 0) {
            System.out.println("  Tip: record use in the Fixture Usage module to compare it with these targets.");
        } else {
            System.out.println("  Tip: every household with fixture data is within its target. Keep it up!");
        }
    }

    public void showSuccess(String message) {
        ConsoleFormat.success(message);
    }

    public void showError(String message) {
        ConsoleFormat.error(message);
    }

    public void showInfo(String message) {
        ConsoleFormat.info(message);
    }

    // =====================================================================================================
    // Helper (private: only this view needs it; shared helpers are in common.ConsoleFormat)
    // =====================================================================================================

    /** Status text for one household, chosen with if / else-if. */
    private static String describeStatus(Household household) {
        if (!household.hasRecordedUsageThisMonth()) {
            return "no usage data";
        }
        if (household.calculateRecommendedMonthlyUsage() == 0) {
            return "no target yet";
        }
        String percent = String.format("%.1f%%", household.calculateUsagePercentOfRecommended());
        return household.isAboveRecommendedUsage() ? "ABOVE (" + percent + ")" : "within (" + percent + ")";
    }
}
