package adt;

import java.util.Iterator;

/**
 * An interface for a singly linked list.
 * Author: CHEW RUI AN
 * 
 * @param <T> the type of elements in this list
 */
public interface SinglyLinkedListInterface<T> extends Iterable<T> {
    /**
     * Adds an element to the end of the list.
     * 
     * @param data the element to add
     */
    void add(T data);

    /**
     * Removes the first occurrence of the specified element from the list.
     * 
     * @param data the element to remove
     */
    void remove(T data);

    /**
     * Returns the head node of the list.
     * 
     * @return the head node
     */
    SinglyLinkedList.Node<T> getHead();

    /**
     * Sets the head node of the list.
     * 
     * @param head the new head node
     */
    void setHead(SinglyLinkedList.Node<T> head);

    /**
     * Returns the number of elements in the list.
     * 
     * @return the size of the list
     */
    int getSize();

    /**
     * Clears all elements from the list.
     */
    void clear();
}
