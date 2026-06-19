package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.User;
import model.Kasir;
import util.DatabaseConnection;
import exception.CustomException;

/**
 * DATA ACCESS OBJECT (DAO) UNTUK USER/KASIR
 */
public class UserDAO {

    /**
     * Memvalidasi login user dari tabel users.
     */
    public User login(String username, String password) throws CustomException {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, username);
            ps.setString(2, password);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String role = rs.getString("role");
                    
                    if ("KASIR".equalsIgnoreCase(role)) {
                        Kasir kasir = new Kasir();
                        kasir.setId(id);
                        kasir.setName(name);
                        kasir.setUsername(username);
                        kasir.setRole(role);
                        kasir.setShift("Pagi"); // Default shift, bisa disesuaikan
                        return kasir;
                    } else {
                        User user = new User();
                        user.setId(id);
                        user.setName(name);
                        user.setUsername(username);
                        user.setRole(role);
                        return user;
                    }
                }
            }
        } catch (SQLException e) {
            throw new CustomException("Kesalahan database saat login: " + e.getMessage(), e);
        }
        return null; // Login gagal
    }
}
