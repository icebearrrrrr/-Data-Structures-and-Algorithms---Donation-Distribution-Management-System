package entity;

import adt.CircularLinkedList;
import java.util.Iterator;

/**
 * Manages and organizes donation items by subcategories.
 * Supports adding, removing, and listing items with critical level alerts.
 * 
 * Author: SOO ZHI WEI
 */
public class Inventory implements Iterable<Inventory.InventoryEntry> {
    private CircularLinkedList<InventoryEntry> inventory; // Correctly initialize inventory
    private CircularLinkedList<Item> criticalItemsHistory; // Maintains a history of items falling below critical levels

    private static Inventory instance;
    
    public Inventory() {
        inventory = new CircularLinkedList<>();
        criticalItemsHistory = new CircularLinkedList<>();
    }
    
    /**
     * Returns the singleton instance of the Inventory class.
     * If no instance exists, a new one is created.
     * 
     * @return the singleton instance of Inventory
     */
    public static synchronized Inventory getInstanceOf() {
        if (instance == null) {
            instance = new Inventory();
        }
        return instance;
    }
    
    @Override
    public Iterator<InventoryEntry> iterator() {
        return inventory.iterator();
    }


    /**
     * Adds an item to the inventory under the specified subcategory.
     * If an item with the same name already exists, its quantity is updated.
     * 
     * @param subCategory The subcategory under which the item should be added.
     * @param itemName    The name of the item to add.
     * @param quantity    The quantity of the item to add.
     * @param criticalLevel The critical level below which the item should trigger an alert.
     */
    public void addItem(String subCategory, String itemName, int quantity, int criticalLevel) {
        if (subCategory == null || itemName == null) {
            throw new IllegalArgumentException("Subcategory and item name cannot be null");
        }

        InventoryEntry entry = findEntry(subCategory);

        // Check if the subcategory already exists
        if (entry != null) {
            boolean itemFound = false;

            // Iterate over the items in the entry to find the item by name
            for (Item item : entry.getItems()) {
                if (item.getItemName().equalsIgnoreCase(itemName)) {
                    // Update the existing item quantity and critical level
                    item.setQuantity(item.getQuantity() + quantity);
                    item.setCriticalLevel(criticalLevel);
                    itemFound = true;
                    break;
                }
            }

            // If the item was not found, add a new item to the existing entry
            if (!itemFound) {
                entry.getItems().add(new Item(itemName, quantity, criticalLevel));
            }
        } else {
            // If the subcategory does not exist, create a new entry and add the item
            InventoryEntry newEntry = new InventoryEntry(subCategory);
            newEntry.getItems().add(new Item(itemName, quantity, criticalLevel));
            inventory.add(newEntry);
        }
    }
    
    /**
     * Finds the InventoryEntry for a given subcategory.
     * 
     * @param subCategory The subcategory to find.
     * @return The InventoryEntry corresponding to the subcategory, or null if not found.
     */
    public InventoryEntry findEntry(String subCategory) {
        for (InventoryEntry entry : inventory) {
            if (entry.getSubCategory().equalsIgnoreCase(subCategory)) {
                return entry;
            }
        }
        return null;
    }

    /**
     * Inner class representing an entry in the inventory, containing a subcategory
     * and a list of items belonging to that subcategory.
     */
    public static class InventoryEntry {
        private String subCategory;
        private CircularLinkedList<Item> items;

        public InventoryEntry(String subCategory) {
            this.subCategory = subCategory;
            this.items = new CircularLinkedList<>();
        }

        public String getSubCategory() {
            return subCategory;
        }

        public CircularLinkedList<Item> getItems() {
            return items;
        }
    }
    
    /**
     * Inner class representing an item in the inventory.
     */
    public static class Item {
        private String itemName;
        private int quantity;
        private int criticalLevel;

        public Item(String itemName, int quantity, int criticalLevel) {
            this.itemName = itemName;
            this.quantity = quantity;
            this.criticalLevel = criticalLevel;
        }

