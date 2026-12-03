package household_module.service;

import common.WaterConsumer;
import household_module.entity.Household;
import household_module.entity.HouseholdStatistics;

import java.util.List;

/** Household lookup and fixture links used by the other modules. */
public interface HouseholdDirectory {

    /** @throws household_module.exception.HouseholdNotFoundException if the ID does not exist */
    Household getHouseholdById(String householdId);

    List<Household> getAllHouseholds();

    boolean householdExists(String householdId);

    /** Read-only totals across all households (count, residents, average size, households above target). */
    HouseholdStatistics calculateStatistics();

    /** Links a fixture (anything that implements WaterConsumer) to a household. */
    void linkFixture(String householdId, WaterConsumer fixture);

    /** Returns false if that fixture was not linked to the household. */
    boolean unlinkFixture(String householdId, WaterConsumer fixture);
}
