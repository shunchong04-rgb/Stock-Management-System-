package sms;

public abstract class Product {
    private String item_number;
    private String product_name;
    private double product_price;
    private int quantity_available;
    private boolean product_status;

    public Product() {
        product_status = true;
    }

    public Product(String item_number, String product_name, double product_price, int quantity_available) {
        this.item_number = item_number;
        this.product_name = product_name;
        this.product_price = product_price;
        this.quantity_available = quantity_available;
        product_status = true;
    }

    public String getitem_number() {
        return item_number;
    }

    public void setitem_number(String item_number) {
        this.item_number = item_number;
    }

    public String getproduct_name() {
        return product_name;
    }

    public void setproduct_name(String product_name) {
        this.product_name = product_name;
    }

    public double getproduct_price() {
        return product_price;
    }

    public void setproduct_price(double product_price) {
        this.product_price = product_price;
    }

    public int getquantity_available() {
        return quantity_available;
    }

    public void setquantity_available(int quantity_available) {
        this.quantity_available = quantity_available;
    }

    public boolean getproduct_status() {
        return product_status;
    }

    public void setproduct_status(boolean product_status) {
        this.product_status = product_status;
    }

    public double getInventoryValue() {
        return product_price * quantity_available;
    }

    public void add_quantity_available(int amount) {
        if (!product_status)
            System.out.println("Unable to add, it is a discontinued product line");
        else
            quantity_available += amount;
    }

    public void deduct_quantity_available(int amount) {
        if (!product_status)
            System.out.println("Unable to deduct, it is a discontinued product line");
        else if (quantity_available < amount)
            System.out.println("Unable to deduct, the product is not enough");
        else
            quantity_available -= amount; // Fixed to -= as friend's code had a typo +=
    }

    protected String toStringA() {
        return "Item number         : " + item_number + "\nProduct name        : " + product_name;
    }

    protected String toStringB() {
        return "\nQuantity available  : " + quantity_available + "\nPrice (RM)          : " + product_price +
                "\nInventory value (RM): " + getInventoryValue() + "\nProduct status      : " + (product_status ? "Active" : "Discontinued");
    }

    @Override
    public String toString() {
        return toStringA() + toStringB();
    }
}
