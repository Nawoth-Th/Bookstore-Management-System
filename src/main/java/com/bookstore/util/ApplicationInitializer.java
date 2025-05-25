package com.bookstore.util;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

/**
 * Application initializer that handles startup and shutdown of the application.
 */
@WebListener
public class ApplicationInitializer implements ServletContextListener {
    
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        // Initialize the data directory
        try {
            String dataDir = System.getProperty("user.home") + "/bookstore_data/text";
            java.nio.file.Files.createDirectories(java.nio.file.Paths.get(dataDir));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        // Clean up resources
        TextFileDatabase.shutdown();
    }
} 