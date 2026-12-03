package common;

/**
 * Contract that every module's controller implements so the main menu can list it and start it.
 *
 * <p>This interface is how the six modules are integrated. app.MainMenu only knows ModuleController,
 * never the concrete controllers. Calling run() on a ModuleController reference executes the correct
 * module's code at runtime (polymorphism through an interface, also called dynamic binding).</p>
 */
public interface ModuleController {

    /** Name shown in the main menu, for example "Household Management". */
    String getModuleName();

    /** Runs the module's own menu loop and returns when the user chooses "Back". */
    void run();
}
