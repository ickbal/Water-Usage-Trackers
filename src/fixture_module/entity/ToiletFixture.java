
package entity;

public class ToiletFixture extends WaterFixture {

    // Attributes
    private double litresPerFlush;
    private int flushCount;

    // Constructor
    public ToiletFixture(String name, String location,
                         double litresPerFlush, int flushCount) {

        super(name, location);
        setLitresPerFlush(litresPerFlush);
        setFlushCount(flushCount);
    }

    // Getter for litres per flush
    public double getLitresPerFlush() {
        return litresPerFlush;
    }

    // Setter for litres per flush
    public void setLitresPerFlush(double litresPerFlush) {
        if (!Double.isFinite(litresPerFlush)
                || litresPerFlush <= 0) {
            throw new IllegalArgumentException(
                    "Litres per flush must be positive"
            );
        }
        this.litresPerFlush = litresPerFlush;
    }

    // Getter for flush count
    public int getFlushCount() {
        return flushCount;
    }

    // Setter for flush count
    public void setFlushCount(int flushCount) {
        if (flushCount <= 0) {
            throw new IllegalArgumentException(
                    "Flush count must be positive"
            );
        }
        this.flushCount = flushCount;
    }

    // Calculate toilet water consumption
    @Override
    public double calculateWaterUsage() {
        return litresPerFlush * flushCount;
    }
}
