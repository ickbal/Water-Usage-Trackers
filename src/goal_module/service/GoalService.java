package Goal_Module.service;
import Goal_Module.entity.Goal;
import java.util.List;
import java.util.ArrayList;

// Store multiple Goal class object and create methods to manage Goal
// Including methods: add, search, list all, update, remove
public class GoalService {

    // Private attribute for encapsulation
    private ArrayList<Goal> goals; // Stores WaterSavingGoal object

    // Constructor
    public GoalService() {
        goals = new ArrayList<>();
    }

    // Add new goal
    public void addGoal(Goal goal) {
        // Check if a goal object is empty, if empty do not add it
        if (goal == null) {
            throw new IllegalArgumentException("Goal cannot be null.");
        }

        // Prevents duplicate goal ID
        if (findGoal(goal.getGoalID()) != null) {
            throw new IllegalArgumentException("Goal ID already exists.");
        }

        goals.add(goal);
    }

    // Get all goals
    public List<Goal> getAllGoals() {

        return new ArrayList<>(goals);
    }

    // Search goal
    public Goal findGoal(int goalID) {

        // Search method using goalId, return null if goal not found
        for (Goal goal : goals) {

            if (goal.getGoalID() == goalID) {
                return goal;
            }
        }

        return null;
    }

    // Update Goal
    public boolean updateGoal(int goalID, double newOriginUsage, double newReduction) {
        // Update by finding the corresponding goalId
        Goal goal = findGoal(goalID);

        // Return FALSE if goal ID does not match any existing goals
        if (goal == null) {
            return false;
        }

        // Validate both values before changing the goal
        if (!Double.isFinite(newOriginUsage) || newOriginUsage <= 0 || !Double.isFinite(newReduction) || newReduction < 0 || newReduction > 100) {
            throw new IllegalArgumentException("Invalid goal values");
        }

        goal.setBaselineUsage(newOriginUsage);
        goal.setReductionPercentage(newReduction);

        // Return TRUE if goal is found and successfully updated
        return true;
    }

    // Remove goal
    public boolean removeGoal(int goalId) {
        Goal goal = findGoal(goalId);

        // Check if goal ID exists, return FALSE if not
        if (goal == null) {
            return false;
        }

        goals.remove(goal);
        // Return TRUE if goal is found and successfully removed
        return true;
    }

}