        public String getItemName() {
            return itemName;
        }

        public void setItemName(String itemName) {
            this.itemName = itemName;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public int getCriticalLevel() {
            return criticalLevel;
        }

        public void setCriticalLevel(int criticalLevel) {
            this.criticalLevel = criticalLevel;
        }

        public boolean isCritical() {
            return quantity <= criticalLevel;
        }
    }
    
    /**
     * Updates the quantity of an item in the inventory.
     * If the item doesn't exist in the inventory, it will be added.
     *
     * @param subCategory The subcategory where the item belongs.
     * @param itemName    The name of the item.
     * @param quantity    The new quantity of the item.
     */
    public void updateItemQuantity(String subCategory, String itemName, int quantity, int criticalLevel) {
        InventoryEntry entry = findEntry(subCategory);

        if (entry != null) {
            boolean itemFound = false;
            for (Item item : entry.getItems()) {
                if (item.getItemName().equalsIgnoreCase(itemName)) {
                    item.setQuantity(quantity);
                    item.setCriticalLevel(criticalLevel);
                    itemFound = true;
                    break;
                }
            }

            if (!itemFound) {
                entry.getItems().add(new Item(itemName, quantity, criticalLevel));
            }
        } else {
            addItem(subCategory, itemName, quantity, criticalLevel); // Add item if not found
        }
    }
    
    /**
     * Removes an item from the inventory.
     *
     * @param subCategory The subcategory from which to remove the item.
     * @param itemName    The name of the item to remove.
     */
    public void removeItemFromInventory(String subCategory, String itemName) {
        removeItem(subCategory, itemName);
    }
    
    /**
     * Removes an item from the specified subcategory.
     * 
     * @param subCategory The subcategory from which to remove the item.
     * @param itemName    The name of the item to remove.
     */
    public void removeItem(String subCategory, String itemName) {
    System.out.println("Attempting to remove item: " + itemName + " from subcategory: " + subCategory);
    InventoryEntry entry = findEntry(subCategory);
    if (entry != null) {
        CircularLinkedList<Item> items = entry.getItems();
        boolean itemFound = false;

        // Find and remove the item
        for (Item item : items) {
            System.out.println("Checking item: " + item.getItemName());
            if (item.getItemName().equalsIgnoreCase(itemName)) {
                items.remove(item); // Directly remove the item
                itemFound = true;
                break;
            }
        }

        if (itemFound) {
            System.out.println("Item removed. Checking if subcategory is empty...");
            if (items.getNumberOfEntries() == 0) {
                inventory.remove(entry); // Remove the subcategory if empty
                System.out.println("Subcategory is empty and has been removed.");
            }
        } else {
            System.out.println("Item not found.");
        }
    } else {
        System.out.println("Subcategory not found.");
    }
}
    
    public void remove(InventoryEntry entry) {
        inventory.remove(entry);
    }

    /**
     * Lists all items in the inventory, categorized by subcategory.
     * Critical-level items are flagged, and high-demand items are displayed.
     */
    public void listInventory() {
        if (inventory.getNumberOfEntries() == 0) {
            System.out.println("Inventory is empty.");
            return;
        }

        // Loop through all inventory entries and list their items
        for (InventoryEntry entry : inventory) {
            System.out.println("Subcategory: " + entry.getSubCategory());
            boolean hasItems = false;
            for (Item item : entry.getItems()) {
                if (item.getQuantity() > 0) {
                    String criticalMessage = item.isCritical() ? " [CRITICAL LEVEL]" : "";
                    System.out.println(" - " + item.getItemName() + " (Quantity: " + item.getQuantity() + ")" + criticalMessage);
                    hasItems = true;
                }
            }
            if (!hasItems) {
                System.out.println(" - No items in this subcategory.");
            }
        }
    }
    
    public CircularLinkedList<Item> getCriticalItemsHistory() {
        return criticalItemsHistory;
    }
}