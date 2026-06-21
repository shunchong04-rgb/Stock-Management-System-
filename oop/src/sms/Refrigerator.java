package sms;

/**
 * Refrigerator is a subclass of the Product class.
 * It contains additional fields for door design, color, and capacity.
 */
public class Refrigerator extends Product {
    private String doorDesign;
    private String color;
    private double capacity; // in Litres

    // Default constructor
    public Refrigerator() {
        super();
    }

    /**
     * Parameterized constructor that accepts values for all instance variables.
     */
    public Refrigerator(String itemNumber, String name, int quantityAvailable, double price, String doorDesign, String color, double capacity) {
        super(itemNumber, name, price, quantityAvailable);
        this.doorDesign = doorDesign;
        this.color = color;
        this.capacity = capacity;
    }

    // Getters and Setters
    public String getDoorDesign() {
        return doorDesign;
    }

    public void setDoorDesign(String doorDesign) {
        this.doorDesign = doorDesign;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getCapacity() {
        return capacity;
    }

    public void setCapacity(double capacity) {
        this.capacity = capacity;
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
            "\nDoor design         : " + doorDesign +
            "\nColor               : " + color +
            "\nCapacity (L)        : " + capacity +
            toStringB();
    }
}
