package household_module.entity;

import common.Validator;

import java.util.Locale;

/**
 * A unit in an apartment, condominium or flat.
 *
 * <p>Inheritance: an ApartmentHousehold IS-A Household. It adds the unit number and floor level.</p>
 *
 * <p>Polymorphism: it overrides calculateRecommendedDailyUsage() with a different rule from LandedHousehold.
 * An apartment has no private garden (shared landscaping is paid through the building's maintenance fee),
 * so only the indoor need is recommended.</p>
 */
public class ApartmentHousehold extends Household {

    /** Letters, digits and dashes only, 1 to 12 characters, e.g. "B-12-03". */
    public static final String UNIT_NUMBER_PATTERN = "[A-Za-z0-9-]{1,12}";
    public static final int MAX_FLOOR_LEVEL = 100;

    private String unitNumber;
    private int floorLevel;

    public ApartmentHousehold(String householdId, String householdName, Address address,
                              String unitNumber, int floorLevel) {
        super(householdId, householdName, address);
        updateDetails(unitNumber, floorLevel);
    }

    public String getUnitNumber() {
        return unitNumber;
    }

    /** Stored in upper case so "b-12-03" and "B-12-03" are treated as the same unit. */
    public final void setUnitNumber(String unitNumber) {
        this.unitNumber = validateUnitNumber(unitNumber);
    }

    public int getFloorLevel() {
        return floorLevel;
    }

    /** 0 means the ground floor. */
    public final void setFloorLevel(int floorLevel) {
        this.floorLevel = validateFloorLevel(floorLevel);
    }

    /** Validate the whole update before changing the saved unit or floor. */
    public final void updateDetails(String unitNumber, int floorLevel) {
        String checkedUnit = validateUnitNumber(unitNumber);
        int checkedFloor = validateFloorLevel(floorLevel);
        this.unitNumber = checkedUnit;
        this.floorLevel = checkedFloor;
    }

    private static String validateUnitNumber(String unitNumber) {
        return Validator.requirePattern(unitNumber, UNIT_NUMBER_PATTERN,
                "Unit number may only use letters, digits and dashes (max 12), e.g. B-12-03.").toUpperCase(Locale.ROOT);
    }

    private static int validateFloorLevel(int floorLevel) {
        return Validator.requireRange(floorLevel, 0, MAX_FLOOR_LEVEL, "Floor level");
    }

    /** Indoor need only: residents x 160 L. Example: 2 residents -> 320.0 L per day. */
    @Override
    public double calculateRecommendedDailyUsage() {
        return calculateIndoorDailyUsage();
    }

    @Override
    public String getHouseholdType() {
        return "Apartment";
    }

    @Override
    public String getPropertyDetails() {
        return "Unit " + unitNumber + ", floor " + floorLevel;
    }
}
