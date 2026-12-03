package household_module.service;

import common.Validator;
import common.WaterConsumer;
import household_module.entity.Address;
import household_module.entity.ApartmentHousehold;
import household_module.entity.Household;
import household_module.entity.HouseholdStatistics;
import household_module.entity.LandedHousehold;
import household_module.entity.Resident;
import household_module.exception.HouseholdNotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Manages the households registered during this session. */
public class HouseholdService implements HouseholdDirectory {

    private final List<Household> households = new ArrayList<>();
    private int nextIdNumber = 1;

    /**
     * Registers a landed house. Expected output: a stored LandedHousehold with the next ID, e.g. "HH005".
     *
     * @throws IllegalArgumentException if the name is taken or any value is invalid (nothing is stored then)
     */
    public LandedHousehold registerLandedHousehold(String name, Address address, double gardenAreaSqm) {
        ensureNameIsAvailable(name, null);
        LandedHousehold household = new LandedHousehold(peekNextId(), name, address, gardenAreaSqm);
        store(household);
        return household;
    }

    /** Registers an apartment unit. Same rules as registerLandedHousehold. */
    public ApartmentHousehold registerApartmentHousehold(String name, Address address, String unitNumber, int floorLevel) {
        ensureNameIsAvailable(name, null);
        ApartmentHousehold household = new ApartmentHousehold(peekNextId(), name, address, unitNumber, floorLevel);
        store(household);
        return household;
    }

    /**
     * Finds a household by ID. " hh001 " and "HH001" both work (spaces trimmed, upper-cased).
     *
     * @throws HouseholdNotFoundException if no household has this ID
     */
    @Override
    public Household getHouseholdById(String householdId) {
        Household household = findById(householdId);
        if (household == null) {
            throw new HouseholdNotFoundException(householdId == null ? "" : householdId.trim());
        }
        return household;
    }

    @Override
    public List<Household> getAllHouseholds() {
        // Return a copy so the caller cannot remove entries from the service's list.
        return new ArrayList<>(households);
    }

    @Override
    public boolean householdExists(String householdId) {
        return findById(householdId) != null;
    }

    public int getHouseholdCount() {
        return households.size();
    }

    public boolean isHouseholdNameAvailable(String name) {
        return findByExactName(name) == null;
    }

    /**
     * Case-insensitive search in the ID, name, city, state and type.
     * Example: "landed" lists every landed house, "selangor" lists every household in Selangor.
     * Expected output: an empty list (not null) when nothing matches.
     */
    public List<Household> searchHouseholds(String keyword) {
        String text = Validator.requireText(keyword, "Search keyword", 30).toLowerCase(Locale.ROOT);
        List<Household> matches = new ArrayList<>();
        for (Household household : households) {
            if (household.getHouseholdId().toLowerCase(Locale.ROOT).contains(text)
                    || household.getHouseholdName().toLowerCase(Locale.ROOT).contains(text)
                    || household.getAddress().getCity().toLowerCase(Locale.ROOT).contains(text)
                    || household.getAddress().getState().toLowerCase(Locale.ROOT).contains(text)
                    || household.getHouseholdType().toLowerCase(Locale.ROOT).contains(text)) {
                matches.add(household);
            }
        }
        return matches;
    }

    /**
     * Totals across all households. calculateRecommendedMonthlyUsage() is called through Household references,
     * so each object uses its own subclass formula (polymorphism).
     * Potential issue handled: with zero households the average would divide by zero, so it returns 0 instead.
     */
    @Override
    public HouseholdStatistics calculateStatistics() {
        int totalResidents = 0;
        double totalRecommendedMonthly = 0;
        int withUsageData = 0;
        int aboveRecommended = 0;
        for (Household household : households) {
            totalResidents += household.getOccupantCount();
            totalRecommendedMonthly += household.calculateRecommendedMonthlyUsage();
            if (household.hasRecordedUsageThisMonth()) {
                withUsageData++;
            }
            if (household.isAboveRecommendedUsage()) {
                aboveRecommended++;
            }
        }
        double averageSize = households.isEmpty() ? 0 : (double) totalResidents / households.size();
        return new HouseholdStatistics(households.size(), totalResidents, averageSize,
                totalRecommendedMonthly, withUsageData, aboveRecommended);
    }

