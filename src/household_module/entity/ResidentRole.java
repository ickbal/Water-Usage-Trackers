package household_module.entity;

/**
 * The role a resident has in the household.
 *
 * <p>An enum is used instead of a String so that only valid roles can exist (a typo such as "haed" cannot
 * compile), and each role carries its own display label.</p>
 */
public enum ResidentRole {
    HEAD("Head of household"),
    MEMBER("Member");

    private final String label;

    ResidentRole(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
