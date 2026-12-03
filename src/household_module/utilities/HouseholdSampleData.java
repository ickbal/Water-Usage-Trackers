package household_module.utilities;

import household_module.entity.Address;
import household_module.entity.Household;
import household_module.entity.Resident;
import household_module.entity.ResidentRole;
import household_module.service.HouseholdService;

/**
 * Loads four realistic Malaysian households so the program can be demonstrated without typing everything
 * live. The data goes through the normal service methods, so it obeys every validation rule.
 *
 * <p>Expected result: HH001-HH004 exist, with 12 residents in total. New households start at HH005.</p>
 */
public final class HouseholdSampleData {

    private HouseholdSampleData() {
        // Utility class: not meant to be instantiated.
    }

    public static void loadInto(HouseholdService service) {
        Household tan = service.registerLandedHousehold("Tan Family",
                new Address("12, Jalan SS 15/4", "Subang Jaya", "47500", "Selangor"), 50.0);
        service.addResident(tan.getHouseholdId(), new Resident("Tan Wei Ming", 45, "012-3456789", ResidentRole.HEAD));
        service.addResident(tan.getHouseholdId(), new Resident("Lee Mei Ling", 43, "016-2345678", ResidentRole.MEMBER));
        service.addResident(tan.getHouseholdId(), new Resident("Tan Jia Hui", 15, "", ResidentRole.MEMBER));
        service.addResident(tan.getHouseholdId(), new Resident("Tan Jun Hao", 11, "", ResidentRole.MEMBER));

        Household lim = service.registerApartmentHousehold("Lim Residence",
                new Address("Residensi Vista, Jalan Kiara 3", "Kuala Lumpur", "50480", "W.P. Kuala Lumpur"), "B-12-03", 12);
        service.addResident(lim.getHouseholdId(), new Resident("Lim Kok Wah", 32, "019-8765432", ResidentRole.HEAD));
        service.addResident(lim.getHouseholdId(), new Resident("Chong Siew Lan", 30, "", ResidentRole.MEMBER));

        Household rajan = service.registerLandedHousehold("Rajan Household",
                new Address("8, Jalan Mawar 2, Taman Bukit Indah", "Johor Bahru", "81200", "Johor"), 120.0);
        service.addResident(rajan.getHouseholdId(), new Resident("Rajan Subramaniam", 52, "013-4567890", ResidentRole.HEAD));
        service.addResident(rajan.getHouseholdId(), new Resident("Kavitha Rajan", 48, "", ResidentRole.MEMBER));
        service.addResident(rajan.getHouseholdId(), new Resident("Arun Rajan", 20, "017-3456789", ResidentRole.MEMBER));
        service.addResident(rajan.getHouseholdId(), new Resident("Meena Rajan", 76, "", ResidentRole.MEMBER));
        service.addResident(rajan.getHouseholdId(), new Resident("Priya Rajan", 9, "", ResidentRole.MEMBER));

        Household aisyah = service.registerApartmentHousehold("Nur Aisyah",
                new Address("Pangsapuri Seri Kenanga, Jalan PJS 2", "Petaling Jaya", "46000", "Selangor"), "A-5-10", 5);
        service.addResident(aisyah.getHouseholdId(), new Resident("Nur Aisyah Binti Ahmad", 27, "011-23456789", ResidentRole.HEAD));
    }
}
