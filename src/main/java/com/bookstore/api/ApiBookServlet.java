package com.bookstore.api;

import com.bookstore.model.Book;
import com.bookstore.service.BookService;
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
* Servlet for handling book-related API requests.
* Provides JSON responses for AJAX calls.
*/
public class ApiBookServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private BookService bookService;
    private ObjectMapper objectMapper;
    
    @Override
    public void init() throws ServletException {
        bookService = new BookService();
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
                // Get all books
                List<Book> books = bookService.getAllBooks();
                out.print(objectMapper.writeValueAsString(books));
            } else if (pathInfo.startsWith("/search")) {
                // Search books
                String query = request.getParameter("q");
                if (query != null && !query.trim().isEmpty()) {
                    List<Book> books = bookService.searchBooksByTitle(query);
                    out.print(objectMapper.writeValueAsString(books));
                } else {
                    response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                    out.print("{\"error\": \"Search query is required\"}");
                }
            } else if (pathInfo.startsWith("/category")) {
                // Get books by category
                String category = request.getParameter("category");
                if (category != null && !category.trim().isEmpty()) {
                    List<Book> books = bookService.filterBooksByCategory(category);
                    out.print(objectMapper.writeValueAsString(books));
                } else {
                    response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                    out.print("{\"error\": \"Category parameter is required\"}");
                }
            } else if (pathInfo.startsWith("/top")) {
                // Get top selling books
                int limit = 10;
                String limitParam = request.getParameter("limit");
                if (limitParam != null && !limitParam.trim().isEmpty()) {
                    try {
                        limit = Integer.parseInt(limitParam);
                    } catch (NumberFormatException e) {
                        // Use default limit
                    }
                }
                List<Book> books = bookService.getTopSellingBooks(limit);
                out.print(objectMapper.writeValueAsString(books));
            } else if (pathInfo.startsWith("/new")) {
                // Get new releases
                int limit = 10;
                String limitParam = request.getParameter("limit");
                if (limitParam != null && !limitParam.trim().isEmpty()) {
                    try {
                        limit = Integer.parseInt(limitParam);
                    } catch (NumberFormatException e) {
                        // Use default limit
                    }
                }
                List<Book> books = bookService.getNewReleases(limit);
                out.print(objectMapper.writeValueAsString(books));
            } else {
                // Get book by ISBN
                String isbn = pathInfo.substring(1);
                Book book = bookService.getBookByIsbn(isbn);
                if (book != null) {
                    out.print(objectMapper.writeValueAsString(book));
                } else {
                    response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    out.print("{\"error\": \"Book not found\"}");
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
            // Parse the book from the request body
            Book book = objectMapper.readValue(request.getReader(), Book.class);
            
            // Add the book to the inventory
            bookService.addBook(book);
            
            // Return the added book
            out.print(objectMapper.writeValueAsString(book));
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
            out.print("{\"error\": \"ISBN is required\"}");
            return;
        }
        
        String isbn = pathInfo.substring(1);
        
        try {
            // Parse the book from the request body
            Book book = objectMapper.readValue(request.getReader(), Book.class);
            
            // Ensure the ISBN in the path matches the book
            if (!isbn.equals(book.getIsbn())) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.print("{\"error\": \"ISBN in path does not match book\"}");
                return;
            }
            
            // Update the book
            boolean updated = bookService.updateBook(book);
            
            if (updated) {
                out.print(objectMapper.writeValueAsString(book));
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                out.print("{\"error\": \"Book not found\"}");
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
            out.print("{\"error\": \"ISBN is required\"}");
            return;
        }
        
        String isbn = pathInfo.substring(1);
        
        try {
            Book book = bookService.getBookByIsbn(isbn);
            
            if (book != null) {
                boolean removed = bookService.removeBook(book);
                
                if (removed) {
                    out.print("{\"success\": true}");
                } else {
                    response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                    out.print("{\"error\": \"Failed to remove book\"}");
                }
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                out.print("{\"error\": \"Book not found\"}");
            }
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\": \"" + e.getMessage() + "\"}");
            e.printStackTrace();
        }
    }
}
