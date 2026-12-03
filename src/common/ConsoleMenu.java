package common;

/**
 * Prints a module's menu from its enum and returns the option the user picks. Shared by every module, so each
 * view needs one line for its menu and all menus in the integrated app look and behave the same.
 *
 * <p>Usage: {@code return ConsoleMenu.choose(input, "HOUSEHOLD MANAGEMENT", HouseholdMenuOption.values());}</p>
 */
public final class ConsoleMenu {

    private ConsoleMenu() {
        // Utility class: only static methods.
    }

    /**
     * Shows the title and every option, then reads numbers until one matches an option.
     *
     * <p>{@code <T extends MenuOption>} makes this a generic method: T can be any enum that implements
     * MenuOption, and the method returns that same type, so the caller gets a HouseholdMenuOption back (not a
     * plain MenuOption) and can switch on it without a cast.</p>
     *
     * <p>Expected behaviour: letters or numbers outside the range are refused by ConsoleInput.readInt();
     * a number inside the range that has no option (a gap such as 1, 2, 5) is refused here.</p>
     */
    public static <T extends MenuOption> T choose(ConsoleInput input, String title, T[] options) {
        if (input == null || options == null || options.length == 0) {
            throw new IllegalArgumentException("A menu needs a ConsoleInput and at least one option.");
        }
        System.out.println();
        ConsoleFormat.title(title);
        int lowest = Integer.MAX_VALUE;
        int highest = Integer.MIN_VALUE;
        for (T option : options) {
            System.out.printf("  %2d. %s%n", option.getNumber(), option.getLabel());
            lowest = Math.min(lowest, option.getNumber());
            highest = Math.max(highest, option.getNumber());
        }
        while (true) {
            int choice = input.readInt("Choose an option", lowest, highest);
            for (T option : options) {
                if (option.getNumber() == choice) {
                    return option;
                }
            }
            ConsoleFormat.error("There is no option " + choice + ".");
        }
    }
}
