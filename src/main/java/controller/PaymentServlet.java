package controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import dao.TransactionDAO;
import model.Order;
import model.Transaction;
import model.CashPayment;
import exception.CustomException;

/**
 * CONTROLLER: PAYMENT SERVLET
 * Menghubungkan proses checkout pembayaran belanja dari keranjang (session) ke database.
 */
@WebServlet("/payment")
public class PaymentServlet extends HttpServlet {
    private TransactionDAO transactionDAO = new TransactionDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Order cart = (Order) session.getAttribute("cart");

        if (cart == null || cart.getItems().isEmpty()) {
            request.setAttribute("errorMessage", "Keranjang belanja kosong! Silakan pilih menu.");
            request.getRequestDispatcher("/order").forward(request, response);
            return;
        }

        try {
            // Membaca input pembayaran tunai dari kasir
            String cashStr = request.getParameter("paymentAmount");
            if (cashStr == null || cashStr.trim().isEmpty()) {
                throw new CustomException("Masukkan jumlah uang pembeli!");
            }
            double cashBuyer = Double.parseDouble(cashStr);
            
            double subtotal = cart.getSubtotal();
            
            // Hitung diskon sederhana jika belanja di atas Rp 100.000 diskon 10%
            double discount = 0;
            if (subtotal >= 100000) {
                discount = subtotal * 0.1; // 10% diskon
            }
            double totalTagihan = subtotal - discount;

            // Memproses Pembayaran melalui Realisasi Interface Payment
            CashPayment cashPaymentObj = new CashPayment(cashBuyer);
            // Exception Handling: Payment less than total
            cashPaymentObj.processPayment(totalTagihan);

            // Simpan Transaksi ke Database menggunakan TransactionDAO
            Transaction tx = new Transaction();
            tx.setOrder(cart);
            tx.setTotal(totalTagihan);
            tx.setDiscount(discount);
            tx.setPaymentAmount(cashBuyer);
            tx.setChangeAmount(cashPaymentObj.getChangeAmount());

            // Exception Handling: Failed save transaction (ditangani di dalam insert)
            transactionDAO.insert(tx);

            // Bersihkan keranjang jika berhasil
            session.setAttribute("cart", new Order());

            // Kirim detail struk ke request scope untuk ditampilkan di report/struk sukses
            request.setAttribute("successMessage", "Transaksi berhasil diproses!");
            request.setAttribute("lastTransaction", tx);
            
            // Redirect ke halaman report untuk melihat pembaruan data
            response.sendRedirect(request.getContextPath() + "/report?success=1");

        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "Format nominal uang pembeli tidak valid!");
            request.getRequestDispatcher("/order").forward(request, response);
        } catch (CustomException e) {
            // Menangkap seluruh business logic exceptions (Kembalian kurang, Koneksi DB gagal, dll)
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("/order").forward(request, response);
        }
    }
}
