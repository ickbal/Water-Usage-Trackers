package household_module.controller;

import common.ModuleController;
import household_module.demo.HouseholdOopShowcase;
import household_module.entity.Address;
import household_module.entity.ApartmentHousehold;
import household_module.entity.Household;
import household_module.entity.LandedHousehold;
import household_module.entity.Resident;
import household_module.exception.HouseholdNotFoundException;
import household_module.service.HouseholdService;
import household_module.view.HouseholdMenuOption;
import household_module.view.HouseholdView;

/** Handles Household menu choices and calls the view and service. */
public class HouseholdController implements ModuleController {

    private final HouseholdService service;
    private final HouseholdView view;

    public HouseholdController(HouseholdService service, HouseholdView view) {
        if (service == null || view == null) {
            throw new IllegalArgumentException("Service and view are required.");
        }
        this.service = service;
        this.view = view;
    }

    @Override
    public String getModuleName() {
        return "Household Management";
    }

    /** Menu loop. Expected behaviour: repeats until the user picks 0 (Back). */
    @Override
    public void run() {
        HouseholdMenuOption option;
        do {
            option = view.showMenu();
            try {
                handle(option);
            } catch (HouseholdNotFoundException | IllegalArgumentException e) {
                view.showError(e.getMessage());
            }
        } while (option != HouseholdMenuOption.BACK);
    }

    private void handle(HouseholdMenuOption option) {
        switch (option) {
            case REGISTER:
                registerHousehold();
                break;
            case VIEW_ALL:
                view.showHouseholdTable("ALL HOUSEHOLDS", service.getAllHouseholds());
                break;
            case VIEW_DETAILS:
                view.showHouseholdDetails(service.getHouseholdById(view.promptHouseholdId("view")));
                break;
            case UPDATE:
                updateHousehold();
                break;
            case DELETE:
                deleteHousehold();
                break;
            case ADD_RESIDENT:
                addResident(service.getHouseholdById(view.promptHouseholdId("add a resident to")));
                break;
            case REMOVE_RESIDENT:
                removeResident();
                break;
            case SEARCH:
                searchHouseholds();
                break;
            case USAGE_REPORT:
                view.showUsageReport(service.getAllHouseholds(), service.calculateStatistics(),
                        service.findHighestRecommendedUsage());
                break;
            case OOP_SHOWCASE:
                new HouseholdOopShowcase().run();
                break;
            case BACK:
                view.showInfo("Returning to the main menu...");
                break;
            default:
                view.showError("Unknown option.");
        }
    }

    // =====================================================================================================
    // Use cases
    // =====================================================================================================

    /** Register: type -> name (checked for duplicates straight away) -> address -> type-specific details. */
    private void registerHousehold() {
        int type = view.promptHouseholdType();
        String name = view.promptHouseholdName(null);
        while (!service.isHouseholdNameAvailable(name)) {
            view.showError("A household named '" + name + "' already exists. Please choose another name.");
            name = view.promptHouseholdName(null);
        }
        Address address = view.promptAddress(null);

        Household household;
        if (type == HouseholdView.TYPE_LANDED) {
            household = service.registerLandedHousehold(name, address, view.promptGardenArea(null));
        } else {
            String unitNumber = view.promptUnitNumber(null);
            int floorLevel = view.promptFloorLevel(null);
            household = service.registerApartmentHousehold(name, address, unitNumber, floorLevel);
        }
        view.showSuccess("Registered " + household.getHouseholdName() + " as " + household.getHouseholdId() + ".");

        while (view.confirm("Add a resident to " + household.getHouseholdName() + " now?")) {
            try {
                addResident(household);
            } catch (IllegalArgumentException e) {
                view.showError(e.getMessage()); // e.g. duplicate name: stay in the loop so the user can retry
            }
        }
    }

    private void addResident(Household household) {
        boolean headAllowed = household.getHeadOfHousehold() == null;
        if (!headAllowed) {
            view.showInfo("Head of household is " + household.getHeadOfHousehold().getName()
                    + ", so this resident is added as a member.");
        }
        Resident resident = view.promptNewResident(headAllowed);
        service.addResident(household.getHouseholdId(), resident);
        view.showSuccess(resident.getName() + " added. " + household.getHouseholdName() + " now has "
                + household.getOccupantCount() + " resident(s).");
    }

    private void updateHousehold() {
        Household household = service.getHouseholdById(view.promptHouseholdId("update"));
        String id = household.getHouseholdId();
        int choice = view.promptUpdateChoice(household);
        if (choice == HouseholdView.UPDATE_NAME) {
            service.renameHousehold(id, view.promptHouseholdName(household.getHouseholdName()));
        } else if (choice == HouseholdView.UPDATE_ADDRESS) {
            service.updateAddress(id, view.promptAddress(household.getAddress()));
        } else if (choice == HouseholdView.UPDATE_PROPERTY) {
            updatePropertyDetails(household);
        } else {
            view.showInfo("Update cancelled.");
            return;
        }
        view.showSuccess(id + " updated.");
        view.showHouseholdDetails(household);
    }

    /**
     * The only place that needs to know the exact subclass, because a garden area and a unit number are
     * different questions. All calculations elsewhere use polymorphism instead of instanceof.
     */
    private void updatePropertyDetails(Household household) {
        String id = household.getHouseholdId();
        if (household instanceof LandedHousehold) {
            LandedHousehold landed = (LandedHousehold) household;
            service.updateGardenArea(id, view.promptGardenArea(landed.getGardenAreaSqm()));
        } else if (household instanceof ApartmentHousehold) {
            ApartmentHousehold apartment = (ApartmentHousehold) household;
            String unitNumber = view.promptUnitNumber(apartment.getUnitNumber());
            int floorLevel = view.promptFloorLevel(apartment.getFloorLevel());
            service.updateApartmentDetails(id, unitNumber, floorLevel);
        }
    }

    private void deleteHousehold() {
        Household household = service.getHouseholdById(view.promptHouseholdId("delete"));
        String question = "Delete " + household.getHouseholdId() + " " + household.getHouseholdName()
                + " with its residents, fixtures and usage records? This cannot be undone.";
        if (view.confirm(question)) {
            Household deleted = service.deleteHousehold(household.getHouseholdId());
            view.showSuccess("Deleted " + deleted.getHouseholdId() + " " + deleted.getHouseholdName() + ".");
        } else {
            view.showInfo("Delete cancelled.");
        }
    }

    private void removeResident() {
        Household household = service.getHouseholdById(view.promptHouseholdId("remove a resident from"));
        if (household.getOccupantCount() == 0) {
            view.showInfo(household.getHouseholdName() + " has no residents yet.");
            return;
        }
        Resident resident = view.promptResidentToRemove(household);
        if (resident == null) {
            view.showInfo("Nothing removed.");
            return;
        }
        service.removeResident(household.getHouseholdId(), resident.getName());
        view.showSuccess(resident.getName() + " removed from " + household.getHouseholdName() + ".");
    }

    private void searchHouseholds() {
        String keyword = view.promptSearchKeyword();
        view.showHouseholdTable("SEARCH RESULTS FOR '" + keyword + "'", service.searchHouseholds(keyword));
    }
}
