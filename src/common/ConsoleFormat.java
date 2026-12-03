package common;

/** Formats headings, messages, numbers and tables for the console views. */
public final class ConsoleFormat {

    /** Width of title lines. Wide tables should fit in this many characters. */
    public static final int SCREEN_WIDTH = 90;
    /** Width of the label column used by field(). */
    public static final int LABEL_WIDTH = 20;

    private ConsoleFormat() {
        // Utility class: only static methods.
    }

    /** A title between two lines of '=' characters. */
    public static void title(String text) {
        System.out.println(line('=', SCREEN_WIDTH));
        System.out.println("  " + text);
        System.out.println(line('=', SCREEN_WIDTH));
    }

    /** "  Label               : value" with the labels lined up. */
    public static void field(String label, String value) {
        System.out.printf("  %-" + LABEL_WIDTH + "s: %s%n", label, value);
    }

    /** Text lined up under the values of field(), for lists that belong to a field. */
    public static void indented(String text) {
        System.out.printf("  %-" + LABEL_WIDTH + "s  %s%n", "", text);
    }

    public static void success(String message) {
        System.out.println("  [OK] " + message);
    }

    public static void error(String message) {
        System.out.println("  [!] " + message);
    }

    public static void info(String message) {
        System.out.println("  " + message);
    }

    /** 24600.0 -> "24,600.0 L" */
    public static String litres(double value) {
        return String.format("%,.1f L", value);
    }

    /** Cuts long text so table columns stay aligned: "Very Long Household Name" -> "Very Long Househo...". */
    public static String fit(String text, int width) {
        return text.length() <= width ? text : text.substring(0, width - 3) + "...";
    }

    /** Java 8 has no String.repeat(), so this builds a line such as "-----" with a loop. */
    public static String line(char symbol, int length) {
        StringBuilder builder = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            builder.append(symbol);
        }
        return builder.toString();
    }
}
