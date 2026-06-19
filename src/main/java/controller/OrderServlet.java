package controller;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import dao.MenuDAO;
import model.Order;
import model.MenuItem;
import exception.CustomException;

/**
 * CONTROLLER: ORDER SYSTEM
 * Mengurus keranjang belanja dalam Session dan penayangan katalog menu di order.jsp.
 */
@WebServlet("/order")
public class OrderServlet extends HttpServlet {
    private MenuDAO menuDAO = new MenuDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        
        // Buat order keranjang baru di session jika belum ada
        Order cart = (Order) session.getAttribute("cart");
        if (cart == null) {
            cart = new Order();
            session.setAttribute("cart", cart);
        }

        String action = request.getParameter("action");
        if (action != null) {
            try {
                switch (action) {
                    case "add":
                        addToCart(request, session);
                        break;
                    case "remove":
                        removeFromCart(request, session);
                        break;
                    case "clear":
                        session.setAttribute("cart", new Order());
                        break;
                }
            } catch (CustomException e) {
                request.setAttribute("errorMessage", e.getMessage());
            }
        }

        try {
            // Load katalog makanan/minuman
            List<MenuItem> catalog = menuDAO.getAll();
            request.setAttribute("catalog", catalog);
            request.getRequestDispatcher("/order.jsp").forward(request, response);
        } catch (CustomException e) {
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("/order.jsp").forward(request, response);
        }
    }

    private void addToCart(HttpServletRequest request, HttpSession session) throws CustomException {
        int menuItemId = Integer.parseInt(request.getParameter("itemId"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        // Exception Handling: Invalid quantity
        if (quantity <= 0) {
            throw new CustomException("Jumlah pesanan (quantity) harus minimal 1!");
        }

        Order cart = (Order) session.getAttribute("cart");
        try {
            MenuItem item = menuDAO.getById(menuItemId);
            cart.addItem(item, quantity);
            session.setAttribute("cart", cart);
        } catch (CustomException e) {
            throw new CustomException("Gagal menambahkan ke keranjang: " + e.getMessage());
        }
    }

    private void removeFromCart(HttpServletRequest request, HttpSession session) {
        int menuItemId = Integer.parseInt(request.getParameter("itemId"));
        Order cart = (Order) session.getAttribute("cart");
        if (cart != null) {
            cart.removeItem(menuItemId);
            session.setAttribute("cart", cart);
        }
    }
}
