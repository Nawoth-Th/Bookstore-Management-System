package com.bookstore.controller;

import com.bookstore.model.Book;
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
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

/**
* Servlet for handling admin operations.
*/
@WebServlet("/admin/*")
public class AdminServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private BookService bookService;
    private UserService userService;
    private OrderService orderService;
    
    @Override
    public void init() throws ServletException {
        bookService = new BookService();
        userService = new UserService();
        orderService = new OrderService(bookService, userService);
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null || !user.isAdmin()) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            return;
        }
        
        switch (pathInfo) {
            case "/dashboard":
                showDashboard(request, response);
                break;
            case "/books":
                manageBooks(request, response);
                break;
            case "/orders":
                manageOrders(request, response);
                break;
            case "/users":
                manageUsers(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/admin/dashboard");
                break;
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null || !user.isAdmin()) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            return;
        }
        
        switch (pathInfo) {
            case "/books/add":
                addBook(request, response);
                break;
            case "/books/update":
                updateBook(request, response);
                break;
            case "/books/delete":
                deleteBook(request, response);
                break;
            case "/orders/update":
                updateOrderStatus(request, response);
                break;
            case "/orders/delete":
                deleteOrder(request, response);
                break;
            case "/users/delete":
                deleteUser(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/admin/dashboard");
                break;
        }
    }
    
    private void showDashboard(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get statistics for the dashboard
        int totalBooks = bookService.getTotalBooks();
        int uniqueBooks = bookService.getUniqueBookCount();
        int totalUsers = userService.getTotalUsers();
        int totalOrders = orderService.getTotalOrders();
        List<Order> newOrders = orderService.getNewOrders();
        Map<String, Integer> monthlySales = bookService.getMonthlySales();
        
        // Get top selling books
        List<Map.Entry<String, Integer>> topSellingBooks = new ArrayList<>(monthlySales.entrySet());
        topSellingBooks.sort(Map.Entry.<String, Integer>comparingByValue().reversed());
        List<Book> topBooks = new ArrayList<>();
        
        for (int i = 0; i < Math.min(5, topSellingBooks.size()); i++) {
            Book book = bookService.getBookByIsbn(topSellingBooks.get(i).getKey());
            if (book != null) {
                topBooks.add(book);
            }
        }
        
        // Get recent users
        List<User> recentUsers = userService.getAllUsers().stream()
                .limit(5)
                .toList();
        
        request.setAttribute("totalBooks", totalBooks);
        request.setAttribute("uniqueBooks", uniqueBooks);
        request.setAttribute("totalUsers", totalUsers);
        request.setAttribute("totalOrders", totalOrders);
        request.setAttribute("newOrders", newOrders);
        request.setAttribute("monthlySales", monthlySales);
        request.setAttribute("topBooks", topBooks);
        request.setAttribute("recentUsers", recentUsers);
        
        request.getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp").forward(request, response);
    }
    
    private void manageBooks(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if (action == null) {
            // Default action: list all books
            List<Book> books = bookService.getAllBooks();
            request.setAttribute("books", books);
            request.getRequestDispatcher("/WEB-INF/views/admin/books.jsp").forward(request, response);
        } else if (action.equals("edit")) {
            // Show edit form
            String isbn = request.getParameter("isbn");
            
            if (isbn == null || isbn.trim().isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/admin/books");
                return;
            }
            
            Book book = bookService.getBookByIsbn(isbn);
            
            if (book == null) {
                response.sendRedirect(request.getContextPath() + "/admin/books");
                return;
            }
            
            request.setAttribute("book", book);
            request.getRequestDispatcher("/WEB-INF/views/admin/edit-book.jsp").forward(request, response);
        } else if (action.equals("new")) {
            // Show add form
            request.getRequestDispatcher("/WEB-INF/views/admin/add-book.jsp").forward(request, response);
        }
    }
    
    private void manageOrders(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if (action == null) {
            // Default action: list all orders
            List<Order> orders = orderService.getAllOrders();
            request.setAttribute("orders", orders);
            request.getRequestDispatcher("/WEB-INF/views/admin/orders.jsp").forward(request, response);
        } else if (action.equals("view")) {
            // Show order details
            String orderId = request.getParameter("id");
            
            if (orderId == null || orderId.trim().isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/admin/orders");
                return;
            }
            
            Order order = orderService.getOrderById(orderId);
            
            if (order == null) {
                response.sendRedirect(request.getContextPath() + "/admin/orders");
                return;
            }
            
            // Get customer information
            User customer = userService.getUserById(order.getUserId());
            
            request.setAttribute("order", order);
            request.setAttribute("customer", customer);
            request.getRequestDispatcher("/WEB-INF/views/admin/order-details.jsp").forward(request, response);
        }
    }
    
    private void manageUsers(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if (action == null) {
            // Default action: list all users
            List<User> users = userService.getAllUsers();
            request.setAttribute("users", users);
            request.getRequestDispatcher("/WEB-INF/views/admin/users.jsp").forward(request, response);
        } else if (action.equals("view")) {
            // Show user details
            String userId = request.getParameter("id");
            
            if (userId == null || userId.trim().isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/admin/users");
                return;
            }
            
            User viewUser = userService.getUserById(userId);
            
            if (viewUser == null) {
                response.sendRedirect(request.getContextPath() + "/admin/users");
                return;
            }
            
            // Get user's orders
            List<Order> userOrders = orderService.getOrdersByUserId(userId);
            
            request.setAttribute("viewUser", viewUser);
            request.setAttribute("userOrders", userOrders);
            request.getRequestDispatcher("/WEB-INF/views/admin/user-details.jsp").forward(request, response);
        } else if (action.equals("reset-password")) {
            // Reset user password
            String userId = request.getParameter("id");
            
            if (userId == null || userId.trim().isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/admin/users");
                return;
            }
            
            User viewUser = userService.getUserById(userId);
            
            if (viewUser == null) {
                response.sendRedirect(request.getContextPath() + "/admin/users");
                return;
            }
            
            // Reset password to default (in a real application, you would generate a random password)
            String defaultPassword = "password123";
            userService.updatePassword(userId, defaultPassword);
            
            request.setAttribute("success", "Password has been reset to: " + defaultPassword);
            
            // Redirect back to user details
            response.sendRedirect(request.getContextPath() + "/admin/users?action=view&id=" + userId + "&passwordReset=true");
        }
    }
    
    private void addBook(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String isbn = request.getParameter("isbn");
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String priceStr = request.getParameter("price");
        String ratingStr = request.getParameter("rating");
        String quantityStr = request.getParameter("quantity");
        String category = request.getParameter("category");
        String description = request.getParameter("description");
        
        // Validate input
        if (isbn == null || isbn.trim().isEmpty() ||
            title == null || title.trim().isEmpty() ||
            author == null || author.trim().isEmpty() ||
            priceStr == null || priceStr.trim().isEmpty() ||
            ratingStr == null || ratingStr.trim().isEmpty() ||
            quantityStr == null || quantityStr.trim().isEmpty() ||
            category == null || category.trim().isEmpty() ||
            description == null || description.trim().isEmpty()) {
            
            request.setAttribute("error", "All fields are required");
            request.getRequestDispatcher("/WEB-INF/views/admin/add-book.jsp").forward(request, response);
            return;
        }
        
        try {
            double price = Double.parseDouble(priceStr);
            double rating = Double.parseDouble(ratingStr);
            int quantity = Integer.parseInt(quantityStr);
            
            // Check if book with ISBN already exists
            Book existingBook = bookService.getBookByIsbn(isbn);
            
            if (existingBook != null) {
                request.setAttribute("error", "A book with this ISBN already exists");
                request.getRequestDispatcher("/WEB-INF/views/admin/add-book.jsp").forward(request, response);
                return;
            }
            
            // Create and add the book
            Book book = new Book(isbn, title, author, price, rating, quantity, category, description);
            bookService.addBook(book);
            
            // Redirect to the book list
            response.sendRedirect(request.getContextPath() + "/admin/books?added=true");
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid number format");
            request.getRequestDispatcher("/WEB-INF/views/admin/add-book.jsp").forward(request, response);
        }
    }
    
    private void updateBook(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String isbn = request.getParameter("isbn");
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String priceStr = request.getParameter("price");
        String ratingStr = request.getParameter("rating");
        String quantityStr = request.getParameter("quantity");
        String category = request.getParameter("category");
        String description = request.getParameter("description");
        
        // Validate input
        if (isbn == null || isbn.trim().isEmpty() ||
            title == null || title.trim().isEmpty() ||
            author == null || author.trim().isEmpty() ||
            priceStr == null || priceStr.trim().isEmpty() ||
            ratingStr == null || ratingStr.trim().isEmpty() ||
            quantityStr == null || quantityStr.trim().isEmpty() ||
            category == null || category.trim().isEmpty() ||
            description == null || description.trim().isEmpty()) {
            
            request.setAttribute("error", "All fields are required");
            request.setAttribute("book", bookService.getBookByIsbn(isbn));
            request.getRequestDispatcher("/WEB-INF/views/admin/edit-book.jsp").forward(request, response);
            return;
        }
        
        try {
            double price = Double.parseDouble(priceStr);
            double rating = Double.parseDouble(ratingStr);
            int quantity = Integer.parseInt(quantityStr);
            
            // Check if book exists
            Book existingBook = bookService.getBookByIsbn(isbn);
            
            if (existingBook == null) {
                response.sendRedirect(request.getContextPath() + "/admin/books");
                return;
            }
            
            // Update the book
            existingBook.setTitle(title);
            existingBook.setAuthor(author);
            existingBook.setPrice(price);
            existingBook.setRating(rating);
            existingBook.setQuantity(quantity);
            existingBook.setCategory(category);
            existingBook.setDescription(description);
            
            bookService.updateBook(existingBook);
            
            // Redirect to the book list
            response.sendRedirect(request.getContextPath() + "/admin/books?updated=true");
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid number format");
            request.setAttribute("book", bookService.getBookByIsbn(isbn));
            request.getRequestDispatcher("/WEB-INF/views/admin/edit-book.jsp").forward(request, response);
        }
    }
    
    private void deleteBook(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String isbn = request.getParameter("isbn");
        
        if (isbn == null || isbn.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/admin/books");
            return;
        }
        
        Book book = bookService.getBookByIsbn(isbn);
        
        if (book != null) {
            bookService.removeBook(book);
        }
        
        response.sendRedirect(request.getContextPath() + "/admin/books?deleted=true");
    }
    
    private void updateOrderStatus(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String orderId = request.getParameter("id");
        String status = request.getParameter("status");
        
        if (orderId == null || orderId.trim().isEmpty() || status == null || status.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/admin/orders");
            return;
        }
        
        orderService.updateOrderStatus(orderId, status);
        
        response.sendRedirect(request.getContextPath() + "/admin/orders?action=view&id=" + orderId + "&updated=true");
    }
    
    /**
     * Deletes an order from the system.
     */
    private void deleteOrder(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String orderId = request.getParameter("orderId");
        
        if (orderId != null && !orderId.isEmpty()) {
            // Get the order to be deleted
            Order orderToDelete = orderService.getOrderById(orderId);
            
            if (orderToDelete != null) {
                // Delete the order
                boolean success = orderService.deleteOrder(orderId);
                
                if (success) {
                    // Set success message
                    request.getSession().setAttribute("message", "Order deleted successfully");
                } else {
                    // Set error message
                    request.getSession().setAttribute("error", "Failed to delete order");
                }
            } else {
                // Set error message
                request.getSession().setAttribute("error", "Order not found");
            }
        } else {
            // Set error message
            request.getSession().setAttribute("error", "Invalid order ID");
        }
        
        // Redirect back to orders page
        response.sendRedirect(request.getContextPath() + "/admin/orders");
    }
    
    /**
     * Deletes a user from the system.
     */
    private void deleteUser(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String userId = request.getParameter("userId");
        
        if (userId != null && !userId.isEmpty()) {
            // Get the user to be deleted
            User userToDelete = userService.getUserById(userId);
            
            // Check if the user exists and is not an admin
            if (userToDelete != null && !userToDelete.isAdmin()) {
                // Delete the user
                boolean success = userService.deleteUser(userId);
                
                if (success) {
                    // Set success message
                    request.getSession().setAttribute("message", "User deleted successfully");
                } else {
                    // Set error message
                    request.getSession().setAttribute("error", "Failed to delete user");
                }
            } else {
                // Set error message
                request.getSession().setAttribute("error", "Cannot delete admin users");
            }
        } else {
            // Set error message
            request.getSession().setAttribute("error", "Invalid user ID");
        }
        
        // Redirect back to users page
        response.sendRedirect(request.getContextPath() + "/admin/users");
    }
}
