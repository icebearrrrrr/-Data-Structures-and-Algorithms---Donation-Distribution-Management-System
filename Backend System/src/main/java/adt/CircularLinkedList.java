/*
Author: SOO ZHI WEI
*/
package adt;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Comparator;
import entity.Donation;

/**
 * CircularLinkedList.java
 * 
 * A generic circular linked list implementation where the last node points 
 * to the first. Supports adding, removing, and accessing elements in a 
 * circular manner. Implements `ListInterface` and `Iterable`.
 * 
 * Updated to implement set-like behavior, preventing duplicates by updating 
 * existing entries rather than adding new ones.
 *
 * Author: SOO ZHI WEI
 * @param <T> Generic type for the list
 */
public class CircularLinkedList<T> implements ListInterface<T>, Iterable<T> {

    private Node<T> lastNode; // Points to the last node of the list
    private int numberOfEntries; // Number of entries in the list

    public CircularLinkedList() {
        lastNode = null;
        numberOfEntries = 0;
    }

    @Override
    public boolean add(T newEntry) {
        if (contains(newEntry)) {
            // If the entry already exists, merge it instead of adding a new node
            Node<T> existingNode = findNode(newEntry);
            if (existingNode != null) {
                mergeEntries(existingNode.getData(), newEntry);
                return true;
            }
        } else {
            // If it doesn't exist, add as a new node
            Node<T> newNode = new Node<>(newEntry);
            if (isEmpty()) {
                newNode.setNext(newNode); // The new node points to itself
                lastNode = newNode; // lastNode points to the new node
            } else {
                newNode.setNext(lastNode.getNext()); // New node points to the first node
                lastNode.setNext(newNode); // Last node points to the new node
                lastNode = newNode; // New node becomes the last node
            }
            numberOfEntries++;
            return true;
        }
        return false;
    }

    @Override
    public boolean add(int newPosition, T newEntry) {
        if (newPosition >= 1 && newPosition <= numberOfEntries + 1) {
            if (contains(newEntry)) {
                Node<T> existingNode = findNode(newEntry);
                if (existingNode != null) {
                    mergeEntries(existingNode.getData(), newEntry);
                    return true;
                }
            } else {
                Node<T> newNode = new Node<>(newEntry);
                if (newPosition == 1) { // Inserting at the beginning
                    if (isEmpty()) {
                        newNode.setNext(newNode); // The new node points to itself
                        lastNode = newNode;
                    } else {
                        newNode.setNext(lastNode.getNext()); // New node points to the first node
                        lastNode.setNext(newNode); // Last node points to the new node
                    }
                } else {
                    Node<T> nodeBefore = getNodeAt(newPosition - 1);
                    newNode.setNext(nodeBefore.getNext());
                    nodeBefore.setNext(newNode);
                    if (newPosition == numberOfEntries + 1) {
                        lastNode = newNode; // New node becomes the last node
                    }
                }
                numberOfEntries++;
                return true;
            }
        }
        return false;
    }

    @Override
    public T remove(int givenPosition) {
        if (givenPosition >= 1 && givenPosition <= numberOfEntries) {
            T result = null;
            if (givenPosition == 1) { // Removing the first node
                result = lastNode.getNext().getData(); // Data of the first node
                if (lastNode.getNext() == lastNode) { // Only one node in the list
                    lastNode = null;
                } else {
                    lastNode.setNext(lastNode.getNext().getNext());
                }
            } else {
                Node<T> nodeBefore = getNodeAt(givenPosition - 1);
                result = nodeBefore.getNext().getData();
                nodeBefore.setNext(nodeBefore.getNext().getNext());
                if (givenPosition == numberOfEntries) {
                    lastNode = nodeBefore;
                }
            }
            numberOfEntries--;
            return result;
        }
        return null;
    }

    public boolean remove(T entry) {
        if (!isEmpty()) {
            Node<T> currentNode = lastNode.getNext();
            Node<T> previousNode = lastNode;

            for (int i = 1; i <= numberOfEntries; i++) {
                if (currentNode.getData().equals(entry)) {
                    if (currentNode == lastNode.getNext()) { // Removing the first node
                        if (lastNode.getNext() == lastNode) { // Only one node in the list
                            lastNode = null;
                        } else {
                            lastNode.setNext(currentNode.getNext());
                        }
                    } else {
                        previousNode.setNext(currentNode.getNext());
                        if (currentNode == lastNode) {
                            lastNode = previousNode;
                        }
                    }
                    numberOfEntries--;
                    return true;
                }
                previousNode = currentNode;
                currentNode = currentNode.getNext();
            }
        }
        return false;
    }

    @Override
    public void clear() {
        lastNode = null;
        numberOfEntries = 0;
    }

    @Override
    public boolean replace(int givenPosition, T newEntry) {
        if (givenPosition >= 1 && givenPosition <= numberOfEntries) {
            Node<T> desiredNode = getNodeAt(givenPosition);
            desiredNode.setData(newEntry);
            return true;
        }
        return false;
    }

    @Override
    public T getEntry(int givenPosition) {
        if (givenPosition >= 1 && givenPosition <= numberOfEntries) {
            return getNodeAt(givenPosition).getData();
        }
        return null;
    }

    @Override
    public boolean contains(T anEntry) {
        Node<T> currentNode = lastNode != null ? lastNode.getNext() : null;
        for (int i = 1; i <= numberOfEntries; i++) {
            if (currentNode.getData().equals(anEntry)) {
                return true;
            }
            currentNode = currentNode.getNext();
        }
        return false;
    }

