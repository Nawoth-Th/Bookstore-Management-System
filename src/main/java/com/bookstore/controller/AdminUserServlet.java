package com.bookstore.controller;

import com.bookstore.model.User;
import com.bookstore.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Servlet for handling admin user operations.
 */
@WebServlet("/admin/users/toggle-admin")
public class AdminUserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private UserService userService;
    
    @Override
    public void init() throws ServletException {
        userService = new UserService();
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Check if user is admin
        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("user");
        
        if (currentUser == null || !currentUser.isAdmin()) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        toggleAdminStatus(request, response);
    }
    
    private void toggleAdminStatus(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String userId = request.getParameter("userId");
        String isAdminStr = request.getParameter("isAdmin");
        
        if (userId == null || userId.trim().isEmpty() || isAdminStr == null || isAdminStr.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/admin/users");
            return;
        }
        
        // Prevent admin from removing their own admin privileges
        if (userId.equals(userService.getCurrentUser().getUserId()) && isAdminStr.equals("false")) {
            response.sendRedirect(request.getContextPath() + "/admin/users?error=cannotRemoveOwnAdmin");
            return;
        }
        
        boolean isAdmin = Boolean.parseBoolean(isAdminStr);
        
        User user = userService.getUserById(userId);
        
        if (user != null) {
            user.setAdmin(isAdmin);
            boolean updated = userService.updateUser(user);
            
            if (updated) {
                response.sendRedirect(request.getContextPath() + "/admin/users?action=view&id=" + userId + "&updated=true");
            } else {
                response.sendRedirect(request.getContextPath() + "/admin/users?action=view&id=" + userId + "&error=true");
            }
        } else {
            response.sendRedirect(request.getContextPath() + "/admin/users");
        }
    }
}
