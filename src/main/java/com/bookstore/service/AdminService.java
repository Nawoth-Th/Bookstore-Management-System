package com.bookstore.service;

import com.bookstore.model.Book;
import com.bookstore.model.Order;
import com.bookstore.model.User;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.stream.Collectors;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Service class for administrative operations.
 * Handles operations related to books, users, and orders management.
 */
public class AdminService {
    private BookService bookService;
    private UserService userService;
    private OrderService orderService;
    
    /**
     * Constructor for AdminService.
     */
    public AdminService() {
        this.bookService = new BookService();
        this.userService = new UserService();
        this.orderService = new OrderService(bookService, userService);
    }
    
    /**
     * Constructor with dependency injection.
     * 
     * @param bookService The book service
     * @param userService The user service
     * @param orderService The order service
     */
    public AdminService(BookService bookService, UserService userService, OrderService orderService) {
        this.bookService = bookService;
        this.userService = userService;
        this.orderService = orderService;
    }
    
    /**
     * Get dashboard statistics.
     * 
     * @return Map containing various statistics
     */
    public Map<String, Object> getDashboardStatistics() {
        Map<String, Object> statistics = new HashMap<>();
        
        // Book statistics
        statistics.put("totalBooks", bookService.getTotalBooks());
        statistics.put("uniqueBooks", bookService.getUniqueBookCount());
        statistics.put("lowStockBooks", getLowStockBooks(5).size());
        
        // User statistics
        statistics.put("totalUsers", userService.getTotalUsers());
        statistics.put("newUsers", getNewUsers(7).size());
        
        // Order statistics
        statistics.put("totalOrders", orderService.getTotalOrders());
        statistics.put("pendingOrders", getPendingOrders().size());
        statistics.put("totalRevenue", calculateTotalRevenue());
        statistics.put("monthlySales", getMonthlyRevenue());
        
        return statistics;
    }
    
    /**
     * Get books with stock below the specified threshold.
     * 
     * @param threshold The stock threshold
     * @return List of books with low stock
     */
    public List<Book> getLowStockBooks(int threshold) {
        return bookService.getAllBooks().stream()
                .filter(book -> book.getQuantity() < threshold)
                .collect(Collectors.toList());
    }
    
    /**
     * Get users who registered within the specified number of days.
     * 
     * @param days Number of days to look back
     * @return List of new users
     */
    public List<User> getNewUsers(int days) {
        LocalDate cutoffDate = LocalDate.now().minusDays(days);
        return userService.getAllUsers().stream()
                .filter(user -> {
                    // In a real application, you would compare registration dates
                    // For this example, we'll just return all users
                    return true;
                })
                .collect(Collectors.toList());
    }
    
    /**
     * Get orders with "pending" status.
     * 
     * @return List of pending orders
     */
    public List<Order> getPendingOrders() {
        return orderService.getAllOrders().stream()
                .filter(order -> "pending".equalsIgnoreCase(order.getStatus()))
                .collect(Collectors.toList());
    }
    
    /**
     * Calculate total revenue from all orders.
     * 
     * @return Total revenue
     */
    public double calculateTotalRevenue() {
        return orderService.getAllOrders().stream()
                .mapToDouble(Order::getTotalAmount)
                .sum();
    }
    
    /**
     * Get monthly revenue for the current year.
     * 
     * @return Map of month to revenue
     */
    public Map<String, Double> getMonthlyRevenue() {
        Map<String, Double> monthlyRevenue = new HashMap<>();
        DateTimeFormatter monthFormatter = DateTimeFormatter.ofPattern("MMMM");
        
        // Initialize all months with zero
        for (int i = 1; i <= 12; i++) {
            String monthName = LocalDate.of(LocalDate.now().getYear(), i, 1).format(monthFormatter);
            monthlyRevenue.put(monthName, 0.0);
        }
        
        // Aggregate order amounts by month
        orderService.getAllOrders().forEach(order -> {
            // In a real application, you would extract the month from the order date
            // For this example, we'll just add to the current month
            String currentMonth = LocalDate.now().format(monthFormatter);
            monthlyRevenue.put(currentMonth, 
                    monthlyRevenue.getOrDefault(currentMonth, 0.0) + order.getTotalAmount());
        });
        
        return monthlyRevenue;
    }
    
