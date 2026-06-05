/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template



Author: TERRANCE TAI CHENG JU
 */
package adt;

import java.util.NoSuchElementException;
import java.util.function.Predicate;

public class CustomQueue<T> {
    private Node<T> front;
    private Node<T> rear;
    private int size;

    private static class Node<T> {
        T data;
        Node<T> next;

        public Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    public CustomQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void enqueue(T data) {
        Node<T> newNode = new Node<>(data);
        if (rear != null) {
            rear.next = newNode;
        }
        rear = newNode;
        if (front == null) {
            front = rear;
        }
        size++;
    }

    public T dequeue() {
        if (front == null) {
            throw new NoSuchElementException("Queue is empty");
        }
        T data = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return data;
    }

    public T peek() {
        if (front == null) {
            throw new NoSuchElementException("Queue is empty");
        }
        return front.data;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public boolean remove(T data) {
        if (front == null) {
            return false; // Queue is empty
        }

        if (front.data.equals(data)) {
            dequeue();
            return true;
        }

        Node<T> current = front;
        Node<T> previous = null;

        while (current != null && !current.data.equals(data)) {
            previous = current;
            current = current.next;
        }

        if (current == null) {
            return false; // Data not found
        }

        if (previous != null) {
            previous.next = current.next;
        }

        if (current == rear) {
            rear = previous;
        }

        size--;
        return true;
    }

    public boolean removeByPredicate(Predicate<T> predicate) {
        if (front == null) {
            return false; // Queue is empty
        }

        Node<T> current = front;
        Node<T> previous = null;

        while (current != null) {
            if (predicate.test(current.data)) {
                if (current == front) {
                    dequeue(); // Remove front element
                } else {
                    if (previous != null) {
                        previous.next = current.next;
                    }
                    if (current == rear) {
                        rear = previous;
                    }
                    size--;
                }
                return true;
            }
            previous = current;
            current = current.next;
        }

        return false; // Element not found
    }
}
