package common;

import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Reads complete lines from the shared Scanner. On edit screens, Enter keeps the current value. */
public class ConsoleInput {

    private final Scanner scanner;

    public ConsoleInput(Scanner scanner) {
        if (scanner == null) {
            throw new IllegalArgumentException("Scanner cannot be null.");
        }
        this.scanner = scanner;
    }

    /**
     * Prints "label: " and reads one full line with surrounding spaces removed. The result may be empty.
     *
     * @throws NoSuchElementException when there is no more input at all
     */
    public String readLine(String label) {
        System.out.print(label + ": ");
        if (!scanner.hasNextLine()) {
            throw new NoSuchElementException("No more input available.");
        }
        return scanner.nextLine().trim();
    }

    /** Reads a calendar month. Pressing Enter selects the computer's current month. */
    public YearMonth readMonth(String label) {
        while (true) {
            String value = readLine(label + " (YYYY-MM, Enter for current month)");
            if (value.isEmpty()) {
                return YearMonth.now();
            }
            try {
                YearMonth month = YearMonth.parse(value);
                if (month.getYear() >= 1 && month.getYear() <= 9999) {
                    return month;
                }
            } catch (DateTimeParseException e) {
                // Ask again after showing the required format.
            }
            printError("Enter a valid month in YYYY-MM format, for example 2026-11.");
        }
    }

    // ------------------------------------------------------------------ text

    /** Reads text that must not be empty and must be at most maxLength characters long. */
    public String readText(String label, int maxLength) {
        return readTextOrKeep(label, maxLength, null);
    }

    /** Same as readText, but pressing Enter keeps currentValue (when it is not null). */
    public String readTextOrKeep(String label, int maxLength, String currentValue) {
        while (true) {
            String value = readLine(withCurrent(label, currentValue));
            if (value.isEmpty() && currentValue != null) {
                return currentValue;
            }
            if (value.isEmpty()) {
                printError("This field cannot be empty.");
            } else if (value.length() > maxLength) {
                printError("Please use at most " + maxLength + " characters.");
            } else {
                return value;
            }
        }
    }

    /** Reads text that must fully match a regular expression, for example a 5-digit postcode. */
    public String readMatching(String label, String regex, String errorMessage) {
        return readMatchingOrKeep(label, regex, errorMessage, null);
    }

    /** Same as readMatching, but pressing Enter keeps currentValue (when it is not null). */
    public String readMatchingOrKeep(String label, String regex, String errorMessage, String currentValue) {
        while (true) {
            String value = readLine(withCurrent(label, currentValue));
            if (value.isEmpty() && currentValue != null) {
                return currentValue;
            }
            if (value.matches(regex)) {
                return value;
            }
            printError(errorMessage);
        }
    }

    /** For optional fields: pressing Enter returns "", anything typed must match the regular expression. */
    public String readOptionalMatching(String label, String regex, String errorMessage) {
        while (true) {
            String value = readLine(label);
            if (value.isEmpty() || value.matches(regex)) {
                return value;
            }
            printError(errorMessage);
        }
    }

    // ------------------------------------------------------------------ numbers

    /** Reads a whole number from min to max (inclusive). Letters, decimals and out-of-range numbers are rejected. */
    public int readInt(String label, int min, int max) {
        return readIntOrKeep(label, min, max, null);
    }

    /** Same as readInt, but pressing Enter keeps currentValue (when it is not null). */
    public int readIntOrKeep(String label, int min, int max, Integer currentValue) {
        while (true) {
            String text = readLine(withCurrent(label, currentValue));
            if (text.isEmpty() && currentValue != null) {
                return currentValue;
            }
            try {
                int value = Integer.parseInt(text);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // Not a whole number: fall through to the error message below and ask again.
            }
            printError("Please enter a whole number from " + min + " to " + max + ".");
        }
    }

    /** Reads a decimal number from min to max (inclusive). NaN and Infinity fail the range check. */
    public double readDouble(String label, double min, double max) {
        return readDoubleOrKeep(label, min, max, null);
    }

    /** Same as readDouble, but pressing Enter keeps currentValue (when it is not null). */
    public double readDoubleOrKeep(String label, double min, double max, Double currentValue) {
        while (true) {
            String text = readLine(withCurrent(label, currentValue));
            if (text.isEmpty() && currentValue != null) {
                return currentValue;
            }
            try {
                double value = Double.parseDouble(text);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // Not a number: fall through to the error message below and ask again.
            }
            printError("Please enter a number from " + min + " to " + max + ".");
        }
    }

    // ------------------------------------------------------------------ yes / no

    /** Reads a yes/no answer. Accepts y, yes, n or no in any letter case. */
    public boolean readYesNo(String label) {
        while (true) {
            String answer = readLine(label + " (y/n)").toLowerCase();
            if (answer.equals("y") || answer.equals("yes")) {
                return true;
            }
            if (answer.equals("n") || answer.equals("no")) {
                return false;
            }
            printError("Please answer y or n.");
        }
    }

    // ------------------------------------------------------------------ helpers

    /** Adds the current value in brackets, e.g. "City [Ipoh]", so the user knows what Enter will keep. */
    private static String withCurrent(String label, Object currentValue) {
        return currentValue == null ? label : label + " [" + currentValue + "]";
    }

    private static void printError(String message) {
        ConsoleFormat.error(message);
    }
}
