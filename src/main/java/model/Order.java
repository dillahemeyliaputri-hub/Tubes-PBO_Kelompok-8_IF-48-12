package model;

import java.util.ArrayList;
import java.util.List;

/**
 * REPRESENTASI KELOMPOK KERANJANG BELANJA PELANGGAN
 */
public class Order {
    private int id;
    private List<OrderItem> items;

    public Order() {
        this.items = new ArrayList<>();
    }

    public Order(int id) {
        this.id = id;
        this.items = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    // Mengelola ITEM keranjang belanja
    public void addItem(MenuItem item, int quantity) {
        // Cek jika item sudah ada, tinggal tambahkan quantity
        for (OrderItem oi : items) {
            if (oi.getItem().getId() == item.getId()) {
                oi.setQuantity(oi.getQuantity() + quantity);
                return;
            }
        }
        items.add(new OrderItem(item, quantity));
    }

    public void removeItem(int menuItemId) {
        items.removeIf(oi -> oi.getItem().getId() == menuItemId);
    }

    public double getSubtotal() {
        double subtotal = 0;
        for (OrderItem oi : items) {
            subtotal += oi.getSubtotal();
        }
        return subtotal;
    }
}
