package com.bookstore.controller;

import com.bookstore.model.Cart;
import com.bookstore.model.CartItem;
import com.bookstore.model.Order;
import com.bookstore.model.User;
import com.bookstore.service.BookService;
import com.bookstore.service.OrderService;
import com.bookstore.service.UserService;
import com.bookstore.model.Book;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Servlet for handling order-related operations.
 */
@WebServlet("/orders")
public class OrderServlet extends HttpServlet {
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
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String action = request.getParameter("action");
        
        if (action == null) {
            // Default action: list user's orders
            listOrders(request, response, user);
        } else {
            switch (action) {
                case "view":
                    viewOrder(request, response, user);
                    break;
                case "checkout":
                    checkout(request, response, user);
                    break;
                case "place":
                    placeOrder(request, response, user);
                    break;
                default:
                    listOrders(request, response, user);
                    break;
            }
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
    
    private void listOrders(HttpServletRequest request, HttpServletResponse response, User user) throws ServletException, IOException {
        List<Order> orders = orderService.getOrdersByUserId(user.getUserId());
        request.setAttribute("orders", orders);
        request.getRequestDispatcher("/WEB-INF/views/orders.jsp").forward(request, response);
    }
    
    private void viewOrder(HttpServletRequest request, HttpServletResponse response, User user) throws ServletException, IOException {
        String orderId = request.getParameter("id");
        
        if (orderId == null || orderId.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/orders");
            return;
        }
        
        Order order = orderService.getOrderById(orderId);
        
        if (order == null || !order.getUserId().equals(user.getUserId())) {
            response.sendRedirect(request.getContextPath() + "/orders");
            return;
        }
        
        request.setAttribute("order", order);
        request.getRequestDispatcher("/WEB-INF/views/order-details.jsp").forward(request, response);
    }
    
    // Update the checkout method to properly handle checkout
    private void checkout(HttpServletRequest request, HttpServletResponse response, User user) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        
        if (cart == null || cart.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }
        
        // Check if all items are in stock
        boolean allInStock = true;
        List<String> outOfStockItems = new ArrayList<>();
        
        for (CartItem item : cart.getItems()) {
            Book book = bookService.getBookByIsbn(item.getIsbn());
            if (book == null || book.getQuantity() < item.getQuantity()) {
                allInStock = false;
                outOfStockItems.add(item.getTitle());
            }
        }
        
        if (!allInStock) {
            request.setAttribute("error", "Some items are out of stock: " + String.join(", ", outOfStockItems));
        }
        
        request.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(request, response);
    }
    
    // Update the placeOrder method to properly handle order placement
    private void placeOrder(HttpServletRequest request, HttpServletResponse response, User user) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        
        if (cart == null || cart.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }
        
        // Get shipping information
        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String address = request.getParameter("address");
        String phone = request.getParameter("phone");
        
        // Validate input
        if (fullName == null || fullName.trim().isEmpty() ||
            email == null || email.trim().isEmpty() ||
            address == null || address.trim().isEmpty() ||
            phone == null || phone.trim().isEmpty()) {
            
            request.setAttribute("error", "All fields are required");
            request.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(request, response);
            return;
        }
        
        // Prepare order data
        List<CartItem> items = cart.getItems();
        String[] isbns = new String[items.size()];
        int[] quantities = new int[items.size()];
        
        for (int i = 0; i < items.size(); i++) {
            CartItem item = items.get(i);
            isbns[i] = item.getIsbn();
            quantities[i] = item.getQuantity();
        }
        
        // Create the order
        Order order = orderService.createOrder(user.getUserId(), isbns, quantities);
        
        if (order != null) {
            // Order created successfully, clear the cart
            cart.clear();
            session.setAttribute("cart", cart);
            
            // Set success message
            session.setAttribute("message", "Order placed successfully! Your order ID is " + order.getOrderId().substring(0, 8));
            
            // Redirect to the order details page
            response.sendRedirect(request.getContextPath() + "/orders?action=view&id=" + order.getOrderId());
        } else {
            // Order creation failed
            request.setAttribute("error", "Failed to place order. Some books may not be available in the requested quantity.");
            request.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(request, response);
        }
    }
}
