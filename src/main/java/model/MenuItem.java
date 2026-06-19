package model;

/**
 * IMPLEMENTASI ABSTRACT CLASS
 * MenuItem bertindak sebagai master data menu kuliner yang tidak dapat diinstansiasi secara langsung.
 */
public abstract class MenuItem {
    private int id;
    private String name;
    private double price;
    private String category;
    private String image;

    public MenuItem() {}

    public MenuItem(int id, String name, double price, String category, String image) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.image = image;
    }

    // Encapsulation
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    // Abstract Method: Harus diimplementasikan oleh subclass (Polymorphism)
    public abstract String getCategory();
}
