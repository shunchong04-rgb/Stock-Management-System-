package sms;

public class TV extends Product {
    private String screenType;
    private String resolution;
    private double displaySize; // in inches

    public TV() {
        super();
    }

    public TV(String itemNumber, String name, int quantityAvailable, double price, String screenType, String resolution, double displaySize) {
        super(itemNumber, name, price, quantityAvailable);
        this.screenType = screenType;
        this.resolution = resolution;
        this.displaySize = displaySize;
    }

    // Getters and Setters
    public String getScreenType() {
        return screenType;
    }

    public void setScreenType(String screenType) {
        this.screenType = screenType;
    }

    public String getResolution() {
        return resolution;
    }

    public void setResolution(String resolution) {
        this.resolution = resolution;
    }

    public double getDisplaySize() {
        return displaySize;
    }

    public void setDisplaySize(double displaySize) {
        this.displaySize = displaySize;
    }

    public double calculateStockValue() {
        return getInventoryValue();
    }

    @Override
    public String toString() {
        return toStringA() +
            "\nScreen type         : " + screenType +
            "\nResolution          : " + resolution +
            "\nDisplay size (\")    : " + displaySize +
            toStringB();
    }
}
