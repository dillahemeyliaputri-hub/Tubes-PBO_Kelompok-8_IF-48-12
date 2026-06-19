package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.MenuItem;
import model.Food;
import model.Drink;
import util.DatabaseConnection;
import exception.CustomException;

/**
 * DATA ACCESS OBJECT (DAO) UNTUK MENU_ITEMS
 * Mendemonstrasikan Polymorphic Object Creation dari Database.
 */
public class MenuDAO {

    /**
     * Memasukkan data menu baru.
     */
    public void insert(MenuItem item) throws CustomException {
        String sql = "INSERT INTO menu_items (name, price, category, image) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            ps.setString(1, item.getName());
            ps.setDouble(2, item.getPrice());
            // Polimorfisme: Mendapatkan category bertipe string dari getCategory/subclass
            // Menggunakan Enum atau String pembeda category database
            String categoryDb = item instanceof Food ? "FOOD" : "DRINK";
            ps.setString(3, categoryDb);
            ps.setString(4, item.getImage());
            
            ps.executeUpdate();
            
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    item.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new CustomException("Kembalian/Masalah Query Gagal Menyimpan Menu: " + e.getMessage(), e);
        }
    }

    /**
     * Memperbarui data menu.
     */
    public void update(MenuItem item) throws CustomException {
        String sql = "UPDATE menu_items SET name = ?, price = ?, category = ?, image = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, item.getName());
            ps.setDouble(2, item.getPrice());
            String categoryDb = item instanceof Food ? "FOOD" : "DRINK";
            ps.setString(3, categoryDb);
            ps.setString(4, item.getImage());
            ps.setInt(5, item.getId());
            
            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new CustomException("Menu tidak ditemukan dengan ID: " + item.getId());
            }
        } catch (SQLException e) {
            throw new CustomException("Query Hubungan DB Error saat Update Menu: " + e.getMessage(), e);
        }
    }

    /**
     * Menghapus menu berdasarkan ID (Soft Delete).
     * Menu tidak benar-benar dihapus dari database, hanya dinonaktifkan,
     * supaya riwayat transaksi (order_items) tetap aman dari foreign key error.
     */
    public void delete(int id) throws CustomException {
        String sql = "UPDATE menu_items SET is_active = FALSE WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new CustomException("Menu dengan ID " + id + " tidak dapat dihapus karena tidak ditemukan!");
            }
        } catch (SQLException e) {
            throw new CustomException("Gagal menghapus menu karena ada foreign key atau error DB: " + e.getMessage(), e);
        }
    }

    /**
     * Mengambil satu menu berdasarkan ID.
     * @throws CustomException Jika Menu not found (Kategori: Menu not found Exception).
     */
    public MenuItem getById(int id) throws CustomException {
        String sql = "SELECT * FROM menu_items WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String name = rs.getString("name");
                    double price = rs.getDouble("price");
                    String category = rs.getString("category");
                    String image = rs.getString("image");
                    
                    // Polimorfisme: Instansiasi objek sesuai dengan subclass sesungguhnya
                    MenuItem item;
                    if ("FOOD".equals(category)) {
                        item = new Food(id, name, price, image);
                    } else {
                        item = new Drink(id, name, price, image);
                    }
                    return item;
                } else {
                    // Exception Handling: Menu not found
                    throw new CustomException("Menu tidak ditemukan! ID: " + id);
                }
            }
        } catch (SQLException e) {
            throw new CustomException("Kesalahan Query SQL pencarian ID menu: " + e.getMessage(), e);
        }
    }

    /**
     * Mengambil seluruh data menu yang masih aktif (belum dihapus).
     */
    public List<MenuItem> getAll() throws CustomException {
        List<MenuItem> list = new ArrayList<>();
        String sql = "SELECT * FROM menu_items WHERE is_active = TRUE ORDER BY id DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                String category = rs.getString("category");
                String image = rs.getString("image");
                
                // Polimorfisme: Instansiasi objek konkrit Food/Drink
                if ("FOOD".equals(category)) {
                    list.add(new Food(id, name, price, image));
                } else {
                    list.add(new Drink(id, name, price, image));
                }
            }
        } catch (SQLException e) {
            throw new CustomException("Kesalahan Query SQL mengambil seluruh list menu: " + e.getMessage(), e);
        }
        return list;
    }
}