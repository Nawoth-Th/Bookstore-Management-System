package com.bookstore.setup;

import com.bookstore.model.Book;
import com.bookstore.model.User;
import com.bookstore.service.BookService;
import com.bookstore.service.UserService;
import com.bookstore.util.FileUtil;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Helper class for initial setup of the bookstore application.
 */
public class SetupHelper {
    
    public static void main(String[] args) {
        System.out.println("Setting up Bookstore Management System...");
        
        // Create data directory
        String dataDir = FileUtil.getDataDirectory();
        System.out.println("Data directory: " + dataDir);
        
        // Initialize services
        BookService bookService = new BookService();
        UserService userService = new UserService();
        
        // Check if data files exist
        Path booksPath = Paths.get(dataDir, "books.dat");
        Path usersPath = Paths.get(dataDir, "users.dat");
        
        if (!Files.exists(booksPath)) {
            System.out.println("Initializing sample books...");
            initializeSampleBooks(bookService);
        } else {
            System.out.println("Books data file already exists.");
        }
        
        if (!Files.exists(usersPath)) {
            System.out.println("Initializing sample users...");
            initializeSampleUsers(userService);
        } else {
            System.out.println("Users data file already exists.");
        }
        
        System.out.println("Setup completed successfully!");
    }
    
    private static void initializeSampleBooks(BookService bookService) {
        // Add sample books
        bookService.addBook(new Book("9780132350884", "Clean Code", "Robert C. Martin", 44.99, 4.7, 10, "Programming", 
                "A handbook of agile software craftsmanship"));
        bookService.addBook(new Book("9780134685991", "Effective Java", "Joshua Bloch", 49.99, 4.8, 15, "Programming", 
                "Best practices for the Java platform"));
        bookService.addBook(new Book("9780596007126", "Head First Design Patterns", "Eric Freeman, Elisabeth Robson", 59.99, 4.6, 8, "Programming", 
                "A brain-friendly guide to design patterns"));
        bookService.addBook(new Book("9781449331818", "Learning JavaScript Design Patterns", "Addy Osmani", 29.99, 4.3, 12, "Programming", 
                "A guide to building better applications"));
        bookService.addBook(new Book("9780596516178", "JavaScript: The Good Parts", "Douglas Crockford", 24.99, 4.5, 20, "Programming", 
                "Unearthing the excellence in JavaScript"));
        bookService.addBook(new Book("9780134757599", "Refactoring", "Martin Fowler", 54.99, 4.9, 5, "Programming", 
                "Improving the design of existing code"));
        bookService.addBook(new Book("9780201633610", "Design Patterns", "Erich Gamma, Richard Helm", 64.99, 4.7, 7, "Programming", 
                "Elements of reusable object-oriented software"));
        bookService.addBook(new Book("9780321751041", "Algorithms", "Robert Sedgewick, Kevin Wayne", 79.99, 4.8, 10, "Programming", 
                "A comprehensive guide to algorithms"));
        bookService.addBook(new Book("9780262033848", "Introduction to Algorithms", "Thomas H. Cormen", 89.99, 4.6, 6, "Programming", 
                "A comprehensive introduction to algorithms"));
        bookService.addBook(new Book("9780321573513", "Patterns of Enterprise Application Architecture", "Martin Fowler", 69.99, 4.5, 4, "Programming", 
                "A guide to enterprise application architecture"));
        
        System.out.println("Sample books added successfully!");
    }
    
    private static void initializeSampleUsers(UserService userService) {
        // Add an admin user
        userService.registerUser(new User("admin1", "admin", "admin123", "admin@bookstore.com", 
                "Admin User", "123 Admin St", true));
        
        // Add some regular users
        userService.registerUser(new User("user1", "john", "john123", "john@example.com", 
                "John Doe", "123 Main St", false));
        userService.registerUser(new User("user2", "jane", "jane123", "jane@example.com", 
                "Jane Smith", "456 Oak Ave", false));
        
        System.out.println("Sample users added successfully!");
    }
}
