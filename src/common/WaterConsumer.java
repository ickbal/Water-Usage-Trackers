package common;

/** Lets a household read a fixture name and its recorded litres for the current month. */
public interface WaterConsumer {

    /** Display name of the fixture, for example "Master Bath Shower". */
    String getFixtureName();

    /** Litres of water used in the current month. Must never be negative. */
    double calculateWaterUsage();
}
