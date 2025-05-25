package com.bookstore.service;

import com.bookstore.datastructure.LinkedList;
import com.bookstore.model.Book;
import com.bookstore.model.Order;
import com.bookstore.model.User;
import com.bookstore.util.TextFileDatabase;
import com.bookstore.util.TextFileDatabase.FileChangeListener;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for managing orders in the system.
 */
public class OrderService implements FileChangeListener {
    private static final String ORDERS_FILE = "orders.txt";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    
    private LinkedList<Order> orders;
    private BookService bookService;
    private UserService userService;

    /**
     * Constructor to initialize the order service.
     * @param bookService The book service to use
     * @param userService The user service to use
     */
    public OrderService(BookService bookService, UserService userService) {
        this.bookService = bookService;
        this.userService = userService;
        this.orders = new LinkedList<>();
        
        loadOrders();
        TextFileDatabase.addFileChangeListener(ORDERS_FILE, this);
    }
    
    @Override
    public void onFileChanged(String fileName) {
        if (fileName.equals(ORDERS_FILE)) {
            loadOrders();
        }
    }
    
    private void loadOrders() {
        List<String> lines = TextFileDatabase.readLines(ORDERS_FILE);
        orders.clear();
        
        for (String line : lines) {
            String[] parts = line.split("\\|");
            if (parts.length >= 6) {
                Order order = new Order();
                order.setOrderId(parts[0]);
                order.setUserId(parts[1]);
                order.setOrderDate(LocalDateTime.parse(parts[2], DATE_FORMATTER));
                order.setTotalAmount(Double.parseDouble(parts[3]));
                order.setStatus(parts[4]);
                
                // Parse order items
                String[] itemStrings = parts[5].split(";");
                List<Order.OrderItem> items = new ArrayList<>();
                for (String itemStr : itemStrings) {
                    String[] itemParts = itemStr.split("\\|");
                    if (itemParts.length >= 4) {
                        Order.OrderItem item = new Order.OrderItem(
                            itemParts[0], // ISBN
                            itemParts[1], // Title
                            Double.parseDouble(itemParts[2]), // Price
                            Integer.parseInt(itemParts[3]) // Quantity
                        );
                        items.add(item);
                    }
                }
                order.setItems(items);
                
                orders.add(order);
            }
        }
    }
    
    private void saveOrders() {
        List<String> lines = orders.toList().stream()
            .map(order -> {
                // Convert order items to string format
                String itemsStr = order.getItems().stream()
                    .map(item -> String.format("%s|%s|%.2f|%d",
                        item.getIsbn(),
                        item.getTitle(),
                        item.getPrice(),
                        item.getQuantity()))
                    .collect(Collectors.joining(";"));
                
                return String.format("%s|%s|%s|%.2f|%s|%s",
                    order.getOrderId(),
                    order.getUserId(),
                    order.getOrderDate().format(DATE_FORMATTER),
                    order.getTotalAmount(),
                    order.getStatus(),
                    itemsStr);
            })
            .collect(Collectors.toList());
        
        TextFileDatabase.writeLines(ORDERS_FILE, lines);
    }
    
    public Order createOrder(String userId, String[] isbns, int[] quantities) {
        User user = userService.getUserById(userId);
        if (user == null) {
            return null;
        }

        Order order = new Order(userId);

        for (int i = 0; i < isbns.length; i++) {
            String isbn = isbns[i];
            int quantity = quantities[i];

            Book book = bookService.getBookByIsbn(isbn);
            if (book == null || !book.decreaseQuantity(quantity)) {
                // If the book doesn't exist or there's not enough quantity, cancel the order
                for (int j = 0; j < i; j++) {
                    Book previousBook = bookService.getBookByIsbn(isbns[j]);
                    previousBook.increaseQuantity(quantities[j]);
                }
                return null;
            }

            order.addItem(book, quantity);
            bookService.recordSale(isbn, quantity);
        }

        orders.add(order);
        userService.addOrderToUser(userId, order.getOrderId());
        saveOrders();

        return order;
    }
    
    public List<Order> getAllOrders() {
        List<Order> orderList = new ArrayList<>();
        for (Order order : orders) {
            orderList.add(order);
        }
        return orderList;
    }
    
    public List<Order> getOrdersByUserId(String userId) {
        List<Order> userOrders = new ArrayList<>();
        
        for (Order order : orders) {
            if (order.getUserId().equals(userId)) {
                userOrders.add(order);
            }
        }
        
        return userOrders;
    }
    
    public Order getOrderById(String orderId) {
        for (Order order : orders) {
            if (order.getOrderId().equals(orderId)) {
                return order;
            }
        }
        return null;
    }
    
    public boolean updateOrderStatus(String orderId, String status) {
        Order order = getOrderById(orderId);
        if (order != null) {
            order.setStatus(status);
            saveOrders();
            return true;
        }
        return false;
    }
    
    public int getTotalOrders() {
        return orders.size();
    }
    
    public List<Order> getNewOrders() {
        List<Order> newOrders = new ArrayList<>();
        
        for (Order order : orders) {
            if (order.getStatus().equals("Pending")) {
                newOrders.add(order);
            }
        }
        
        return newOrders;
    }
    
    public boolean deleteOrder(String orderId) {
        try {
            Order orderToDelete = null;
            for (Order order : orders) {
                if (order.getOrderId().equals(orderId)) {
                    orderToDelete = order;
                    break;
                }
            }
            
            if (orderToDelete != null) {
                orders.remove(orderToDelete);
                userService.removeOrderFromUser(orderToDelete.getUserId(), orderId);
                saveOrders();
                return true;
            }
            
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
