package model;

/**
 * REPRESENTASI DETAIL BARANG BELANJA
 */
public class OrderItem {
    private MenuItem item;
    private int quantity;

    public OrderItem() {}

    public OrderItem(MenuItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    public MenuItem getItem() {
        return item;
    }

    public void setItem(MenuItem item) {
        this.item = item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Method hitung subtotal barang
    public double getSubtotal() {
        if (item != null) {
            return item.getPrice() * quantity;
        }
        return 0;
    }
}
