package household_module.entity;

import common.Validator;

/**
 * A person who lives in a household.
 *
 * <p>Relationship: COMPOSITION with Household. Residents are added to one household and are removed with it.
 * The number of residents drives the household's recommended water usage (occupants x national target).</p>
 *
 * <p>Design decision: name and role are final (set once in the constructor, no setters). The Household uses
 * them to enforce its rules (no two residents with the same name, only one head of household). If they could
 * be changed later, those rules could be broken without the Household knowing. Age and phone number can
 * change, so they have validated setters.</p>
 */
public class Resident {

    public static final int MIN_AGE = 0;
    public static final int MAX_AGE = 120;
    public static final int ADULT_AGE = 18;
    public static final int MAX_NAME_LENGTH = 30;
    /** Malaysian mobile number: "01", one digit, an optional dash, then 7 or 8 digits (012-3456789). */
    public static final String PHONE_PATTERN = "01\\d-?\\d{7,8}";

    private final String name;
    private final ResidentRole role;
    private int age;
    private String phoneNumber; // optional: "" means not given

    public Resident(String name, int age, String phoneNumber, ResidentRole role) {
        this.name = Validator.requireText(name, "Resident name", MAX_NAME_LENGTH);
        if (role == null) {
            throw new IllegalArgumentException("Resident role cannot be empty.");
        }
        this.role = role; // assigned before setAge, because setAge checks the role
        setAge(age);
        setPhoneNumber(phoneNumber);
    }

    public String getName() {
        return name;
    }

    public ResidentRole getRole() {
        return role;
    }

    public int getAge() {
        return age;
    }

    /** Age must be 0-120, and a head of household must be an adult (18 or older). */
    public final void setAge(int age) {
        Validator.requireRange(age, MIN_AGE, MAX_AGE, "Age");
        if (role == ResidentRole.HEAD && age < ADULT_AGE) {
            throw new IllegalArgumentException("The head of household must be at least " + ADULT_AGE + " years old.");
        }
        this.age = age;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    /** Optional field: null or blank clears it; anything else must be a Malaysian mobile number. */
    public final void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            this.phoneNumber = "";
        } else {
            this.phoneNumber = Validator.requirePattern(phoneNumber, PHONE_PATTERN,
                    "Mobile number must look like 012-3456789.");
        }
    }

    public boolean hasPhoneNumber() {
        return !phoneNumber.isEmpty();
    }

    public boolean isAdult() {
        return age >= ADULT_AGE;
    }

    @Override
    public String toString() {
        return name + " (" + age + ", " + role.getLabel() + (hasPhoneNumber() ? ", " + phoneNumber : "") + ")";
    }
}
