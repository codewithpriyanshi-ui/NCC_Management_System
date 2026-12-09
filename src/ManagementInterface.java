/**
 * Common contract implemented by all NCC management modules.
 * Demonstrates Core Java Interface and Polymorphism concepts.
 */
public interface ManagementInterface {
    /**
     * Returns the display name of the management module.
     */
    String getModuleName();

    /**
     * Displays a formatted summary of the module's current runtime records.
     */
    void displaySummary();

    /**
     * Returns the total count of primary records managed by this module.
     */
    int getTotalCount();
}
