package common;

/**
 * Implemented by every module's menu enum (HouseholdMenuOption, FixtureMenuOption, ...), so ConsoleMenu can
 * print any module's menu and read the user's choice with the same code.
 */
public interface MenuOption {

    /** Number the user types, e.g. 1. Use 0 for "Back". */
    int getNumber();

    /** Text shown in the menu, e.g. "Register a new household". */
    String getLabel();
}
