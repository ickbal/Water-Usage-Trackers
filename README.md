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

## Add your module

Add your entire module folder directly under `src`. For example, the
Fixture Usage owner adds `fixture_module` so it becomes
`src/fixture_module`. Include its `entity`, `service`, `controller` and
`view` subfolders in the same commit. The `src/.gitkeep` file keeps the
starting folder visible.

Open the cloned repository folder in IntelliJ IDEA and select a project
JDK. Java package declarations follow the folder path. For example, a file
in `src/fixture_module/entity` begins with `package fixture_module.entity;`.

`src/app` is reserved for the entry point, `src/common` for shared code,
and `test` for tests.
