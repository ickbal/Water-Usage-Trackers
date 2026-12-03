package household_module.entity;

import common.Validator;

/**
 * A landed house (terrace, semi-detached or bungalow) with its own garden.
 *
 * <p>Inheritance: a LandedHousehold IS-A Household. It inherits the ID, name, address, residents and fixtures,
 * and adds one field of its own: the garden area.</p>
 *
 * <p>Polymorphism: it overrides calculateRecommendedDailyUsage() to add an outdoor allowance for the garden,
 * because watering a garden is a large part of water use in landed homes.</p>
 */
public class LandedHousehold extends Household {

    /**
     * Outdoor watering allowance in litres per square metre of garden per day.
     * University extension services advise about 1 inch (25.4 mm) of water per week for a healthy lawn
     * (NDSU Extension, 2021). 25.4 mm spread over 1 m2 is 25.4 litres, and 25.4 / 7 days = about 3.6 L.
     * Malaysia's heavy rainfall usually supplies much of this, so the figure is an upper allowance.
     */
    public static final double OUTDOOR_LITRES_PER_SQM_PER_DAY = 3.6;
    public static final double MAX_GARDEN_AREA_SQM = 5000.0;

    private double gardenAreaSqm;

    public LandedHousehold(String householdId, String householdName, Address address, double gardenAreaSqm) {
        super(householdId, householdName, address); // the parent class sets and validates the shared fields
        setGardenAreaSqm(gardenAreaSqm);
    }

    public double getGardenAreaSqm() {
        return gardenAreaSqm;
    }

    /** 0 is allowed (a house with a paved yard); negative or unrealistic areas are rejected. */
    public final void setGardenAreaSqm(double gardenAreaSqm) {
        this.gardenAreaSqm = Validator.requireRange(gardenAreaSqm, 0.0, MAX_GARDEN_AREA_SQM, "Garden area (m2)");
    }

    /** Garden area x 3.6 L. Example: 50 m2 -> 180.0 L per day. */
    public double calculateOutdoorDailyUsage() {
        return gardenAreaSqm * OUTDOOR_LITRES_PER_SQM_PER_DAY;
    }

    /** Indoor need (residents x 160 L) plus the garden allowance. Example: 4 residents, 50 m2 -> 820.0 L. */
    @Override
    public double calculateRecommendedDailyUsage() {
        return calculateIndoorDailyUsage() + calculateOutdoorDailyUsage();
    }

    /** Reuses the parent's text with super, then adds the garden part: "4 residents x 160 L + 50.0 m2 x 3.6 L". */
    @Override
    public String explainRecommendedDailyUsage() {
        return super.explainRecommendedDailyUsage()
                + String.format(" + %.1f m2 x %.1f L", gardenAreaSqm, OUTDOOR_LITRES_PER_SQM_PER_DAY);
    }

    @Override
    public String getHouseholdType() {
        return "Landed";
    }

    @Override
    public String getPropertyDetails() {
        return String.format("Landed house, garden %.1f m2", gardenAreaSqm);
    }
}
