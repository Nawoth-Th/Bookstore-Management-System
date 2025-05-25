package com.bookstore.util;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * Utility class for handling text file database operations with real-time updates.
 */
public class TextFileDatabase {
    private static final String DATA_DIR = System.getProperty("user.home") + "/bookstore_data/text";
    private static final Map<String, ReentrantReadWriteLock> fileLocks = new ConcurrentHashMap<>();
    private static final Map<String, Long> lastModifiedTimes = new ConcurrentHashMap<>();
    private static final Map<String, List<FileChangeListener>> fileListeners = new ConcurrentHashMap<>();
    private static final Map<String, WatchService> watchServices = new ConcurrentHashMap<>();
    private static final ExecutorService executorService = Executors.newCachedThreadPool();
    
    static {
        // Create data directory if it doesn't exist
        try {
            Files.createDirectories(Paths.get(DATA_DIR));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Interface for file change listeners.
     */
    public interface FileChangeListener {
        void onFileChanged(String fileName);
    }
    
    /**
     * Gets the full path for a database file.
     * @param fileName The name of the file
     * @return The full path to the file
     */
    public static String getFilePath(String fileName) {
        return DATA_DIR + "/" + fileName;
    }
    
    /**
     * Reads all lines from a file.
     * @param fileName The name of the file to read
     * @return List of lines from the file
     */
    public static List<String> readLines(String fileName) {
        String filePath = getFilePath(fileName);
        ReentrantReadWriteLock.ReadLock readLock = getFileLock(fileName).readLock();
        
        try {
            readLock.lock();
            if (!Files.exists(Paths.get(filePath))) {
                return new ArrayList<>();
            }
            return Files.readAllLines(Paths.get(filePath));
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        } finally {
            readLock.unlock();
        }
    }
    
    /**
     * Writes lines to a file.
     * @param fileName The name of the file to write to
     * @param lines The lines to write
     */
    public static void writeLines(String fileName, List<String> lines) {
        String filePath = getFilePath(fileName);
        ReentrantReadWriteLock.WriteLock writeLock = getFileLock(fileName).writeLock();
        
        try {
            writeLock.lock();
            Files.write(Paths.get(filePath), lines);
            updateLastModifiedTime(fileName);
            notifyFileChangeListeners(fileName);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            writeLock.unlock();
        }
    }
    
    /**
     * Appends a line to a file.
     * @param fileName The name of the file to append to
     * @param line The line to append
     */
    public static void appendLine(String fileName, String line) {
        String filePath = getFilePath(fileName);
        ReentrantReadWriteLock.WriteLock writeLock = getFileLock(fileName).writeLock();
        
        try {
            writeLock.lock();
            Files.write(Paths.get(filePath), (line + System.lineSeparator()).getBytes(), 
                       StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            updateLastModifiedTime(fileName);
            notifyFileChangeListeners(fileName);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            writeLock.unlock();
        }
    }
    
    /**
     * Deletes a line from a file.
     * @param fileName The name of the file
     * @param lineToDelete The line to delete
     */
    public static void deleteLine(String fileName, String lineToDelete) {
        String filePath = getFilePath(fileName);
        ReentrantReadWriteLock.WriteLock writeLock = getFileLock(fileName).writeLock();
        
        try {
            writeLock.lock();
            List<String> lines = Files.readAllLines(Paths.get(filePath));
            lines.removeIf(line -> line.equals(lineToDelete));
            Files.write(Paths.get(filePath), lines);
            updateLastModifiedTime(fileName);
            notifyFileChangeListeners(fileName);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            writeLock.unlock();
        }
    }
    
    /**
     * Updates a line in a file.
     * @param fileName The name of the file
     * @param oldLine The line to replace
     * @param newLine The new line
     */
    public static void updateLine(String fileName, String oldLine, String newLine) {
        String filePath = getFilePath(fileName);
        ReentrantReadWriteLock.WriteLock writeLock = getFileLock(fileName).writeLock();
        
        try {
            writeLock.lock();
            List<String> lines = Files.readAllLines(Paths.get(filePath));
            int index = lines.indexOf(oldLine);
            if (index != -1) {
                lines.set(index, newLine);
                Files.write(Paths.get(filePath), lines);
                updateLastModifiedTime(fileName);
                notifyFileChangeListeners(fileName);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            writeLock.unlock();
        }
    }
    
    /**
     * Adds a file change listener.
     * @param fileName The name of the file to monitor
     * @param listener The listener to add
     */
    public static void addFileChangeListener(String fileName, FileChangeListener listener) {
        fileListeners.computeIfAbsent(fileName, k -> new ArrayList<>()).add(listener);
        startFileMonitoring(fileName);
    }
    
    /**
     * Removes a file change listener.
     * @param fileName The name of the file
     * @param listener The listener to remove
     */
    public static void removeFileChangeListener(String fileName, FileChangeListener listener) {
        List<FileChangeListener> listeners = fileListeners.get(fileName);
        if (listeners != null) {
            listeners.remove(listener);
            if (listeners.isEmpty()) {
                stopFileMonitoring(fileName);
            }
        }
    }
    
    private static ReentrantReadWriteLock getFileLock(String fileName) {
        return fileLocks.computeIfAbsent(fileName, k -> new ReentrantReadWriteLock());
    }
    
    private static void updateLastModifiedTime(String fileName) {
        String filePath = getFilePath(fileName);
        try {
            lastModifiedTimes.put(fileName, Files.getLastModifiedTime(Paths.get(filePath)).toMillis());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private static void startFileMonitoring(String fileName) {
        if (watchServices.containsKey(fileName)) {
            return;
        }
        
        try {
            WatchService watchService = FileSystems.getDefault().newWatchService();
            Path path = Paths.get(DATA_DIR);
            path.register(watchService, StandardWatchEventKinds.ENTRY_MODIFY);
            watchServices.put(fileName, watchService);
            
            executorService.submit(() -> {
                try {
                    while (!Thread.currentThread().isInterrupted()) {
                        WatchKey key = watchService.take();
                        for (WatchEvent<?> event : key.pollEvents()) {
                            Path changedFile = (Path) event.context();
                            if (changedFile.toString().equals(fileName)) {
                                notifyFileChangeListeners(fileName);
                            }
                        }
                        key.reset();
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private static void stopFileMonitoring(String fileName) {
        WatchService watchService = watchServices.remove(fileName);
        if (watchService != null) {
            try {
                watchService.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    private static void notifyFileChangeListeners(String fileName) {
        List<FileChangeListener> listeners = fileListeners.get(fileName);
        if (listeners != null) {
            for (FileChangeListener listener : listeners) {
                try {
                    listener.onFileChanged(fileName);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    /**
     * Shuts down the file monitoring service.
     */
    public static void shutdown() {
        for (WatchService watchService : watchServices.values()) {
            try {
                watchService.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        watchServices.clear();
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(5, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
        }
    }
} 