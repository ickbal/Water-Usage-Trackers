
package entity;

import java.time.LocalDate;

public class WaterUsageRecord {

    // Attributes
    private LocalDate date;
    private WaterFixture fixture;
    private double litres;

    // Constructor
    public WaterUsageRecord(LocalDate date,
                            WaterFixture fixture) {

        setDate(date);
        setFixture(fixture);
        setLitres(fixture.calculateWaterUsage());
    }

    // Getter for date
    public LocalDate getDate() {
        return date;
    }

    // Setter for date
    public void setDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException(
                    "Date cannot be null"
            );
        }
        this.date = date;
    }

    // Getter for fixture
    public WaterFixture getFixture() {
        return fixture;
    }

    // Setter for fixture
    public void setFixture(WaterFixture fixture) {
        if (fixture == null) {
            throw new IllegalArgumentException(
                    "Fixture cannot be null"
            );
        }
        this.fixture = fixture;
    }

    // Getter for litres
    public double getLitres() {
        return litres;
    }

    // Setter for litres
    public void setLitres(double litres) {
        if (!Double.isFinite(litres) || litres < 0) {
            throw new IllegalArgumentException(
                    "Water usage cannot be negative or invalid"
            );
        }
        this.litres = litres;
    }

    // Display usage record
    public void displayRecord() {
        System.out.println("Date: " + date);
        System.out.println("Fixture: " + fixture.getName());
        System.out.println("Location: " + fixture.getLocation());
        System.out.println("Water Used: " + litres + " L");
    }
}
