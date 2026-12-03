package household_module.view;

import common.MenuOption;

/** Keeps the number and label for each Household menu choice together. */
public enum HouseholdMenuOption implements MenuOption {
    REGISTER(1, "Register a new household"),
    VIEW_ALL(2, "View all households"),
    VIEW_DETAILS(3, "View household details"),
    UPDATE(4, "Update household details"),
    DELETE(5, "Delete a household"),
    ADD_RESIDENT(6, "Add a resident"),
    REMOVE_RESIDENT(7, "Remove a resident"),
    SEARCH(8, "Search households"),
    USAGE_REPORT(9, "Recommended water usage report"),
    OOP_SHOWCASE(10, "OOP concepts showcase"),
    BACK(0, "Back to main menu");

    private final int number;
    private final String label;

    HouseholdMenuOption(int number, String label) {
        this.number = number;
        this.label = label;
    }

    @Override
    public int getNumber() {
        return number;
    }

    @Override
    public String getLabel() {
        return label;
    }
}
