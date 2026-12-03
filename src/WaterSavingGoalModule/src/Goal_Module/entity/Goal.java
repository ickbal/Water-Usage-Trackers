package Goal_Module.entity;

// This class is created to store information about ONE goal and calculate the target water consumption
public class Goal {

    // Private attribute for encapsulation
    private int goalID; // Unique identifier number for each goal
    private int householdID; // Identifies which household is the target of the goal. ID should be accessed from household module
    private double baselineUsage; // Original monthly water usage. When WaterUsage class is done, get the water usage from that class instead of user input
    private double reductionPercentage; // Percentage of water the target household is aiming to save

    // Constructor for initializing new goal
    public Goal(int goalID, int householdID, double baselineUsage, double reductionPercentage) {
        // Validator for goalID and householdID
        if (goalID <= 0 || householdID <= 0) {
            throw new IllegalArgumentException("IDs must be positive number");
        }

        this.goalID = goalID;
        this.householdID = householdID;

        setBaselineUsage(baselineUsage);// Using function for validation
        setReductionPercentage(reductionPercentage);// Using function for validation
    }
    // goalID getter
    public int getGoalID() {
        return goalID;
    }


    // householdID getter
    public int getHouseholdID() {
        return householdID;
    }


    // baselineUsage getter and setter
    // Getter
    public double getBaselineUsage() {
        return baselineUsage;
    }

    // Setter
    // THIS SETTER SHOULD BE CHANGED TO GET WATER USAGE FROM OTHER CLASS INSTEAD WHEN IT IS DONE
    public void setBaselineUsage(double baselineUsage) {
        // Validator
        // Checks if number is NaN, infinite OR negative
        // NaN stands for Not-a-Number
        if (!Double.isFinite(baselineUsage) || baselineUsage <= 0) {
            //if TRUE, return an error
            throw new IllegalArgumentException("Original water usage must be a positive number");
        }

        this.baselineUsage = baselineUsage;
    }


    // reductionPercentage getter and setter
    // Getter
    public double getReductionPercentage() {
        return reductionPercentage;
    }

    // Setter
    public void setReductionPercentage(double reductionPercentage) {
        // Validator+
        // Checks if number is NaN, infinite OR not within range of 0 - 100
        if (!Double.isFinite(reductionPercentage) || reductionPercentage < 0 || reductionPercentage > 100) {
            //if TRUE, return an error
            throw new IllegalArgumentException("Reduction percentage must be between 0 and 100");
        }

        this.reductionPercentage = reductionPercentage;
    }

    // Method
    // Calculates the final saving target based on the value user entered
    public double calculateTargetUsage() {
        return baselineUsage * (1 - reductionPercentage / 100);
    }

    // targetUsage getter
    public double getTargetUsage() {
        return calculateTargetUsage();
    }

}
