package common;

/** Checks values before they are stored by a service or entity. */
public final class Validator {

    private Validator() {
        // Utility class: only static methods, so creating objects of it is blocked.
    }

    /**
     * Checks that text is present and not too long.
     *
     * @return the text with leading and trailing spaces removed
     */
    public static String requireText(String value, String fieldName, int maxLength) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        String trimmed = value.trim();
        if (trimmed.length() > maxLength) {
            throw new IllegalArgumentException(fieldName + " cannot be longer than " + maxLength + " characters.");
        }
        return trimmed;
    }

    /**
     * Checks that text fully matches a regular expression (for example a 5-digit postcode).
     *
     * @return the text with leading and trailing spaces removed
     */
    public static String requirePattern(String value, String regex, String errorMessage) {
        if (value == null || !value.trim().matches(regex)) {
            throw new IllegalArgumentException(errorMessage);
        }
        return value.trim();
    }

    /** Checks that a whole number is between min and max (inclusive). */
    public static int requireRange(int value, int min, int max, String fieldName) {
        if (value < min || value > max) {
            throw new IllegalArgumentException(fieldName + " must be between " + min + " and " + max + ".");
        }
        return value;
    }

    /** Checks that a decimal number is between min and max (inclusive). NaN is always rejected. */
    public static double requireRange(double value, double min, double max, String fieldName) {
        if (Double.isNaN(value) || value < min || value > max) {
            throw new IllegalArgumentException(fieldName + " must be between " + min + " and " + max + ".");
        }
        return value;
    }
}
