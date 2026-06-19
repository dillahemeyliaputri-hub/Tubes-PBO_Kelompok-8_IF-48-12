package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import exception.CustomException;

/**
 * UTILITY KONEKSI DATABASE JDBC NATIVE
 */
public class DatabaseConnection {
    // Sesuaikan dengan konfigurasi MySQL lokal Anda
    private static final String URL = "jdbc:mysql://localhost:3306/kasir_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USERNAME = "root";
    private static final String PASSWORD = ""; // Kosongkan atau isi sesuai password MySQL Anda

    static {
        try {
            // Load Driver MySQL JDBC
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Gagal menemukan MySQL JDBC Driver! " + e.getMessage());
        }
    }

    /**
     * Membuka koneksi database MySQL.
     * @return Connection object.
     * @throws CustomException Jika koneksi gagal (Kategori: Database connection failed).
     */
    public static Connection getConnection() throws CustomException {
        try {
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (SQLException e) {
            throw new CustomException("Gagal terhubung ke database kasir_db! Pastikan server MySQL berjalan.", e);
        }
    }
}
