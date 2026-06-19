package controller;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import dao.MenuDAO;
import dao.TransactionDAO;
import model.Transaction;
import exception.CustomException;

/**
 * CONTROLLER: DASHBOARD SERVLET
 * Menghubungkan View dashboard.jsp dengan DAO.
 */
@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private MenuDAO menuDAO = new MenuDAO();
    private TransactionDAO transactionDAO = new TransactionDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            // Mengambil statisik untuk dashboard
            int totalMenu = menuDAO.getAll().size();
            List<Transaction> todayTX = transactionDAO.getTodayTransactions();
            
            int totalTransaksiHariIni = todayTX.size();
            double totalPendapatanHariIni = 0;
            for (Transaction t : todayTX) {
                totalPendapatanHariIni += t.getTotal();
            }

            // Menyimpan variabel ke request scope untuk JSP
            request.setAttribute("totalMenu", totalMenu);
            request.setAttribute("totalTransaksiHariIni", totalTransaksiHariIni);
            request.setAttribute("totalPendapatanHariIni", totalPendapatanHariIni);
            
            // Forward ke JSP
            request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
            
        } catch (CustomException e) {
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
        }
    }
}
