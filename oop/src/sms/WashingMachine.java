package sms;

/**
 * WashingMachine is a subclass of the Product class as an extension.
 * It contains additional fields for cycle types and drum capacity.
 */
public class WashingMachine extends Product {
    private String cycleTypes;
    private double drumCapacity; // in kg

    // Default constructor
    public WashingMachine() {
        super();
    }

    /**
     * Parameterized constructor that accepts values for all instance variables.
     */
    public WashingMachine(String itemNumber, String name, int quantityAvailable, double price, String cycleTypes, double drumCapacity) {
        super(itemNumber, name, price, quantityAvailable);
        this.cycleTypes = cycleTypes;
        this.drumCapacity = drumCapacity;
    }

    // Getters and Setters
    public String getCycleTypes() {
        return cycleTypes;
    }

    public void setCycleTypes(String cycleTypes) {
        this.cycleTypes = cycleTypes;
    }

    public double getDrumCapacity() {
        return drumCapacity;
    }

    public void setDrumCapacity(double drumCapacity) {
        this.drumCapacity = drumCapacity;
    }

    /**
     * Re-calculate inventory value.
     */
    public double calculateStockValue() {
        return getInventoryValue();
    }

    @Override
    public String toString() {
        return toStringA() +
            "\nCycle types         : " + cycleTypes +
            "\nDrum capacity (kg)  : " + drumCapacity +
            toStringB();
    }
}
