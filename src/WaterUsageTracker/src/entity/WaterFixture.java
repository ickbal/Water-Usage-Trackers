package entity;

public abstract class WaterFixture {

    private String name;
    private String location;

    public WaterFixture(String name, String location) {
        setName(name);
        setLocation(location);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Fixture name cannot be empty"
            );
        }
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Location cannot be empty"
            );
        }
        this.location = location;
    }

    public abstract double calculateWaterUsage();
}