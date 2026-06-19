package controller;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import dao.TransactionDAO;
import model.Transaction;
import model.SalesReport;
import exception.CustomException;

/**
 * CONTROLLER: REPORT SYSTEM
 * Mereview laporan harian penjualan kasir.
 */
@WebServlet("/report")
public class ReportServlet extends HttpServlet {
    private TransactionDAO transactionDAO = new TransactionDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            // Membaca transaksi hari ini
            List<Transaction> listTx = transactionDAO.getTodayTransactions();
            
            // Masukkan ke SalesReport object model
            SalesReport report = new SalesReport();
            report.setTransaksiList(listTx);

            request.setAttribute("reportObj", report);
            
            String successParam = request.getParameter("success");
            if (successParam != null) {
                request.setAttribute("successMessage", "Pembayaran Berhasil! Transaksi sukses tercatat dan tersimpan.");
            }

            request.getRequestDispatcher("/report.jsp").forward(request, response);
            
        } catch (CustomException e) {
            request.setAttribute("errorMessage", "Gagal me-load laporan harian: " + e.getMessage());
            request.getRequestDispatcher("/report.jsp").forward(request, response);
        }
    }
}
