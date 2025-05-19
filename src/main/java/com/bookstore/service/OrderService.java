package com.bookstore.service;

import com.bookstore.datastructure.LinkedList;
import com.bookstore.model.Book;
import com.bookstore.model.Order;
import com.bookstore.model.User;
import com.bookstore.util.FileUtil;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Service class for managing orders in the system.
 */
public class OrderService {
    private static final String ORDERS_FILE = FileUtil.getDataDirectory() + File.separator + "orders.dat";
    
    private LinkedList<Order> orders;
    private BookService bookService;
    private UserService userService;

    /**
     * Constructor to initialize the order service.
     * @param bookService The book service to use
     * @param userService The user service to use
     */
    @SuppressWarnings("unchecked")
    public OrderService(BookService bookService, UserService userService) {
        this.bookService = bookService;
        this.userService = userService;
        
        try {
            // Load orders from file
            Object ordersObj = FileUtil.readObject(ORDERS_FILE);
            if (ordersObj != null && ordersObj instanceof LinkedList) {
                orders = (LinkedList<Order>) ordersObj;
            } else {
                orders = new LinkedList<>();
                saveOrders(); // Save the empty orders list to file
            }
        } catch (Exception e) {
            // If there's an error, initialize with an empty collection
            orders = new LinkedList<>();
            e.printStackTrace();
        }
    }

    /**
     * Creates a new order for a user.
     * @param userId The ID of the user placing the order
     * @param isbns An array of ISBNs for the books in the order
     * @param quantities An array of quantities for the books in the order
     * @return The created order, or null if the order could not be created
     */
    public Order createOrder(String userId, String[] isbns, int[] quantities) {
        User user = userService.getUserById(userId);
        if (user == null) {
            return null; // User must exist to create an order
        }

        // Create a new order
        Order order = new Order(userId);

        // Add items to the order
        for (int i = 0; i < isbns.length; i++) {
            String isbn = isbns[i];
            int quantity = quantities[i];

            Book book = bookService.getBookByIsbn(isbn);
            if (book == null || !book.decreaseQuantity(quantity)) {
                // If the book doesn't exist or there's not enough quantity, cancel the order
                // Restore quantities for books that were already processed
                for (int j = 0; j < i; j++) {
                    Book previousBook = bookService.getBookByIsbn(isbns[j]);
                    previousBook.increaseQuantity(quantities[j]);
                }
                return null;
            }

            order.addItem(book, quantity);
            bookService.recordSale(isbn, quantity);
        }

        // Add the order to the list and to the user's order history
        orders.add(order);
        userService.addOrderToUser(userId, order.getOrderId());
        saveOrders();

        return order;
    }

    /**
     * Gets all orders in the system.
     * @return A list of all orders
     */
    public List<Order> getAllOrders() {
        List<Order> orderList = new ArrayList<>();
        for (Order order : orders) {
            orderList.add(order);
        }
        return orderList;
    }

    /**
     * Gets all orders for a specific user.
     * @param userId The ID of the user
     * @return A list of orders for the user
     */
    public List<Order> getOrdersByUserId(String userId) {
        List<Order> userOrders = new ArrayList<>();
        
        for (Order order : orders) {
            if (order.getUserId().equals(userId)) {
                userOrders.add(order);
            }
        }
        
        return userOrders;
    }

    /**
     * Gets an order by its ID.
     * @param orderId The ID of the order
     * @return The order with the specified ID, or null if not found
     */
    public Order getOrderById(String orderId) {
        for (Order order : orders) {
            if (order.getOrderId().equals(orderId)) {
                return order;
            }
        }
        return null;
    }

    /**
     * Updates the status of an order.
     * @param orderId The ID of the order
     * @param status The new status
     * @return true if the order was found and updated, false otherwise
     */
    public boolean updateOrderStatus(String orderId, String status) {
        Order order = getOrderById(orderId);
        if (order != null) {
            order.setStatus(status);
            saveOrders();
            return true;
        }
        return false;
    }

    /**
     * Gets the total number of orders in the system.
     * @return The total number of orders
     */
    public int getTotalOrders() {
        return orders.size();
    }

    /**
     * Gets all new orders (with status "Pending").
     * @return A list of new orders
     */
    public List<Order> getNewOrders() {
        List<Order> newOrders = new ArrayList<>();
        
        for (Order order : orders) {
            if (order.getStatus().equals("Pending")) {
                newOrders.add(order);
            }
        }
        
        return newOrders;
    }

    /**
     * Saves the orders to file.
     */
    private void saveOrders() {
        try {
            FileUtil.writeObject(orders, ORDERS_FILE);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
