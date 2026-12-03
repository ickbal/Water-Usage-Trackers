
package service;

import entity.WaterFixture;
import entity.WaterUsageRecord;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FixtureUsageService {

    // Store all water usage records
    private List<WaterUsageRecord> records;

    // Constructor
    public FixtureUsageService() {
        records = new ArrayList<WaterUsageRecord>();
    }

    // Add a new water usage record
    public void addUsageRecord(LocalDate date,
                               WaterFixture fixture) {

        WaterUsageRecord record =
                new WaterUsageRecord(date, fixture);

        records.add(record);
    }

    // Return all usage records
    public List<WaterUsageRecord> getUsageRecords() {
        return Collections.unmodifiableList(records);
    }

    // Calculate total water consumption
    public double calculateTotalUsage() {

        double total = 0;

        for (WaterUsageRecord record : records) {
            total += record.getLitres();
        }

        return total;
    }

    // Display all usage records
    public void displayAllRecords() {

        if (records.isEmpty()) {
            System.out.println("No water usage records found.");
            return;
        }

        for (WaterUsageRecord record : records) {
            record.displayRecord();
            System.out.println("------------------------");
        }
    }

    // Return number of records
    public int getRecordCount() {
        return records.size();
    }
}