    /**
     * Get top selling books.
     * 
     * @param limit Number of books to return
     * @return List of top selling books
     */
    public List<Book> getTopSellingBooks(int limit) {
        Map<String, Integer> bookSales = new HashMap<>();
        
        // Count book sales from orders
        orderService.getAllOrders().forEach(order -> {
            order.getItems().forEach(item -> {
                String isbn = item.getIsbn(); // Changed to use getIsbn()
                bookSales.put(isbn, bookSales.getOrDefault(isbn, 0) + item.getQuantity());
            });
        });
        
        // Sort books by sales and get top sellers
        return bookSales.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(limit)
                .map(entry -> bookService.getBookByIsbn(entry.getKey()))
                .collect(Collectors.toList());
    }
    
    /**
     * Update a user's role (make admin or regular user).
     * 
     * @param userId The user ID
     * @param isAdmin Whether the user should be an admin
     * @return True if successful, false otherwise
     */
    public boolean updateUserRole(String userId, boolean isAdmin) {
        User user = userService.getUserById(userId);
        if (user != null) {
            user.setAdmin(isAdmin);
            userService.updateUser(user);
            return true;
        }
        return false;
    }
    
    /**
     * Reset a user's password to a default value.
     * 
     * @param userId The user ID
     * @return The new password or null if user not found
     */
    public String resetUserPassword(String userId) {
        User user = userService.getUserById(userId);
        if (user != null) {
            // In a real application, generate a random password
            String defaultPassword = "password123";
            userService.updatePassword(userId, defaultPassword);
            return defaultPassword;
        }
        return null;
    }
    
    /**
     * Update an order's status.
     * 
     * @param orderId The order ID
     * @param status The new status
     * @return True if successful, false otherwise
     */
    public boolean updateOrderStatus(String orderId, String status) {
        return orderService.updateOrderStatus(orderId, status);
    }
    
    /**
     * Get sales data by category.
     * 
     * @return Map of category to sales amount
     */
    public Map<String, Double> getSalesByCategory() {
        Map<String, Double> categorySales = new HashMap<>();
        
        orderService.getAllOrders().forEach(order -> {
            order.getItems().forEach(item -> {
                Book book = bookService.getBookByIsbn(item.getIsbn()); // Changed to use getIsbn()
                if (book != null) {
                    String category = book.getCategory();
                    double amount = item.getQuantity() * item.getPrice();
                    categorySales.put(category, categorySales.getOrDefault(category, 0.0) + amount);
                }
            });
        });
        
        return categorySales;
    }
    
    /**
     * Get the number of books sold in each category.
     * 
     * @return Map of category to number of books sold
     */
    public Map<String, Integer> getBooksSoldByCategory() {
        Map<String, Integer> categoryCount = new HashMap<>();
        
        orderService.getAllOrders().forEach(order -> {
            order.getItems().forEach(item -> {
                Book book = bookService.getBookByIsbn(item.getIsbn()); // Changed to use getIsbn()
                if (book != null) {
                    String category = book.getCategory();
                    categoryCount.put(category, categoryCount.getOrDefault(category, 0) + item.getQuantity());
                }
            });
        });
        
        return categoryCount;
    }
    
    /**
     * Get the most active users (users with most orders).
     * 
     * @param limit Number of users to return
     * @return List of most active users
     */
    public List<User> getMostActiveUsers(int limit) {
        Map<String, Integer> userOrderCount = new HashMap<>();
        
        orderService.getAllOrders().forEach(order -> {
            String userId = order.getUserId();
            userOrderCount.put(userId, userOrderCount.getOrDefault(userId, 0) + 1);
        });
        
        return userOrderCount.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(limit)
                .map(entry -> userService.getUserById(entry.getKey()))
                .collect(Collectors.toList());
    }
    
    /**
     * Get the most valuable customers (users with highest total spending).
     * 
     * @param limit Number of users to return
     * @return List of most valuable users
     */
    public List<Map.Entry<User, Double>> getMostValuableCustomers(int limit) {
        Map<String, Double> userSpending = new HashMap<>();
        
        orderService.getAllOrders().forEach(order -> {
            String userId = order.getUserId();
            userSpending.put(userId, userSpending.getOrDefault(userId, 0.0) + order.getTotalAmount());
        });
        
        List<Map.Entry<User, Double>> valuableCustomers = new ArrayList<>();
        
        userSpending.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(limit)
                .forEach(entry -> {
                    User user = userService.getUserById(entry.getKey());
                    if (user != null) {
                        valuableCustomers.add(Map.entry(user, entry.getValue()));
                    }
                });
        
        return valuableCustomers;
    }
    
    /**
     * Get inventory value (sum of price * quantity for all books).
     * 
     * @return Total inventory value
     */
    public double getInventoryValue() {
        return bookService.getAllBooks().stream()
                .mapToDouble(book -> book.getPrice() * book.getQuantity())
                .sum();
    }
}
