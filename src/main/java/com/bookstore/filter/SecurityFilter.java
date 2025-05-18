package com.bookstore.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
* Filter to add security headers and prevent common web vulnerabilities.
*/
public class SecurityFilter implements Filter {
   
   @Override
   public void init(FilterConfig filterConfig) throws ServletException {
       // Initialization code, if needed
   }
   
   @Override
   public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
       HttpServletRequest httpRequest = (HttpServletRequest) request;
       HttpServletResponse httpResponse = (HttpServletResponse) response;
       
       // Add security headers
       httpResponse.setHeader("X-Content-Type-Options", "nosniff");
       httpResponse.setHeader("X-Frame-Options", "DENY");
       httpResponse.setHeader("X-XSS-Protection", "1; mode=block");
       httpResponse.setHeader("Strict-Transport-Security", "max-age=31536000; includeSubDomains");
       httpResponse.setHeader("Content-Security-Policy", "default-src 'self'; script-src 'self' https://cdn.jsdelivr.net; style-src 'self' https://cdn.jsdelivr.net; img-src 'self' data:; font-src 'self' https://cdn.jsdelivr.net; connect-src 'self'");
       
       // Prevent caching of sensitive pages
       String requestURI = httpRequest.getRequestURI();
       if (requestURI.contains("/login") || requestURI.contains("/admin") || requestURI.contains("/profile")) {
           httpResponse.setHeader("Cache-Control", "no-store, no-cache, must-revalidate, max-age=0");
           httpResponse.setHeader("Pragma", "no-cache");
           httpResponse.setHeader("Expires", "0");
       }
       
       // Continue with the request
       chain.doFilter(request, response);
   }
   
   @Override
   public void destroy() {
       // Cleanup code, if needed
   }
}
