// Drink.java
package restaurant;

public class Drink extends MenuItem {

    private boolean isHot;

    // Constructor
    public Drink(String name, double price, boolean isHot) {
        super(name, price);
        this.isHot = isHot;
    }

    // Getter
    public boolean isHot() {
        return isHot;
    }

    // Setter
    public void setHot(boolean hot) {
        isHot = hot;
    }

    // Method Overriding
    @Override
    public double calculateTotalPrice() {
        return getPrice() * 1.10;
    }
}