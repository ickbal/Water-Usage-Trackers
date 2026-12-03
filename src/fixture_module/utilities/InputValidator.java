
package utilities;

public class InputValidator {

    public static boolean isPositiveDouble(double value) {
        return Double.isFinite(value) && value > 0;
    }

    public static boolean isPositiveInteger(int value) {
        return value > 0;
    }

    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }
}
