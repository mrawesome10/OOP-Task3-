// Food.java
package restaurant;

public class Food extends MenuItem {

    private boolean isVegetarian;

    // Constructor
    public Food(String name, double price, boolean isVegetarian) {
        super(name, price);
        this.isVegetarian = isVegetarian;
    }

    // Getter
    public boolean isVegetarian() {
        return isVegetarian;
    }

    // Setter
    public void setVegetarian(boolean vegetarian) {
        isVegetarian = vegetarian;
    }

    // Method Overriding
    @Override
    public double calculateTotalPrice() {
        return getPrice() * 1.15;
    }
}