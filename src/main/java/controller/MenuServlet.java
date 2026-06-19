package controller;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import dao.MenuDAO;
import model.MenuItem;
import model.Food;
import model.Drink;
import exception.CustomException;

/**
 * CONTROLLER: MENU SYSTEM
 * Mengelola logic list menu, penambahan, edit, dan penghapusan menu.
 */
@WebServlet("/menu")
public class MenuServlet extends HttpServlet {
    private MenuDAO menuDAO = new MenuDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        try {
            switch (action) {
                case "new":
                    showNewForm(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                case "delete":
                    deleteMenu(request, response);
                    break;
                default:
                    listMenu(request, response);
                    break;
            }
        } catch (CustomException e) {
            request.setAttribute("errorMessage", e.getMessage());
            forwardToList(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        try {
            if ("update".equals(action)) {
                updateMenu(request, response);
            } else {
                insertMenu(request, response);
            }
        } catch (CustomException e) {
            request.setAttribute("errorMessage", e.getMessage());
            request.setAttribute("item", createItemFromRequest(request));
            request.getRequestDispatcher("/menu-form.jsp").forward(request, response);
        }
    }

    private void listMenu(HttpServletRequest request, HttpServletResponse response) 
            throws CustomException, ServletException, IOException {
        List<MenuItem> listMenu = menuDAO.getAll();
        request.setAttribute("listMenu", listMenu);
        request.getRequestDispatcher("/menu.jsp").forward(request, response);
    }

    private void forwardToList(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            List<MenuItem> listMenu = menuDAO.getAll();
            request.setAttribute("listMenu", listMenu);
        } catch (CustomException e) {
            request.setAttribute("errorMessage", e.getMessage());
        }
        request.getRequestDispatcher("/menu.jsp").forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/menu-form.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) 
            throws CustomException, ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        MenuItem existingItem = menuDAO.getById(id);
        request.setAttribute("item", existingItem);
        request.getRequestDispatcher("/menu-form.jsp").forward(request, response);
    }

    private void insertMenu(HttpServletRequest request, HttpServletResponse response) 
            throws CustomException, IOException {
        MenuItem item = createItemFromRequest(request);
        menuDAO.insert(item);
        response.sendRedirect(request.getContextPath() + "/menu");
    }

    private void updateMenu(HttpServletRequest request, HttpServletResponse response) 
            throws CustomException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        MenuItem item = createItemFromRequest(request);
        item.setId(id);
        menuDAO.update(item);
        response.sendRedirect(request.getContextPath() + "/menu");
    }

    private void deleteMenu(HttpServletRequest request, HttpServletResponse response) 
            throws CustomException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        menuDAO.delete(id);
        response.sendRedirect(request.getContextPath() + "/menu");
    }

    private MenuItem createItemFromRequest(HttpServletRequest request) {
        String name = request.getParameter("name");
        double price = Double.parseDouble(request.getParameter("price"));
        String category = request.getParameter("category");
        String image = request.getParameter("image");
        if (image == null || image.trim().isEmpty()) {
            image = "https://images.unsplash.com/photo-1546069901-ba9599a7e63c?w=300";
        }

        if ("FOOD".equals(category)) {
            return new Food(0, name, price, image);
        } else {
            return new Drink(0, name, price, image);
        }
    }
}
