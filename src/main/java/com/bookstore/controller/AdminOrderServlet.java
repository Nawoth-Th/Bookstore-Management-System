package com.bookstore.controller;

import com.bookstore.model.Order;
import com.bookstore.model.User;
import com.bookstore.service.BookService;
import com.bookstore.service.OrderService;
import com.bookstore.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Servlet for handling admin order operations.
 */
@WebServlet("/admin/orders/update")
public class AdminOrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private OrderService orderService;
    private BookService bookService;
    private UserService userService;
    
    @Override
    public void init() throws ServletException {
        bookService = new BookService();
        userService = new UserService();
        orderService = new OrderService(bookService, userService);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Check if user is admin
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null || !user.isAdmin()) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        updateOrderStatus(request, response);
    }
    
    private void updateOrderStatus(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String orderId = request.getParameter("id");
        String status = request.getParameter("status");
        
        if (orderId == null || orderId.trim().isEmpty() || status == null || status.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/admin/orders");
            return;
        }
        
        // Validate status
        if (!status.equals("Pending") && !status.equals("Shipped") && !status.equals("Delivered") && !status.equals("Cancelled")) {
            response.sendRedirect(request.getContextPath() + "/admin/orders");
            return;
        }
        
        boolean updated = orderService.updateOrderStatus(orderId, status);
        
        if (updated) {
            response.sendRedirect(request.getContextPath() + "/admin/orders?action=view&id=" + orderId + "&updated=true");
        } else {
            response.sendRedirect(request.getContextPath() + "/admin/orders?action=view&id=" + orderId + "&error=true");
        }
    }
}
