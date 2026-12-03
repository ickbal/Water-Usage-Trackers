package household_module.demo;

import common.ConsoleFormat;
import common.WaterConsumer;
import household_module.entity.Address;
import household_module.entity.ApartmentHousehold;
import household_module.entity.Household;
import household_module.entity.LandedHousehold;
import household_module.entity.Resident;
import household_module.entity.ResidentRole;

/**
 * Guided demonstration of each OOP concept in the Household module, for the presentation and Q&A.
 *
 * <p>It works on temporary objects only, so the registered households are not changed. Each section prints
 * the Java statement being run and what happened, which lets the lecturer see the concept in the output.</p>
 *
 * <p>The fixture figures are the same as the "Monthly Water Report" sample in the assignment brief:
 * shower 2,280 L, toilet 1,620 L, washing machine 960 L, total 4,860 L.</p>
 */
public class HouseholdOopShowcase {

    public void run() {
        System.out.println();
        System.out.println("============== OOP CONCEPTS SHOWCASE: HOUSEHOLD MODULE ==============");
        System.out.println("  (temporary demo objects; your registered households are not changed)");

        // ---------------------------------------------------------------- 1. abstraction + inheritance
        heading(1, "Abstraction and inheritance");
        System.out.println("  Household is abstract, so `new Household(...)` does not compile.");
        Household landed = new LandedHousehold("DEMO1", "Demo Landed Family",
                new Address("1, Jalan Demo 1", "Shah Alam", "40000", "Selangor"), 40.0);
        Household apartment = new ApartmentHousehold("DEMO2", "Demo Apartment",
                new Address("Blok C, Jalan Demo 2", "Shah Alam", "40100", "Selangor"), "C-3-07", 3);
        result("Household landed = new LandedHousehold(...)", "object type: " + landed.getClass().getSimpleName());
        result("Household apartment = new ApartmentHousehold(...)", "object type: " + apartment.getClass().getSimpleName());
        System.out.println("  Both use getHouseholdId(), getAddress() and addResident(), written once in Household.");

        // ---------------------------------------------------------------- 2. encapsulation
        heading(2, "Encapsulation: private fields, getters and validated setters");
        landed.setHouseholdName("Demo Family Renamed");
        result("landed.setHouseholdName(\"Demo Family Renamed\")", "getHouseholdName() = " + landed.getHouseholdName());
        rejected("landed.setHouseholdName(\"\")", () -> landed.setHouseholdName(""));
        rejected("new Address(..., \"4750\", ...)", () -> new Address("1, Jalan Demo", "Shah Alam", "4750", "Selangor"));
        rejected("new Resident(\"Adam\", 12, \"\", HEAD)", () -> new Resident("Adam", 12, "", ResidentRole.HEAD));
        rejected("((LandedHousehold) landed).setGardenAreaSqm(-5)", () -> ((LandedHousehold) landed).setGardenAreaSqm(-5));
        rejected("landed.getResidents().add(...)",
                () -> landed.getResidents().add(new Resident("Outsider", 30, "", ResidentRole.MEMBER)));

        // ---------------------------------------------------------------- 3. polymorphism
        heading(3, "Polymorphism: one method call, a different formula for each subclass");
        landed.addResident(new Resident("Demo Father", 42, "", ResidentRole.HEAD));
        landed.addResident(new Resident("Demo Mother", 40, "", ResidentRole.MEMBER));
        landed.addResident(new Resident("Demo Son", 12, "", ResidentRole.MEMBER));
        landed.addResident(new Resident("Demo Daughter", 9, "", ResidentRole.MEMBER));
        apartment.addResident(new Resident("Demo Tenant", 29, "", ResidentRole.HEAD));
        apartment.addResident(new Resident("Demo Housemate", 27, "", ResidentRole.MEMBER));

        Household[] households = {landed, apartment};
        for (Household household : households) { // the loop variable is a Household (parent) reference
            System.out.printf("    %-9s -> calculateRecommendedDailyUsage() = %9s   [%s]%n",
                    household.getHouseholdType(),
                    ConsoleFormat.litres(household.calculateRecommendedDailyUsage()),
                    household.explainRecommendedDailyUsage());
        }
        System.out.println("  Java chooses the overridden version from the real object at runtime (dynamic binding).");

        // ---------------------------------------------------------------- 4. associations + interface
        heading(4, "Associations: composition (Address, Resident) and aggregation (fixtures)");
        System.out.println("  Composition: each household creates and owns its Address and Residents.");
        System.out.println("  Aggregation: fixtures are created outside (by the Fixture Usage module) and only linked.");
        System.out.println("  The anonymous classes below stand in for that module's ShowerFixture, ToiletFixture, ...");
        apartment.addFixture(demoFixture("Shower (9.5 L/min x 8 min x 30 days)", 9.5 * 8 * 30));
        apartment.addFixture(demoFixture("Toilet (6 L x 9 flushes x 30 days)", 6.0 * 9 * 30));
        apartment.addFixture(demoFixture("Washing machine (80 L x 12 cycles)", 80.0 * 12));
        for (WaterConsumer fixture : apartment.getFixtures()) {
            System.out.printf("    %-40s %11s%n", fixture.getFixtureName(), ConsoleFormat.litres(fixture.calculateWaterUsage()));
        }
        System.out.printf("    %-40s %11s%n", "calculateActualMonthlyUsage()", ConsoleFormat.litres(apartment.calculateActualMonthlyUsage()));
        System.out.printf("    %-40s %11s%n", "calculateRecommendedMonthlyUsage()", ConsoleFormat.litres(apartment.calculateRecommendedMonthlyUsage()));
        System.out.printf("    Result: %.1f%% of the recommendation, so isAboveRecommendedUsage() = %b%n",
                apartment.calculateUsagePercentOfRecommended(), apartment.isAboveRecommendedUsage());

        // ---------------------------------------------------------------- 5. overloading + equals
        heading(5, "Method overloading and equals()");
        System.out.println("  Validator.requireRange(int ...) and requireRange(double ...) share one name;");
        System.out.println("  the compiler picks one from the argument types (compile-time polymorphism).");
        Household sameId = new ApartmentHousehold("DEMO2", "Different Name",
                new Address("Blok C, Jalan Demo 2", "Shah Alam", "40100", "Selangor"), "C-3-07", 3);
        result("apartment.equals(another object with ID DEMO2)", String.valueOf(apartment.equals(sameId)));
        System.out.println("  equals() compares household IDs, so two objects for the same household are equal.");
        System.out.println("=====================================================================");
    }

    /**
     * Creates a WaterConsumer with an ANONYMOUS CLASS: a class with no name, written and instantiated in one
     * expression. In the integrated app, real fixture classes from the Fixture Usage module are used instead.
     */
    private static WaterConsumer demoFixture(final String name, final double monthlyLitres) {
        return new WaterConsumer() {
            @Override
            public String getFixtureName() {
                return name;
            }

            @Override
            public double calculateWaterUsage() {
                return monthlyLitres;
            }
        };
    }

    private static void heading(int number, String title) {
        System.out.println();
        System.out.println("  [" + number + "] " + title);
    }

    private static void result(String statement, String outcome) {
        System.out.printf("    %-52s -> %s%n", statement, outcome);
    }

    /** Runs an action that SHOULD fail and prints the validation message, proving bad data is refused. */
    private static void rejected(String statement, Runnable action) {
        try {
            action.run();
            result(statement, "accepted (unexpected!)");
        } catch (UnsupportedOperationException e) {
            result(statement, "refused: the list is read-only");
        } catch (IllegalArgumentException e) {
            result(statement, "refused: " + e.getMessage());
        }
    }
}
