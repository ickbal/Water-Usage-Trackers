
package entity;

public class ShowerFixture extends WaterFixture {

    // Attributes
    private double flowRate;
    private double minutes;

    // Constructor
    public ShowerFixture(String name, String location,
                         double flowRate, double minutes) {

        super(name, location);
        setFlowRate(flowRate);
        setMinutes(minutes);
    }

    // Getter for flow rate
    public double getFlowRate() {
        return flowRate;
    }

    // Setter for flow rate
    public void setFlowRate(double flowRate) {
        if (!Double.isFinite(flowRate) || flowRate <= 0) {
            throw new IllegalArgumentException(
                    "Flow rate must be positive"
            );
        }
        this.flowRate = flowRate;
    }

    // Getter for minutes
    public double getMinutes() {
        return minutes;
    }

    // Setter for minutes
    public void setMinutes(double minutes) {
        if (!Double.isFinite(minutes) || minutes <= 0) {
            throw new IllegalArgumentException(
                    "Minutes must be positive"
            );
        }
        this.minutes = minutes;
    }

    // Calculate water consumption
    @Override
    public double calculateWaterUsage() {
        return flowRate * minutes;
    }
}