    @Override
    public int getNumberOfEntries() {
        return numberOfEntries;
    }

    @Override
    public boolean isEmpty() {
        return lastNode == null;
    }

    @Override
    public boolean isFull() {
        return false; // Linked list is never full
    }

    @Override
    public Iterator<T> iterator() {
        return new CircularLinkedListIterator();
    }

    private Node<T> getNodeAt(int givenPosition) {
        Node<T> currentNode = lastNode.getNext(); // Start at the first node
        for (int i = 1; i < givenPosition; i++) {
            currentNode = currentNode.getNext();
        }
        return currentNode;
    }

    private Node<T> findNode(T entry) {
        Node<T> currentNode = lastNode != null ? lastNode.getNext() : null;
        for (int i = 1; i <= numberOfEntries; i++) {
            if (currentNode.getData().equals(entry)) {
                return currentNode;
            }
            currentNode = currentNode.getNext();
        }
        return null;
    }

    private void mergeEntries(T existingEntry, T newEntry) {
        if (existingEntry instanceof Donation && newEntry instanceof Donation) {
            // Cast the entries to Donation for merging
            Donation existingDonation = (Donation) existingEntry;
            Donation newDonation = (Donation) newEntry;

            // Check if the category and subcategory match
            if (existingDonation.getCategory().equals(newDonation.getCategory()) &&
                existingDonation.getSubCategory().equals(newDonation.getSubCategory())) {

                // Merge cash amounts
                existingDonation.setCashAmount(existingDonation.getCashAmount() + newDonation.getCashAmount());

                // Merge items from the new donation into the existing donation
                CircularLinkedList<Donation.Item> newItems = newDonation.getItems();
                for (Donation.Item item : newItems) {
                    existingDonation.addItem(item.getItemName(), item.getQuantity(), item.getSubCategory());
                }
            } else {
                throw new IllegalArgumentException("Donations do not match in category or subcategory");
            }
        } else {
            throw new UnsupportedOperationException("Merging not supported for this type");
        }
    }
    
    public void addSorted(T newEntry, Comparator<T> comparator) {
        if (isEmpty()) {
            add(newEntry);
            return;
        }

        Node<T> newNode = new Node<>(newEntry);
        Node<T> currentNode = lastNode.getNext();
        Node<T> previousNode = lastNode;

        do {
            if (comparator.compare(newEntry, currentNode.getData()) <= 0) {
                newNode.setNext(currentNode);
                previousNode.setNext(newNode);
                if (currentNode == lastNode.getNext()) {
                    lastNode = newNode;
                }
                return;
            }
            previousNode = currentNode;
            currentNode = currentNode.getNext();
        } while (currentNode != lastNode.getNext());

        // Add newNode at the end if it's greater than all existing nodes
        previousNode.setNext(newNode);
        newNode.setNext(lastNode.getNext());
        lastNode = newNode;
    }

    private class CircularLinkedListIterator implements Iterator<T> {

        private Node<T> currentNode;
        private int index;

        public CircularLinkedListIterator() {
            currentNode = (lastNode != null) ? lastNode.getNext() : null;
            index = 0;
        }

        @Override
        public boolean hasNext() {
            return index < numberOfEntries;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T data = currentNode.getData();
            currentNode = currentNode.getNext();
            index++;
            return data;
        }
    }

    private static class Node<T> {
        private T data;
        private Node<T> next;

        public Node(T data) {
            this.data = data;
            this.next = null;
        }

        public T getData() {
            return data;
        }

        public void setData(T data) {
            this.data = data;
        }

        public Node<T> getNext() {
            return next;
        }

        public void setNext(Node<T> next) {
            this.next = next;
        }
    }

    @Override
    public boolean update(T existingEntry, T newEntry) {
        if (existingEntry instanceof Donation && newEntry instanceof Donation) {
            // Cast the entries to Donation for updating
            Donation existingDonation = (Donation) existingEntry;
            Donation newDonation = (Donation) newEntry;

            // Check if the category and subcategory match
            if (existingDonation.getCategory().equals(newDonation.getCategory()) &&
                existingDonation.getSubCategory().equals(newDonation.getSubCategory())) {

                // Update cash amount
                existingDonation.setCashAmount(newDonation.getCashAmount());

                // Update items from the new donation into the existing donation
                CircularLinkedList<Donation.Item> newItems = newDonation.getItems();
                for (Donation.Item item : newItems) {
                    existingDonation.addItem(item.getItemName(), item.getQuantity(), item.getSubCategory());
                }

                return true; // Update was successful
            } else {
                throw new IllegalArgumentException("Donations do not match in category or subcategory");
            }
        } else {
            throw new UnsupportedOperationException("Updating not supported for this type");
        }
    }

    public T get(int index) {
        if (index >= 0 && index < numberOfEntries) {
            Node<T> currentNode = lastNode.getNext(); // Start at the first node
            for (int i = 0; i < index; i++) {
                currentNode = currentNode.getNext();
            }
            return currentNode.getData();
        }
        throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + numberOfEntries);
    }

    public T set(int index, T element) {
        if (index >= 0 && index < numberOfEntries) {
            Node<T> currentNode = lastNode.getNext(); // Start at the first node
            for (int i = 0; i < index; i++) {
                currentNode = currentNode.getNext();
            }
            T oldData = currentNode.getData();
            currentNode.setData(element);
            return oldData;
        }
        throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + numberOfEntries);
    }
    
    public int size() {
        return numberOfEntries;
    }
}