    /** Household with the highest recommended daily usage, or null if none are registered. */
    public Household findHighestRecommendedUsage() {
        Household highest = null;
        for (Household household : households) {
            if (highest == null
                    || household.calculateRecommendedDailyUsage() > highest.calculateRecommendedDailyUsage()) {
                highest = household;
            }
        }
        return highest;
    }

    public void renameHousehold(String householdId, String newName) {
        Household household = getHouseholdById(householdId);
        ensureNameIsAvailable(newName, household);
        household.setHouseholdName(newName);
    }

    public void updateAddress(String householdId, Address newAddress) {
        getHouseholdById(householdId).setAddress(newAddress);
    }

    public void updateGardenArea(String householdId, double gardenAreaSqm) {
        Household household = getHouseholdById(householdId);
        if (!(household instanceof LandedHousehold)) {
            throw new IllegalArgumentException(household.getHouseholdName() + " is not a landed house, so it has no garden.");
        }
        ((LandedHousehold) household).setGardenAreaSqm(gardenAreaSqm);
    }

    public void updateApartmentDetails(String householdId, String unitNumber, int floorLevel) {
        Household household = getHouseholdById(householdId);
        if (!(household instanceof ApartmentHousehold)) {
            throw new IllegalArgumentException(household.getHouseholdName() + " is not an apartment, so it has no unit number.");
        }
        ((ApartmentHousehold) household).updateDetails(unitNumber, floorLevel);
    }

    /**
     * Removes a household. Its Address and Residents are removed with it (composition).
     * Expected output: the deleted household, so the view can confirm what was removed.
     */
    public Household deleteHousehold(String householdId) {
        Household household = getHouseholdById(householdId);
        households.remove(household);
        return household;
    }

    public void addResident(String householdId, Resident resident) {
        getHouseholdById(householdId).addResident(resident);
    }

    public void removeResident(String householdId, String residentName) {
        Household household = getHouseholdById(householdId);
        if (!household.removeResident(residentName)) {
            throw new IllegalArgumentException("No resident named '" + residentName + "' lives in " + household.getHouseholdName() + ".");
        }
    }

    @Override
    public void linkFixture(String householdId, WaterConsumer fixture) {
        getHouseholdById(householdId).addFixture(fixture);
    }

    @Override
    public boolean unlinkFixture(String householdId, WaterConsumer fixture) {
        return getHouseholdById(householdId).removeFixture(fixture);
    }

    /** Next ID in the form HH001. It is only "used up" after a household is stored successfully. */
    private String peekNextId() {
        return String.format(Locale.ROOT, "HH%03d", nextIdNumber);
    }

    /**
     * Saves the household and only then moves the counter on. If the constructor rejected the data, this line
     * is never reached, so a failed registration does not waste an ID (no gaps such as HH003 -> HH005).
     */
    private void store(Household household) {
        households.add(household);
        nextIdNumber++;
    }

    private Household findById(String householdId) {
        if (householdId == null) {
            return null;
        }
        String id = householdId.trim();
        for (Household household : households) {
            if (household.getHouseholdId().equalsIgnoreCase(id)) {
                return household;
            }
        }
        return null;
    }

    /** @param self the household being renamed (it may keep its own name), or null for a new household */
    private void ensureNameIsAvailable(String name, Household self) {
        Household existing = findByExactName(name);
        if (existing != null && !existing.equals(self)) {
            throw new IllegalArgumentException("A household named '" + existing.getHouseholdName()
                    + "' already exists (" + existing.getHouseholdId() + ").");
        }
    }

    private Household findByExactName(String name) {
        if (name == null) {
            return null;
        }
        for (Household household : households) {
            if (household.getHouseholdName().equalsIgnoreCase(name.trim())) {
                return household;
            }
        }
        return null;
    }
}
