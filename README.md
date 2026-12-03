# Water Usage Trackers

A Java 8 console application for recording household water usage. The group
modules keep their original files and package declarations. The combined app
starts at `src/app/WaterTrackerApp.java`.

## Run in IntelliJ

1. Open the repository folder in IntelliJ IDEA.
2. Choose a JDK 8 or newer under **File → Project Structure → Project**.
3. Open `src/app/WaterTrackerApp.java` and run its `main` method.

The IntelliJ source roots select the active module folders used by the
combined app.

## Run from a macOS or Linux terminal

From the repository folder:

```sh
bash build.sh --run
```

To build an executable JAR, run `bash build.sh`. It creates
`out/WaterUsageTrackers.jar`. The build uses an installed JDK and needs
no external Java libraries.

## Try the menus

1. Choose **Household** and register a home. Note its ID, such as `HH001`.
2. In **Fixture Usage**, select that household ID and enter a dated shower,
   toilet or appliance record.
3. In **Analytics and Reports**, select the same ID and month to see the
   total, daily average and estimated bill. For the current month, Household
   also shows the linked fixture usage.
4. Use **Water-Saving Goals** to set a goal and enter actual usage, as in the
   supplied Goals module. Use **Alert Simulation** to compare recorded monthly
   usage with the limits you enter.

The application starts with an empty session. Entries and goals are kept
in memory until you exit.
