package household_module.entity;

/**
 * A read-only snapshot of figures about all registered households, produced by HouseholdService.
 *
 * <p>All fields are final and there are no setters: once calculated, the numbers cannot be changed by the
 * view or by another module. The Analytics and Reporting module can reuse this object.</p>
 */
public class HouseholdStatistics {

    private final int householdCount;
    private final int totalResidents;
    private final double averageHouseholdSize;
    private final double totalRecommendedMonthlyLitres;
    private final int householdsWithUsageData;
    private final int householdsAboveRecommended;

    public HouseholdStatistics(int householdCount, int totalResidents, double averageHouseholdSize,
                               double totalRecommendedMonthlyLitres, int householdsWithUsageData,
                               int householdsAboveRecommended) {
        this.householdCount = householdCount;
        this.totalResidents = totalResidents;
        this.averageHouseholdSize = averageHouseholdSize;
        this.totalRecommendedMonthlyLitres = totalRecommendedMonthlyLitres;
        this.householdsWithUsageData = householdsWithUsageData;
        this.householdsAboveRecommended = householdsAboveRecommended;
    }

    public int getHouseholdCount() {
        return householdCount;
    }

    public int getTotalResidents() {
        return totalResidents;
    }

    public double getAverageHouseholdSize() {
        return averageHouseholdSize;
    }

    public double getTotalRecommendedMonthlyLitres() {
        return totalRecommendedMonthlyLitres;
    }

    /** Households that have at least one fixture linked, so actual usage can be compared. */
    public int getHouseholdsWithUsageData() {
        return householdsWithUsageData;
    }

    public int getHouseholdsAboveRecommended() {
        return householdsAboveRecommended;
    }
}
