package adt;

/**
 * CircularLinkedListInterface.java
 * 
 * A generic interface defining basic list operations, with added set-like
 * behavior to prevent duplicate entries.
 * 
 * Author: SOO ZHI WEI
 */
public interface CircularLinkedListInterface<T> {
    
    /**
     * Task: Adds a new entry to the list. If the entry already exists, updates
     * the existing entry instead of adding a duplicate.
     *
     * @param newEntry the object to be added or updated
     * @return true if the addition or update is successful, or false if the list is full
     */
    public boolean add(T newEntry);

    /**
     * Task: Adds a new entry at a specified position within the list. If the 
     * entry already exists, updates the existing entry instead of adding a 
     * duplicate. Entries originally at and above the specified position are 
     * at the next higher position within the list. The list's size is increased by 1.
     *
     * @param newPosition an integer that specifies the desired position of the
     * new entry
     * @param newEntry the object to be added or updated
     * @return true if the addition or update is successful, or false if either the list is
     * full, newPosition < 1, or newPosition > getNumberOfEntries() + 1
     */
    public boolean add(int newPosition, T newEntry);

    /**
     * Task: Updates an existing entry in the list. If the entry does not exist,
     * adds the entry to the list.
     *
     * @param existingEntry the object that exists in the list
     * @param newEntry the new object that should update the existing entry
     * @return true if the update is successful, or false if the list is full
     */
    public boolean update(T existingEntry, T newEntry);

    /**
     * Task: Removes the entry at a given position from the list. Entries
     * originally at positions higher than the given position are at the next
     * lower position within the list, and the list's size is decreased by 1.
     *
     * @param givenPosition an integer that indicates the position of the entry to
     * be removed
     * @return a reference to the removed entry or null, if either the list was
     * empty, givenPosition < 1, or givenPosition > getNumberOfEntries()
     */
    public T remove(int givenPosition);

    /**
     * Task: Removes all entries from the list.
     */
    public void clear();

    /**
     * Task: Replaces the entry at a given position in the list.
     *
     * @param givenPosition an integer that indicates the position of the entry to
     * be replaced
     * @param newEntry the object that will replace the entry at the position
     * givenPosition
     * @return true if the replacement occurs, or false if either the list is
     * empty, givenPosition < 1, or givenPosition > getNumberOfEntries()
     */
    public boolean replace(int givenPosition, T newEntry);

    /**
     * Task: Retrieves the entry at a given position in the list.
     *
     * @param givenPosition an integer that indicates the position of the desired
     * entry
     * @return a reference to the indicated entry or null, if either the list is
     * empty, givenPosition < 1, or givenPosition > getNumberOfEntries()
     */
    public T getEntry(int givenPosition);

    /**
     * Task: Sees whether the list contains a given entry.
     *
     * @param anEntry the object that is the desired entry
     * @return true if the list contains anEntry, or false if not
     */
    public boolean contains(T anEntry);

    /**
     * Task: Gets the number of entries in the list.
     *
     * @return the integer number of entries currently in the list
     */
    public int getNumberOfEntries();

    /**
     * Task: Sees whether the list is empty.
     *
     * @return true if the list is empty, or false if not
     */
    public boolean isEmpty();

    /**
     * Task: Sees whether the list is full.
     *
     * @return true if the list is full, or false if not
     */
    public boolean isFull();
    
    /**
     * Gets the entry at a specific index in the list.
     *
     * @param index the index of the entry to retrieve
     * @return the entry at the specified index
     * @throws IndexOutOfBoundsException if the index is out of bounds
     */
    public T get(int index);

    /**
     * Sets the entry at a specific index in the list.
     *
     * @param index the index where the new entry should be set
     * @param element the new entry to set
     * @return the old entry at the specified index
     * @throws IndexOutOfBoundsException if the index is out of bounds
     */
    public T set(int index, T element);
}