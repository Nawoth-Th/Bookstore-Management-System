package com.bookstore.controller;

import com.bookstore.model.Book;
import com.bookstore.service.BookService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;

/**
 * Servlet for handling new books page.
 */
@WebServlet("/new")
public class NewBooksServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private BookService bookService;
    
    @Override
    public void init() throws ServletException {
        bookService = new BookService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Book> allBooks = bookService.getAllBooks();
        
        // For demonstration, we'll consider the first 5 books as "new"
        // In a real application, you would have a date field to sort by
        List<Book> newBooks = allBooks.stream()
                .limit(5)
                .toList();
        
        request.setAttribute("books", newBooks);
        request.setAttribute("pageTitle", "New Releases");
        request.setAttribute("pageDescription", "Discover the latest additions to our collection");
        request.getRequestDispatcher("/WEB-INF/views/book-list.jsp").forward(request, response);
    }
}
