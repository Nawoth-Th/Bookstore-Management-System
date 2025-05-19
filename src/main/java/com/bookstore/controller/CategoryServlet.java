package com.bookstore.controller;

import com.bookstore.model.Book;
import com.bookstore.service.BookService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet for handling category-related operations.
 */
@WebServlet("/category/*")
public class CategoryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private BookService bookService;
    
    @Override
    public void init() throws ServletException {
        bookService = new BookService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            // Default to all genres if no specific category is provided
            showAllGenres(request, response);
            return;
        }
        
        // Remove the leading slash
        String category = pathInfo.substring(1);
        
        switch (category) {
            case "all":
                showAllGenres(request, response);
                break;
            case "business":
            case "science":
            case "fiction":
            case "philosophy":
            case "biography":
                showCategory(request, response, category);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/category/all");
                break;
        }
    }
    
    private void showAllGenres(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Book> books = bookService.getAllBooks();
        request.setAttribute("books", books);
        request.setAttribute("categoryName", "All Genres");
        request.setAttribute("activeCategory", "all");
        request.getRequestDispatcher("/WEB-INF/views/category.jsp").forward(request, response);
    }
    
    private void showCategory(HttpServletRequest request, HttpServletResponse response, String category) throws ServletException, IOException {
        List<Book> allBooks = bookService.getAllBooks();
        
        // Filter books by category
        List<Book> categoryBooks = allBooks.stream()
                .filter(book -> book.getCategory().equalsIgnoreCase(category))
                .toList();
        
        // Format category name for display (capitalize first letter)
        String categoryName = category.substring(0, 1).toUpperCase() + category.substring(1);
        
        request.setAttribute("books", categoryBooks);
        request.setAttribute("categoryName", categoryName);
        request.setAttribute("activeCategory", category);
        request.getRequestDispatcher("/WEB-INF/views/category.jsp").forward(request, response);
    }
}
