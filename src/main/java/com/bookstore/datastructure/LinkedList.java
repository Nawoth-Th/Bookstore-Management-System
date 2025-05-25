package com.bookstore.datastructure;

import java.io.Serializable;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Predicate;
import java.util.List;
import java.util.ArrayList;

/**
* Custom implementation of a Linked List data structure.
* This is used to store and manage collections of objects.
* Implements Serializable for file I/O operations and Iterable for enhanced for loop support.
* @param <T> The type of elements stored in the list
*/
public class LinkedList<T> implements Serializable, Iterable<T> {
   private static final long serialVersionUID = 1L;
   
   /**
    * Node class for the linked list.
    * Each node contains data and a reference to the next node.
    */
   private class Node implements Serializable {
       private static final long serialVersionUID = 1L;
       
       T data;
       Node next;

       Node(T data) {
           this.data = data;
           this.next = null;
       }
   }

   private Node head;
   private Node tail;
   private int size;

   /**
    * Constructor to create an empty linked list.
    */
   public LinkedList() {
       head = null;
       tail = null;
       size = 0;
   }

   /**
    * Adds an element to the end of the list.
    * @param data The element to add
    */
   public void add(T data) {
       Node newNode = new Node(data);
       
       if (head == null) {
           head = newNode;
           tail = newNode;
       } else {
           tail.next = newNode;
           tail = newNode;
       }
       
       size++;
   }

   /**
    * Adds all elements from the collection to the end of the list.
    * @param collection The collection of elements to add
    */
   public void addAll(Iterable<T> collection) {
       for (T item : collection) {
           add(item);
       }
   }

   /**
    * Removes the first occurrence of the specified element from the list.
    * @param data The element to remove
    * @return true if the element was found and removed, false otherwise
    */
   public boolean remove(T data) {
       if (head == null) {
           return false;
       }

       if (head.data.equals(data)) {
           head = head.next;
           size--;
           if (head == null) {
               tail = null;
           }
           return true;
       }

       Node current = head;
       while (current.next != null && !current.next.data.equals(data)) {
           current = current.next;
       }

       if (current.next != null) {
           if (current.next == tail) {
               tail = current;
           }
           current.next = current.next.next;
           size--;
           return true;
       }

       return false;
   }

   /**
    * Gets the element at the specified index.
    * @param index The index of the element to get
    * @return The element at the specified index
    * @throws IndexOutOfBoundsException if the index is out of range
    */
   public T get(int index) {
       if (index < 0 || index >= size) {
           throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
       }

       Node current = head;
       for (int i = 0; i < index; i++) {
           current = current.next;
       }

       return current.data;
   }

   /**
    * Finds the first element that matches the given predicate.
    * @param predicate The predicate to test elements against
    * @return The first matching element, or null if none found
    */
   public T find(Predicate<T> predicate) {
       for (T item : this) {
           if (predicate.test(item)) {
               return item;
           }
       }
       return null;
   }

   /**
    * Converts the linked list to an array.
    * @return An array containing all elements in the list
    */
   @SuppressWarnings("unchecked")
   public T[] toArray(T[] a) {
       if (a.length < size) {
           // Make a new array of a's runtime type, but with the correct size
           a = (T[]) java.lang.reflect.Array.newInstance(
                   a.getClass().getComponentType(), size);
       }
       
       int i = 0;
       for (Node x = head; x != null; x = x.next) {
           a[i++] = x.data;
       }
       
       if (a.length > size) {
           a[size] = null;
       }
       
       return a;
   }

   /**
    * Gets the size of the list.
    * @return The number of elements in the list
    */
   public int size() {
       return size;
   }

   /**
    * Checks if the list is empty.
    * @return true if the list is empty, false otherwise
    */
   public boolean isEmpty() {
       return size == 0;
   }

   /**
    * Clears the list, removing all elements.
    */
   public void clear() {
       head = null;
       tail = null;
       size = 0;
   }
   
   /**
    * Returns an iterator over the elements in this list.
    * @return an iterator over the elements in this list
    */
   @Override
   public Iterator<T> iterator() {
       return new Iterator<T>() {
           private Node current = head;
           
           @Override
           public boolean hasNext() {
               return current != null;
           }
           
           @Override
           public T next() {
               if (!hasNext()) {
                   throw new NoSuchElementException();
               }
               T data = current.data;
               current = current.next;
               return data;
           }
       };
   }

   /**
    * Converts the linked list to a List.
    * @return A List containing all elements in the list
    */
   public List<T> toList() {
       List<T> list = new ArrayList<>();
       for (T item : this) {
           list.add(item);
       }
       return list;
   }
}
