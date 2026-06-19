package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Order;
import model.OrderItem;
import model.MenuItem;
import util.DatabaseConnection;
import exception.CustomException;

/**
 * DATA ACCESS OBJECT (DAO) UNTUK ORDERS DAN ORDER_ITEMS
 */
public class OrderDAO {

    /**
     * Menyimpan data Order beserta seluruh detail keranjang belanja (order_items) ke Database.
     */
    public void insert(Order order) throws CustomException {
        String sqlOrder = "INSERT INTO orders (created_at) VALUES (NOW())";
        String sqlItem = "INSERT INTO order_items (order_id, menu_item_id, quantity, subtotal) VALUES (?, ?, ?, ?)";
        
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false); // Memulai ACID Transaction
            
            // 1. Simpan header order
            try (PreparedStatement psOrder = conn.prepareStatement(sqlOrder, Statement.RETURN_GENERATED_KEYS)) {
                psOrder.executeUpdate();
                
                try (ResultSet rs = psOrder.getGeneratedKeys()) {
                    if (rs.next()) {
                        order.setId(rs.getInt(1));
                    }
                }
            }
            
            // 2. Simpan order items detail
            try (PreparedStatement psItem = conn.prepareStatement(sqlItem)) {
                for (OrderItem oi : order.getItems()) {
                    psItem.setInt(1, order.getId());
                    psItem.setInt(2, oi.getItem().getId());
                    psItem.setInt(3, oi.getQuantity());
                    psItem.setDouble(4, oi.getSubtotal());
                    psItem.addBatch();
                }
                psItem.executeBatch();
            }
            
            conn.commit(); // Commit semua jika sukses
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback(); // Rollback jika salah satu query gagal
                } catch (SQLException ex) {
                    System.err.println("Gagal melakukan rollback: " + ex.getMessage());
                }
            }
            throw new CustomException("Gagal menyimpan pesanan belanja (Exception Category: Failed save transaction): " + e.getMessage(), e);
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    System.err.println("Gagal menutup koneksi DB: " + e.getMessage());
                }
            }
        }
    }

    /**
     * Membaca data Order beserta detailnya berdasarkan ID.
     */
    public Order getById(int id) throws CustomException {
        String sqlOrder = "SELECT * FROM orders WHERE id = ?";
        String sqlItems = "SELECT oi.*, m.name, m.price, m.category, m.image FROM order_items oi " +
                          "JOIN menu_items m ON oi.menu_item_id = m.id WHERE oi.order_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement psOrder = conn.prepareStatement(sqlOrder)) {
            
            psOrder.setInt(1, id);
            try (ResultSet rsOrder = psOrder.executeQuery()) {
                if (rsOrder.next()) {
                    Order order = new Order(id);
                    
                    try (PreparedStatement psItems = conn.prepareStatement(sqlItems)) {
                        psItems.setInt(1, id);
                        try (ResultSet rsItem = psItems.executeQuery()) {
                            List<OrderItem> itemsList = new ArrayList<>();
                            while (rsItem.next()) {
                                int menuId = rsItem.getInt("menu_item_id");
                                String name = rsItem.getString("name");
                                double price = rsItem.getDouble("price");
                                String category = rsItem.getString("category");
                                String image = rsItem.getString("image");
                                int qty = rsItem.getInt("quantity");
                                
                                MenuItem mi = "FOOD".equals(category) ? 
                                    new model.Food(menuId, name, price, image) : 
                                    new model.Drink(menuId, name, price, image);
                                
                                itemsList.add(new OrderItem(mi, qty));
                            }
                            order.setItems(itemsList);
                        }
                    }
                    return order;
                }
            }
        } catch (SQLException e) {
            throw new CustomException("Query Error saat mengambil data order ID " + id + ": " + e.getMessage(), e);
        }
        return null;
    }
}
