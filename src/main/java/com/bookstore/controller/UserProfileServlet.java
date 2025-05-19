package com.bookstore.controller;

import com.bookstore.model.Order;
import com.bookstore.model.Review;
import com.bookstore.model.User;
import com.bookstore.service.OrderService;
import com.bookstore.service.ReviewService;
import com.bookstore.service.UserService;
import com.bookstore.service.BookService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

/**
* Servlet for handling user profile operations.
*/
@WebServlet("/profile/*")
public class UserProfileServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private UserService userService;
    private OrderService orderService;
    private ReviewService reviewService;
    private BookService bookService;
    
    @Override
    public void init() throws ServletException {
        userService = new UserService();
        bookService = new BookService();
        orderService = new OrderService(bookService, userService);
        reviewService = new ReviewService(bookService, userService);
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            // Default to overview if no specific section is provided
            showOverview(request, response, user);
            return;
        }
        
        // Remove the leading slash
        String section = pathInfo.substring(1);
        
        switch (section) {
            case "overview":
                showOverview(request, response, user);
                break;
            case "orders":
                showOrders(request, response, user);
                break;
            case "reviews":
                showReviews(request, response, user);
                break;
            case "settings":
                showSettings(request, response, user);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/profile/overview");
                break;
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String action = request.getParameter("action");
        
        if (action == null) {
            response.sendRedirect(request.getContextPath() + "/profile");
            return;
        }
        
        switch (action) {
            case "update-profile":
                updateProfile(request, response, user);
                break;
            case "change-password":
                changePassword(request, response, user);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/profile");
                break;
        }
    }
    
    private void showOverview(HttpServletRequest request, HttpServletResponse response, User user) throws ServletException, IOException {
        List<Order> recentOrders = orderService.getOrdersByUserId(user.getUserId()).stream()
                .limit(3)
                .toList();
        
        List<Review> recentReviews = reviewService.getReviewsByUserId(user.getUserId()).stream()
                .limit(3)
                .toList();
        
        int orderCount = orderService.getOrdersByUserId(user.getUserId()).size();
        int reviewCount = reviewService.getReviewsByUserId(user.getUserId()).size();
        
        request.setAttribute("recentOrders", recentOrders);
        request.setAttribute("recentReviews", recentReviews);
        request.setAttribute("orderCount", orderCount);
        request.setAttribute("reviewCount", reviewCount);
        request.setAttribute("activeTab", "overview");
        
        // Ensure we're forwarding to the correct JSP file
        request.getRequestDispatcher("/WEB-INF/views/profile/profile-layout.jsp").forward(request, response);
    }
    
    private void showOrders(HttpServletRequest request, HttpServletResponse response, User user) throws ServletException, IOException {
        List<Order> orders = orderService.getOrdersByUserId(user.getUserId());
        request.setAttribute("userOrders", orders);
        request.setAttribute("activeTab", "orders");
        request.getRequestDispatcher("/WEB-INF/views/profile/profile-layout.jsp").forward(request, response);
    }
    
    private void showReviews(HttpServletRequest request, HttpServletResponse response, User user) throws ServletException, IOException {
        List<Review> reviews = reviewService.getReviewsByUserId(user.getUserId());
        request.setAttribute("userReviews", reviews);
        request.setAttribute("activeTab", "reviews");
        request.getRequestDispatcher("/WEB-INF/views/profile/profile-layout.jsp").forward(request, response);
    }
    
    private void showSettings(HttpServletRequest request, HttpServletResponse response, User user) throws ServletException, IOException {
        request.setAttribute("activeTab", "settings");
        request.getRequestDispatcher("/WEB-INF/views/profile/profile-layout.jsp").forward(request, response);
    }
    
    private void updateProfile(HttpServletRequest request, HttpServletResponse response, User user) throws ServletException, IOException {
        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String address = request.getParameter("address");
        
        if (fullName != null && !fullName.trim().isEmpty()) {
            user.setFullName(fullName);
        }
        
        if (email != null && !email.trim().isEmpty()) {
            user.setEmail(email);
        }
        
        if (address != null && !address.trim().isEmpty()) {
            user.setAddress(address);
        }
        
        boolean updated = userService.updateUser(user);
        
        if (updated) {
            // Update the session user
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            
            request.setAttribute("success", "Profile updated successfully");
        } else {
            request.setAttribute("error", "Failed to update profile");
        }
        
        showSettings(request, response, user);
    }
    
    private void changePassword(HttpServletRequest request, HttpServletResponse response, User user) throws ServletException, IOException {
        String currentPassword = request.getParameter("currentPassword");
        String newPassword = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");
        
        if (currentPassword == null || currentPassword.trim().isEmpty() ||
            newPassword == null || newPassword.trim().isEmpty() ||
            confirmPassword == null || confirmPassword.trim().isEmpty()) {
            
            request.setAttribute("error", "All fields are required");
            showSettings(request, response, user);
            return;
        }
        
        if (!user.getPassword().equals(currentPassword)) {
            request.setAttribute("error", "Current password is incorrect");
            showSettings(request, response, user);
            return;
        }
        
        if (!newPassword.equals(confirmPassword)) {
            request.setAttribute("error", "New passwords do not match");
            showSettings(request, response, user);
            return;
        }
        
        user.setPassword(newPassword);
        boolean updated = userService.updateUser(user);
        
        if (updated) {
            // Update the session user
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            
            request.setAttribute("success", "Password changed successfully");
        } else {
            request.setAttribute("error", "Failed to change password");
        }
        
        showSettings(request, response, user);
    }
}
