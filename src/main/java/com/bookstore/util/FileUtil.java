package com.bookstore.util;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for file I/O operations.
 * Updated for Java 22 compatibility.
 */
public class FileUtil {
    
    private static final String DATA_DIR = "bookstore_data";
    
    /**
     * Writes an object to a file.
     * @param object The object to write
     * @param filePath The path of the file to write to
     * @throws IOException If an I/O error occurs
     */
    public static void writeObject(Object object, String filePath) throws IOException {
        Path path = Paths.get(filePath);
        Path parentDir = path.getParent();
        
        // Create parent directories if they don't exist
        if (parentDir != null && !Files.exists(parentDir)) {
            Files.createDirectories(parentDir);
        }
        
        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(path))) {
            oos.writeObject(object);
        }
    }
    
    /**
     * Reads an object from a file.
     * @param filePath The path of the file to read from
     * @return The object read from the file
     * @throws IOException If an I/O error occurs
     * @throws ClassNotFoundException If the class of the serialized object cannot be found
     */
    public static Object readObject(String filePath) throws IOException, ClassNotFoundException {
        Path path = Paths.get(filePath);
        
        if (!Files.exists(path)) {
            return null;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(path))) {
            return ois.readObject();
        }
    }
    
    /**
     * Writes a list of objects to a file.
     * @param objects The list of objects to write
     * @param filePath The path of the file to write to
     * @throws IOException If an I/O error occurs
     */
    public static <T> void writeList(List<T> objects, String filePath) throws IOException {
        Path path = Paths.get(filePath);
        Path parentDir = path.getParent();
        
        // Create parent directories if they don't exist
        if (parentDir != null && !Files.exists(parentDir)) {
            Files.createDirectories(parentDir);
        }
        
        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(path))) {
            oos.writeObject(objects);
        }
    }
    
    /**
     * Reads a list of objects from a file.
     * @param filePath The path of the file to read from
     * @return The list of objects read from the file
     * @throws IOException If an I/O error occurs
     * @throws ClassNotFoundException If the class of the serialized object cannot be found
     */
    @SuppressWarnings("unchecked")
    public static <T> List<T> readList(String filePath) throws IOException, ClassNotFoundException {
        Path path = Paths.get(filePath);
        
        if (!Files.exists(path)) {
            return new ArrayList<>();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(path))) {
            return (List<T>) ois.readObject();
        }
    }
    
    /**
     * Gets the absolute path of the data directory.
     * @return The absolute path of the data directory
     */
    public static String getDataDirectory() {
        // Create a data directory in the user's home directory
        String userHome = System.getProperty("user.home");
        Path dataDir = Paths.get(userHome, DATA_DIR);
        
        // Create the directory if it doesn't exist
        if (!Files.exists(dataDir)) {
            try {
                Files.createDirectories(dataDir);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        
        return dataDir.toString();
    }
}
