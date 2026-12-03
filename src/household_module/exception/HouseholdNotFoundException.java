package household_module.exception;

/** Raised when a household ID does not match a saved profile. */
public class HouseholdNotFoundException extends RuntimeException {

    /** Exceptions are Serializable in Java; this version number silences the compiler's "serial" warning. */
    private static final long serialVersionUID = 1L;

    private final String householdId;

    public HouseholdNotFoundException(String householdId) {
        super("No household found with ID '" + householdId + "'.");
        this.householdId = householdId;
    }

    public String getHouseholdId() {
        return householdId;
    }
}
