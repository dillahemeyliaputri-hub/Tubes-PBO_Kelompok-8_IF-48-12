package model;

/**
 * IMPLEMENTASI POLYMORPHISM & INHERITANCE
 * Subclass Food mengoverride method getCategory().
 */
public class Food extends MenuItem {
    
    public Food() {
        super();
    }

    public Food(int id, String name, double price, String image) {
        super(id, name, price, "FOOD", image);
    }

    @Override
    public String getCategory() {
        return "Makanan";
    }
}
