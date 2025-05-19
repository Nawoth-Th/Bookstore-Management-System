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
 * Servlet for handling top-rated books page.
 */
@WebServlet("/top")
public class TopBooksServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private BookService bookService;
    
    @Override
    public void init() throws ServletException {
        bookService = new BookService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Book> allBooks = bookService.getAllBooks();
        
        // Sort books by rating in descending order
        List<Book> topBooks = allBooks.stream()
                .sorted(Comparator.comparing(Book::getRating).reversed())
                .limit(10)
                .toList();
        
        request.setAttribute("books", topBooks);
        request.setAttribute("pageTitle", "Top Rated Books");
        request.setAttribute("pageDescription", "Explore our highest-rated books loved by readers");
        request.getRequestDispatcher("/WEB-INF/views/book-list.jsp").forward(request, response);
    }
}
