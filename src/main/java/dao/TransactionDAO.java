package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import model.Transaction;
import model.Order;
import util.DatabaseConnection;
import exception.CustomException;

/**
 * DATA ACCESS OBJECT (DAO) UNTUK TRANSACTIONS
 */
public class TransactionDAO {
    private OrderDAO orderDAO = new OrderDAO();

    /**
     * Memasukkan data transaksi ke tabel transactions.
     * Menggunakan Autocommit transaction safe mechanism.
     */
    public void insert(Transaction trans) throws CustomException {
        // 1. Simpan ordernya terlebih dahulu jika belum disimpan
        if (trans.getOrder().getId() == 0) {
            orderDAO.insert(trans.getOrder());
        }
        
        String sql = "INSERT INTO transactions (order_id, total, discount, payment_amount, change_amount, transaction_date) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, trans.getOrder().getId());
            ps.setDouble(2, trans.getTotal());
            ps.setDouble(3, trans.getDiscount());
            ps.setDouble(4, trans.getPaymentAmount());
            ps.setDouble(5, trans.getChangeAmount());
            
            // Set timestamp transaksi
            LocalDateTime ldt = trans.getTransactionDate() != null ? trans.getTransactionDate() : LocalDateTime.now();
            ps.setTimestamp(6, Timestamp.valueOf(ldt));
            
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new CustomException("Gagal menyimpan data transaksi kasir (Exception Category: Failed save transaction): " + e.getMessage(), e);
        }
    }

    /**
     * Mengambil seluruh histori transaksi beserta order di dalamnya.
     */
    public List<Transaction> getAll() throws CustomException {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions ORDER BY transaction_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Transaction t = new Transaction();
                t.setId(rs.getInt("id"));
                t.setTotal(rs.getDouble("total"));
                t.setDiscount(rs.getDouble("discount"));
                t.setPaymentAmount(rs.getDouble("payment_amount"));
                t.setChangeAmount(rs.getDouble("change_amount"));
                
                Timestamp ts = rs.getTimestamp("transaction_date");
                if (ts != null) {
                    t.setTransactionDate(ts.toLocalDateTime());
                }
                
                int orderId = rs.getInt("order_id");
                // Load order detail menggunakan OrderDAO secara OOP
                Order o = orderDAO.getById(orderId);
                t.setOrder(o);
                
                list.add(t);
            }
        } catch (SQLException e) {
            throw new CustomException("Gagal membaca seluruh histori transaksi: " + e.getMessage(), e);
        }
        return list;
    }

    /**
     * Mengambil transaksi khusus hari ini saja.
     */
    public List<Transaction> getTodayTransactions() throws CustomException {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE DATE(transaction_date) = CURDATE() ORDER BY transaction_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Transaction t = new Transaction();
                t.setId(rs.getInt("id"));
                t.setTotal(rs.getDouble("total"));
                t.setDiscount(rs.getDouble("discount"));
                t.setPaymentAmount(rs.getDouble("payment_amount"));
                t.setChangeAmount(rs.getDouble("change_amount"));
                
                Timestamp ts = rs.getTimestamp("transaction_date");
                if (ts != null) {
                    t.setTransactionDate(ts.toLocalDateTime());
                }
                
                int orderId = rs.getInt("order_id");
                Order o = orderDAO.getById(orderId);
                t.setOrder(o);
                
                list.add(t);
            }
        } catch (SQLException e) {
            throw new CustomException("Gagal membaca seluruh transaksi hari ini: " + e.getMessage(), e);
        }
        return list;
    }
}
