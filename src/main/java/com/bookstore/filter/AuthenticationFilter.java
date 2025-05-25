package com.bookstore.filter;

import com.bookstore.model.User;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Filter to check if a user is authenticated for protected resources.
 */
@WebFilter(urlPatterns = {"/orders/*", "/admin/*", "/user/*"})
public class AuthenticationFilter implements Filter {
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Initialization code, if needed
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        // Get the session
        HttpSession session = httpRequest.getSession(false);
        
        // Check if the user is logged in
        boolean isLoggedIn = (session != null && session.getAttribute("user") != null);
        
        // Check if the request is for an admin page
        boolean isAdminPage = httpRequest.getRequestURI().contains("/admin/");
        
        if (!isLoggedIn) {
            // User is not logged in, redirect to login page
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login");
            return;
        } else if (isAdminPage) {
            // Check if the user is an admin
            User user = (User) session.getAttribute("user");
            if (!user.isAdmin()) {
                // User is not an admin, redirect to books page
                httpResponse.sendRedirect(httpRequest.getContextPath() + "/books");
                return;
            }
        }
        
        // User is authenticated, continue with the request
        chain.doFilter(request, response);
    }
    
    @Override
    public void destroy() {
        // Cleanup code, if needed
    }
}
