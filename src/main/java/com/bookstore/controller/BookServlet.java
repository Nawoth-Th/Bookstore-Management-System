package com.bookstore.controller;

import com.bookstore.model.Book;
import com.bookstore.model.User;
import com.bookstore.service.BookService;
import com.bookstore.service.ReviewService;
import com.bookstore.service.UserService;
import com.bookstore.model.Review;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

/**
* Servlet for handling book-related operations.
*/
@WebServlet("/books")
public class BookServlet extends HttpServlet {
   private static final long serialVersionUID = 1L;
   
   private BookService bookService;
   
   @Override
   public void init() throws ServletException {
       bookService = new BookService();
   }
   
   @Override
   protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
       String action = request.getParameter("action");
       
       if (action == null) {
           action = "list";
       }
       
       switch (action) {
           case "view":
               viewBook(request, response);
               break;
           case "sort":
               sortBooks(request, response);
               break;
           case "search":
               searchBooks(request, response);
               break;
           case "filter":
               filterBooks(request, response);
               break;
           case "list":
           default:
               listBooks(request, response);
               break;
       }
   }
   
   private void listBooks(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
       List<Book> books = bookService.getAllBooks();
       request.setAttribute("books", books);
       request.getRequestDispatcher("/WEB-INF/views/books.jsp").forward(request, response);
   }
   
   private void viewBook(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
       String isbn = request.getParameter("isbn");
       
       if (isbn == null || isbn.trim().isEmpty()) {
           response.sendRedirect(request.getContextPath() + "/books");
           return;
       }
       
       Book book = bookService.getBookByIsbn(isbn);
       
       if (book == null) {
           response.sendRedirect(request.getContextPath() + "/books");
           return;
       }
       
       // Get reviews for the book
       ReviewService reviewService = new ReviewService(bookService, new UserService());
       List<Review> reviews = reviewService.getReviewsByIsbn(isbn);
       
       request.setAttribute("book", book);
       request.setAttribute("recentReviews", reviews);
       request.setAttribute("reviewCount", reviews.size());
       
       request.getRequestDispatcher("/WEB-INF/views/book-details.jsp").forward(request, response);
   }
   
   private void searchBooks(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
       String title = request.getParameter("title");
       String author = request.getParameter("author");
       String category = request.getParameter("category");
       String minPriceStr = request.getParameter("minPrice");
       String maxPriceStr = request.getParameter("maxPrice");
       String minRatingStr = request.getParameter("minRating");
       
       // Parse numeric parameters
       Double minPrice = null;
       Double maxPrice = null;
       Double minRating = null;
       
       if (minPriceStr != null && !minPriceStr.trim().isEmpty()) {
           try {
               minPrice = Double.parseDouble(minPriceStr);
           } catch (NumberFormatException e) {
               // Ignore invalid input
           }
       }
       
       if (maxPriceStr != null && !maxPriceStr.trim().isEmpty()) {
           try {
               maxPrice = Double.parseDouble(maxPriceStr);
           } catch (NumberFormatException e) {
               // Ignore invalid input
           }
       }
       
       if (minRatingStr != null && !minRatingStr.trim().isEmpty()) {
           try {
               minRating = Double.parseDouble(minRatingStr);
           } catch (NumberFormatException e) {
               // Ignore invalid input
           }
       }
       
       // Perform advanced search
       List<Book> books = bookService.advancedSearch(title, author, category, minPrice, maxPrice, minRating);
       
       // Set attributes for the view
       request.setAttribute("books", books);
       request.setAttribute("searchTitle", title);
       request.setAttribute("searchAuthor", author);
       request.setAttribute("searchCategory", category);
       request.setAttribute("minPrice", minPrice);
       request.setAttribute("maxPrice", maxPrice);
       request.setAttribute("minRating", minRating);
       
       // Forward to the books page
       request.getRequestDispatcher("/WEB-INF/views/books.jsp").forward(request, response);
   }
   
   private void filterBooks(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
       String minPriceStr = request.getParameter("minPrice");
       String maxPriceStr = request.getParameter("maxPrice");
       
       if (minPriceStr == null || minPriceStr.trim().isEmpty() || maxPriceStr == null || maxPriceStr.trim().isEmpty()) {
           response.sendRedirect(request.getContextPath() + "/books");
           return;
       }
       
       try {
           double minPrice = Double.parseDouble(minPriceStr);
           double maxPrice = Double.parseDouble(maxPriceStr);
           
           List<Book> books = bookService.filterBooksByPrice(minPrice, maxPrice);
           
           request.setAttribute("books", books);
           request.setAttribute("minPrice", minPrice);
           request.setAttribute("maxPrice", maxPrice);
           request.getRequestDispatcher("/WEB-INF/views/books.jsp").forward(request, response);
       } catch (NumberFormatException e) {
           response.sendRedirect(request.getContextPath() + "/books");
       }
   }
   
   private void sortBooks(HttpServletRequest request, HttpServletResponse response) 
           throws ServletException, IOException {
       String sortBy = request.getParameter("sortBy");
       String orderParam = request.getParameter("order");
       boolean ascending = "asc".equals(orderParam);
       
       List<Book> sortedBooks;
       if ("price".equals(sortBy)) {
           sortedBooks = bookService.sortBooksByPrice(ascending);
           request.setAttribute("sortedBy", "price");
       } else if ("rating".equals(sortBy)) {
           sortedBooks = bookService.sortBooksByRating(ascending);
           request.setAttribute("sortedBy", "rating");
       } else {
           // Default to sorting by price
           sortedBooks = bookService.sortBooksByPrice(true);
           request.setAttribute("sortedBy", "price");
       }
       
       request.setAttribute("books", sortedBooks);
       request.setAttribute("sortOrder", ascending ? "asc" : "desc");
       request.getRequestDispatcher("/WEB-INF/views/books.jsp").forward(request, response);
   }
}
