# Water Usage Trackers

Java console group assignment. The source layout follows the lecturer's
Student Management System example. Each module has four packages:

- `entity` for the data classes
- `service` for rules and operations
- `controller` for menu choices and coordination
- `view` for prompts and output

| Module | Source folder |
| --- | --- |
| Household | `src/household_module` |
| Household Fixture Usage | `src/fixture_module` |
| Water-Saving Goal-Setting | `src/goal_module` |
| Analytics and Reporting Engine | `src/analytics_module` |
| Alert and Notification Simulation | `src/alert_module` |
| Tariff and Billing Configuration | `src/billing_module` |

`src/app` is for the entry point and main menu, `src/common` is for code
shared by modules, and `test` is for tests. Empty folders have a
`.gitkeep` file so they appear in GitHub.

In IntelliJ IDEA, open the repository folder and select a project JDK.
Java files go under the matching package path. For example, a file in
`src/household_module/entity` begins with
`package household_module.entity;`.
