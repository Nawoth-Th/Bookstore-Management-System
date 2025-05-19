package com.bookstore.controller;

import com.bookstore.model.Book;
import com.bookstore.model.User;
import com.bookstore.service.BookService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

// Add these imports at the top of the file
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;
import java.util.ArrayList;
import java.util.List;

// Add the MultipartConfig annotation to the class
@WebServlet({"/admin/books/add", "/admin/books/update", "/admin/books/delete"})
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024, // 1 MB
    maxFileSize = 1024 * 1024 * 10,  // 10 MB
    maxRequestSize = 1024 * 1024 * 50 // 50 MB
)
public class AdminBookServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private BookService bookService;
    
    private static final String UPLOAD_DIR = "book-covers";
    
    @Override
    public void init() throws ServletException {
        bookService = new BookService();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Check if user is admin
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null || !user.isAdmin()) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String servletPath = request.getServletPath();
        
        if (servletPath.equals("/admin/books/delete")) {
            deleteBook(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/admin/books");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if (action == null) {
            action = "add";
        }
        
        switch (action) {
            case "add":
                addBook(request, response);
                break;
            case "update":
                updateBook(request, response);
                break;
            case "delete":
                deleteBook(request, response);
                break;
            case "bulkAdd":
                addBooksInBulk(request, response);
                break;
            default:
                listBooks(request, response);
                break;
        }
    }
    
    // Update the addBook method to handle file uploads
    private void addBook(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String isbn = request.getParameter("isbn");
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String priceStr = request.getParameter("price");
        String ratingStr = request.getParameter("rating");
        String quantityStr = request.getParameter("quantity");
        String category = request.getParameter("category");
        String description = request.getParameter("description");
        
        // Validate input
        if (isbn == null || isbn.trim().isEmpty() ||
            title == null || title.trim().isEmpty() ||
            author == null || author.trim().isEmpty() ||
            priceStr == null || priceStr.trim().isEmpty() ||
            ratingStr == null || ratingStr.trim().isEmpty() ||
            quantityStr == null || quantityStr.trim().isEmpty() ||
            category == null || category.trim().isEmpty() ||
            description == null || description.trim().isEmpty()) {
            
            request.setAttribute("error", "All fields are required");
            request.getRequestDispatcher("/WEB-INF/views/admin/add-book.jsp").forward(request, response);
            return;
        }
        
        try {
            double price = Double.parseDouble(priceStr);
            double rating = Double.parseDouble(ratingStr);
            int quantity = Integer.parseInt(quantityStr);
            
            // Check if book with ISBN already exists
            Book existingBook = bookService.getBookByIsbn(isbn);
            
            if (existingBook != null) {
                request.setAttribute("error", "A book with this ISBN already exists");
                request.getRequestDispatcher("/WEB-INF/views/admin/add-book.jsp").forward(request, response);
                return;
            }
            
            // Create the book
            Book book = new Book(isbn, title, author, price, rating, quantity, category, description);
            
            // Handle cover image upload
            Part filePart = request.getPart("coverImage");
            if (filePart != null && filePart.getSize() > 0) {
                String coverImagePath = processUploadedFile(request, filePart);
                book.setCoverImage(coverImagePath);
            }
            
            // Add the book
            bookService.addBook(book);
            
            // Redirect to the book list
            response.sendRedirect(request.getContextPath() + "/admin/books?added=true");
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid number format");
            request.getRequestDispatcher("/WEB-INF/views/admin/add-book.jsp").forward(request, response);
        }
    }
    
    // Update the updateBook method to handle file uploads
    private void updateBook(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String isbn = request.getParameter("isbn");
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String priceStr = request.getParameter("price");
        String ratingStr = request.getParameter("rating");
        String quantityStr = request.getParameter("quantity");
        String category = request.getParameter("category");
        String description = request.getParameter("description");
        
        // Validate input
        if (isbn == null || isbn.trim().isEmpty() ||
            title == null || title.trim().isEmpty() ||
            author == null || author.trim().isEmpty() ||
            priceStr == null || priceStr.trim().isEmpty() ||
            ratingStr == null || ratingStr.trim().isEmpty() ||
            quantityStr == null || quantityStr.trim().isEmpty() ||
            category == null || category.trim().isEmpty() ||
            description == null || description.trim().isEmpty()) {
            
            request.setAttribute("error", "All fields are required");
            request.setAttribute("book", bookService.getBookByIsbn(isbn));
            request.getRequestDispatcher("/WEB-INF/views/admin/edit-book.jsp").forward(request, response);
            return;
        }
        
        try {
            double price = Double.parseDouble(priceStr);
            double rating = Double.parseDouble(ratingStr);
            int quantity = Integer.parseInt(quantityStr);
            
            // Check if book exists
            Book existingBook = bookService.getBookByIsbn(isbn);
            
            if (existingBook == null) {
                response.sendRedirect(request.getContextPath() + "/admin/books");
                return;
            }
            
            // Update the book
            existingBook.setTitle(title);
            existingBook.setAuthor(author);
            existingBook.setPrice(price);
            existingBook.setRating(rating);
            existingBook.setQuantity(quantity);
            existingBook.setCategory(category);
            existingBook.setDescription(description);
            
            // Handle cover image upload
            Part filePart = request.getPart("coverImage");
            if (filePart != null && filePart.getSize() > 0) {
                String coverImagePath = processUploadedFile(request, filePart);
                existingBook.setCoverImage(coverImagePath);
            }
            
            bookService.updateBook(existingBook);
            
            // Redirect to the book list
            response.sendRedirect(request.getContextPath() + "/admin/books?updated=true");
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid number format");
            request.setAttribute("book", bookService.getBookByIsbn(isbn));
            request.getRequestDispatcher("/WEB-INF/views/admin/edit-book.jsp").forward(request, response);
        }
    }
    
    // Add a method to process uploaded files
    private String processUploadedFile(HttpServletRequest request, Part filePart) throws IOException {
        // Get the upload directory path
        String applicationPath = request.getServletContext().getRealPath("");
        String uploadPath = applicationPath + File.separator + "images" + File.separator + UPLOAD_DIR;
        
        // Create the upload directory if it doesn't exist
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }
        
        // Get the submitted file name
        String fileName = getSubmittedFileName(filePart);
        
        // Generate a unique file name to prevent overwriting
        String fileExtension = "";
        if (fileName.contains(".")) {
            fileExtension = fileName.substring(fileName.lastIndexOf("."));
        }
        String uniqueFileName = UUID.randomUUID().toString() + fileExtension;
        
        // Save the file
        try (InputStream input = filePart.getInputStream()) {
            Path filePath = Paths.get(uploadPath, uniqueFileName);
            Files.copy(input, filePath, StandardCopyOption.REPLACE_EXISTING);
        }
        
        // Return the relative path to the saved file
        return "/images/" + UPLOAD_DIR + "/" + uniqueFileName;
    }
    
    private String getSubmittedFileName(Part part) {
        String contentDisp = part.getHeader("content-disposition");
        String[] items = contentDisp.split(";");
        for (String item : items) {
            if (item.trim().startsWith("filename")) {
                return item.substring(item.indexOf("=") + 2, item.length() - 1);
            }
        }
        return "";
    }

    private void deleteBook(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String isbn = request.getParameter("isbn");
        
        if (isbn == null || isbn.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/admin/books");
            return;
        }
        
        Book book = bookService.getBookByIsbn(isbn);
        
        if (book != null) {
            // Delete the book cover image if it exists
            if (book.getCoverImage() != null && !book.getCoverImage().isEmpty()) {
                try {
                    String applicationPath = request.getServletContext().getRealPath("");
                    String imagePath = applicationPath + book.getCoverImage().replace("/", File.separator);
                    File imageFile = new File(imagePath);
                    if (imageFile.exists()) {
                        imageFile.delete();
                    }
                } catch (Exception e) {
                    // Log the error but continue with book deletion
                    e.printStackTrace();
                }
            }
            
            // Remove the book from inventory
            bookService.removeBook(book);
        }
        
        response.sendRedirect(request.getContextPath() + "/admin/books?deleted=true");
    }

    private void addBooksInBulk(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // This would typically come from a form or file upload
        // For demonstration, we'll create a few sample books
        List<Book> booksToAdd = new ArrayList<>();

        // Create sample books
        booksToAdd.add(new Book(
                "9780321751041-" + System.currentTimeMillis(),
                "Data Structures and Algorithms",
                "Robert Sedgewick",
                79.99,
                4.8,
                10,
                "Computer Science",
                "A comprehensive guide to data structures and algorithms"
        ));

        booksToAdd.add(new Book(
                "9780262033848-" + System.currentTimeMillis(),
                "Introduction to Algorithms",
                "Thomas H. Cormen",
                89.99,
                4.6,
                6,
                "Computer Science",
                "A comprehensive introduction to algorithms"
        ));

        // Add books in bulk using the LinkedList's dynamic nature
        BookService bookService = new BookService();
        bookService.addBooksInBulk(booksToAdd);

        // Redirect to the book list page
        request.setAttribute("message", "Added " + booksToAdd.size() + " books successfully!");
        listBooks(request, response);
    }

    private void listBooks(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/admin/books");
    }
}
