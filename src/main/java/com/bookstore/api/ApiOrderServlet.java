package com.bookstore.api;

import com.bookstore.model.Order;
import com.bookstore.service.BookService;
import com.bookstore.service.OrderService;
import com.bookstore.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/**
* Servlet for handling order-related API requests.
* Provides JSON responses for AJAX calls.
*/
public class ApiOrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private OrderService orderService;
    private BookService bookService;
    private UserService userService;
    private ObjectMapper objectMapper;
    
    @Override
    public void init() throws ServletException {
        bookService = new BookService();
        userService = new UserService();
        orderService = new OrderService(bookService, userService);
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        String pathInfo = request.getPathInfo();
        PrintWriter out = response.getWriter();
        
        try {
            if (pathInfo == null || pathInfo.equals("/")) {
                // Get all orders
                List<Order> orders = orderService.getAllOrders();
                out.print(objectMapper.writeValueAsString(orders));
            } else if (pathInfo.startsWith("/user/")) {
                // Get orders for a specific user
                String userId = pathInfo.substring(6);
                List<Order> orders = orderService.getOrdersByUserId(userId);
                out.print(objectMapper.writeValueAsString(orders));
            } else if (pathInfo.equals("/new")) {
                // Get new orders
                List<Order> orders = orderService.getNewOrders();
                out.print(objectMapper.writeValueAsString(orders));
            } else {
                // Get order by ID
                String orderId = pathInfo.substring(1);
                Order order = orderService.getOrderById(orderId);
                
                if (order != null) {
                    out.print(objectMapper.writeValueAsString(order));
                } else {
                    response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    out.print("{\"error\": \"Order not found\"}");
                }
            }
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\": \"" + e.getMessage() + "\"}");
            e.printStackTrace();
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        PrintWriter out = response.getWriter();
        
        try {
            // Parse the order request from the request body
            OrderRequest orderRequest = objectMapper.readValue(request.getReader(), OrderRequest.class);
            
            // Create the order
            Order order = orderService.createOrder(
                orderRequest.getUserId(),
                orderRequest.getIsbns(),
                orderRequest.getQuantities()
            );
            
            if (order != null) {
                out.print(objectMapper.writeValueAsString(order));
            } else {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.print("{\"error\": \"Failed to create order\"}");
            }
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\": \"" + e.getMessage() + "\"}");
            e.printStackTrace();
        }
    }
    
    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        String pathInfo = request.getPathInfo();
        PrintWriter out = response.getWriter();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.print("{\"error\": \"Order ID is required\"}");
            return;
        }
        
        String orderId = pathInfo.substring(1);
        
        try {
            // Parse the status update from the request body
            StatusUpdate statusUpdate = objectMapper.readValue(request.getReader(), StatusUpdate.class);
            
            // Update the order status
            boolean updated = orderService.updateOrderStatus(orderId, statusUpdate.getStatus());
            
            if (updated) {
                Order order = orderService.getOrderById(orderId);
                out.print(objectMapper.writeValueAsString(order));
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                out.print("{\"error\": \"Order not found\"}");
            }
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\": \"" + e.getMessage() + "\"}");
            e.printStackTrace();
        }
    }
    
    // Helper classes for JSON parsing
    
    private static class OrderRequest {
        private String userId;
        private String[] isbns;
        private int[] quantities;
        
        public String getUserId() {
            return userId;
        }
        
        public void setUserId(String userId) {
            this.userId = userId;
        }
        
        public String[] getIsbns() {
            return isbns;
        }
        
        public void setIsbns(String[] isbns) {
            this.isbns = isbns;
        }
        
        public int[] getQuantities() {
            return quantities;
        }
        
        public void setQuantities(int[] quantities) {
            this.quantities = quantities;
        }
    }
    
    private static class StatusUpdate {
        private String status;
        
        public String getStatus() {
            return status;
        }
        
        public void setStatus(String status) {
            this.status = status;
        }
    }
}
