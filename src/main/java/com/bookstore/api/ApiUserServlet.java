package com.bookstore.api;

import com.bookstore.model.User;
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
* Servlet for handling user-related API requests.
* Provides JSON responses for AJAX calls.
*/
public class ApiUserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private UserService userService;
    private ObjectMapper objectMapper;
    
    @Override
    public void init() throws ServletException {
        userService = new UserService();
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
                // Get all users
                List<User> users = userService.getAllUsers();
                
                // Remove sensitive information
                users.forEach(user -> user.setPassword(null));
                
                out.print(objectMapper.writeValueAsString(users));
            } else if (pathInfo.equals("/admins")) {
                // Get admin users
                List<User> admins = userService.getAdminUsers();
                
                // Remove sensitive information
                admins.forEach(user -> user.setPassword(null));
                
                out.print(objectMapper.writeValueAsString(admins));
            } else {
                // Get user by ID
                String userId = pathInfo.substring(1);
                User user = userService.getUserById(userId);
                
                if (user != null) {
                    // Remove sensitive information
                    user.setPassword(null);
                    
                    out.print(objectMapper.writeValueAsString(user));
                } else {
                    response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    out.print("{\"error\": \"User not found\"}");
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
            // Parse the user from the request body
            User user = objectMapper.readValue(request.getReader(), User.class);
            
            // Register the user
            boolean registered = userService.registerUser(user);
            
            if (registered) {
                // Remove sensitive information
                user.setPassword(null);
                
                out.print(objectMapper.writeValueAsString(user));
            } else {
                response.setStatus(HttpServletResponse.SC_CONFLICT);
                out.print("{\"error\": \"Username already exists\"}");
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
            out.print("{\"error\": \"User ID is required\"}");
            return;
        }
        
        String userId = pathInfo.substring(1);
        
        try {
            // Parse the user from the request body
            User user = objectMapper.readValue(request.getReader(), User.class);
            
            // Ensure the user ID in the path matches the user
            if (!userId.equals(user.getUserId())) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.print("{\"error\": \"User ID in path does not match user\"}");
                return;
            }
            
            // Update the user
            boolean updated = userService.updateUser(user);
            
            if (updated) {
                // Remove sensitive information
                user.setPassword(null);
                
                out.print(objectMapper.writeValueAsString(user));
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                out.print("{\"error\": \"User not found\"}");
            }
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\": \"" + e.getMessage() + "\"}");
            e.printStackTrace();
        }
    }
    
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        String pathInfo = request.getPathInfo();
        PrintWriter out = response.getWriter();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.print("{\"error\": \"User ID is required\"}");
            return;
        }
        
        String userId = pathInfo.substring(1);
        
        try {
            boolean deleted = userService.deleteUser(userId);
            
            if (deleted) {
                out.print("{\"success\": true}");
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                out.print("{\"error\": \"User not found\"}");
            }
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\": \"" + e.getMessage() + "\"}");
            e.printStackTrace();
        }
    }
}
