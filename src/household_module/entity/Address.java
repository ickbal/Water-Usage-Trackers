package household_module.entity;

import common.Validator;

/**
 * A Malaysian postal address.
 *
 * <p>Relationship: COMPOSITION with Household. Every household creates and owns its own Address object;
 * when the household is deleted, its address goes with it.</p>
 *
 * <p>Encapsulation: all fields are private. Every setter validates its value, and the constructor calls the
 * setters, so an Address object can never hold an empty street or a 4-digit postcode.</p>
 *
 * <p>Design note: when a user updates an address, the program builds a NEW Address and swaps it in
 * (Household.setAddress). The new object validates all four fields before it is attached, so a household is
 * never left with a half-updated address.</p>
 */
public class Address {

    /** Malaysian postcodes are exactly five digits, e.g. 47500. */
    public static final String POSTCODE_PATTERN = "\\d{5}";
    public static final int MAX_STREET_LENGTH = 60;
    public static final int MAX_CITY_LENGTH = 30;
    public static final int MAX_STATE_LENGTH = 30;

    private String street;
    private String city;
    private String postcode;
    private String state;

    public Address(String street, String city, String postcode, String state) {
        setStreet(street);
        setCity(city);
        setPostcode(postcode);
        setState(state);
    }

    public String getStreet() {
        return street;
    }

    public final void setStreet(String street) {
        this.street = Validator.requireText(street, "Street", MAX_STREET_LENGTH);
    }

    public String getCity() {
        return city;
    }

    public final void setCity(String city) {
        this.city = Validator.requireText(city, "City", MAX_CITY_LENGTH);
    }

    public String getPostcode() {
        return postcode;
    }

    public final void setPostcode(String postcode) {
        this.postcode = Validator.requirePattern(postcode, POSTCODE_PATTERN,
                "Postcode must be exactly 5 digits, e.g. 47500.");
    }

    public String getState() {
        return state;
    }

    public final void setState(String state) {
        this.state = Validator.requireText(state, "State", MAX_STATE_LENGTH);
    }

    /** Malaysian order: "12, Jalan SS 15/4, 47500 Subang Jaya, Selangor". */
    @Override
    public String toString() {
        return street + ", " + postcode + " " + city + ", " + state;
    }
}
