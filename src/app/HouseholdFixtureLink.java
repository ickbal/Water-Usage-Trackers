package app;

import common.WaterConsumer;
import entity.WaterFixture;
import entity.WaterUsageRecord;
import household_module.entity.Household;
import household_module.service.HouseholdService;
import service.FixtureUsageService;

import java.time.YearMonth;

/** Lets Household display the same fixture records used by Analytics. */
final class HouseholdFixtureLink implements WaterConsumer {
    private final FixtureUsageService records;
    private final WaterFixture fixture;

    private HouseholdFixtureLink(FixtureUsageService records, WaterFixture fixture) {
        this.records = records;
        this.fixture = fixture;
    }

    static void link(HouseholdService households, Household household,
                     FixtureUsageService records, WaterFixture fixture) {
        for (WaterConsumer linked : household.getFixtures()) {
            if (linked instanceof HouseholdFixtureLink
                    && ((HouseholdFixtureLink) linked).matches(fixture)) {
                return;
            }
        }
        households.linkFixture(household.getHouseholdId(), new HouseholdFixtureLink(records, fixture));
    }

    @Override
    public String getFixtureName() {
        return fixture.getName();
    }

    @Override
    public double calculateWaterUsage() {
        YearMonth month = YearMonth.now();
        double total = 0;
        for (WaterUsageRecord record : records.getUsageRecords()) {
            if (YearMonth.from(record.getDate()).equals(month) && matches(record.getFixture())) {
                total += record.getLitres();
            }
        }
        return total;
    }

    private boolean matches(WaterFixture other) {
        return fixture.getClass() == other.getClass()
                && fixture.getName().equalsIgnoreCase(other.getName())
                && fixture.getLocation().equalsIgnoreCase(other.getLocation());
    }
}
