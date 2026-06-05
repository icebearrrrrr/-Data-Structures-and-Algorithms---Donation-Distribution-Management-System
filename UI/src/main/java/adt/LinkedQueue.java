/**
 *
 * @author Terrance Tai Cheng Ju
 */
package adt;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Predicate;

public class LinkedQueue<T> implements QueueInterface<T> {
    private Node front;
    private Node rear;
    private int size;

    private class Node {
        T data;
        Node next;

        public Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    public LinkedQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void enqueue(T data) {
        Node newNode = new Node(data);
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

        Node current = front;
        Node previous = null;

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

        Node current = front;
        Node previous = null;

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
    
    public Iterator<T> getIterator(){
        return new LinkedQueueIterator();
    }
    
    private class LinkedQueueIterator implements Iterator<T>{
        
        private Node currentNode;
        
        public LinkedQueueIterator(){
            currentNode = front;
        }

        @Override
        public boolean hasNext() {
            return currentNode != null;
        }

        @Override
        public T next() {
            if (hasNext()){
                T returnData = currentNode.data;
                currentNode = currentNode.next;
                return returnData;
            }else{
                return null;
            }
        }
        
    }
}
