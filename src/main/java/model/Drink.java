package model;

/**
 * IMPLEMENTASI POLYMORPHISM & INHERITANCE
 * Subclass Drink mengoverride method getCategory().
 */
public class Drink extends MenuItem {

    public Drink() {
        super();
    }

    public Drink(int id, String name, double price, String image) {
        super(id, name, price, "DRINK", image);
    }

    @Override
    public String getCategory() {
        return "Minuman";
    }
}
