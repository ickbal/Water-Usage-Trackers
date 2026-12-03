
package entity;

public class ApplianceFixture extends WaterFixture {

    // Attributes
    private double litresPerCycle;
    private int cycleCount;

    // Constructor
    public ApplianceFixture(String name, String location,
                            double litresPerCycle, int cycleCount) {

        super(name, location);
        setLitresPerCycle(litresPerCycle);
        setCycleCount(cycleCount);
    }

    // Getter for litres per cycle
    public double getLitresPerCycle() {
        return litresPerCycle;
    }

    // Setter for litres per cycle
    public void setLitresPerCycle(double litresPerCycle) {
        if (!Double.isFinite(litresPerCycle)
                || litresPerCycle <= 0) {
            throw new IllegalArgumentException(
                    "Litres per cycle must be positive"
            );
        }
        this.litresPerCycle = litresPerCycle;
    }

    // Getter for cycle count
    public int getCycleCount() {
        return cycleCount;
    }

    // Setter for cycle count
    public void setCycleCount(int cycleCount) {
        if (cycleCount <= 0) {
            throw new IllegalArgumentException(
                    "Cycle count must be positive"
            );
        }
        this.cycleCount = cycleCount;
    }

    // Calculate appliance water consumption
    @Override
    public double calculateWaterUsage() {
        return litresPerCycle * cycleCount;
    }
}

