
/*
Author: SOO ZHI WEI
*/
package entity;

import adt.CircularLinkedList;
import java.util.Iterator;

/**
 * Manages and organizes donation items by subcategories.
 * Provides methods to add, remove, and list items, with alerts for critical levels and high-demand items.
 * 
 * Author: SOO ZHI WEI
 */
public class Inventory implements Iterable<Inventory.InventoryEntry> {
    private CircularLinkedList<InventoryEntry> inventory; // Correctly initialize inventory
    private CircularLinkedList<Item> criticalItemsHistory; // Maintains a history of items falling below critical levels

    public Inventory() {
        inventory = new CircularLinkedList<>();
        criticalItemsHistory = new CircularLinkedList<>();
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
        if (entry != null) {
            boolean itemFound = false;
            for (Item item : entry.getItems()) {
                if (item.getItemName().equalsIgnoreCase(itemName)) {
                    item.setQuantity(item.getQuantity() + quantity);
                    item.setCriticalLevel(criticalLevel);
                    itemFound = true;
                    break;
                }
            }
            if (!itemFound) {
                entry.getItems().add(new Item(itemName, quantity, criticalLevel));
            }
        } else {
            InventoryEntry newEntry = new InventoryEntry(subCategory);
            newEntry.getItems().add(new Item(itemName, quantity, criticalLevel));
            inventory.add(newEntry);
        }
        checkCriticalItems(); // Perform critical item check after adding an item
    }

    /**
     * Removes an item from the specified subcategory.
     * 
     * @param subCategory The subcategory from which to remove the item.
     * @param itemName    The name of the item to remove.
     */
    public void removeItem(String subCategory, String itemName) {
        InventoryEntry entry = findEntry(subCategory);
        if (entry != null) {
            CircularLinkedList<Item> items = entry.getItems();
            Iterator<Item> iterator = items.iterator();
            while (iterator.hasNext()) {
                Item item = iterator.next();
                if (item.getItemName().equalsIgnoreCase(itemName)) {
                    iterator.remove(); // Safely remove the item
                    if (items.getNumberOfEntries() == 0) {
                        inventory.remove(entry); // Remove the subcategory if empty
                    }
                    return;
                }
            }
        }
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

        listCriticalHighDemandItems(); // Display high-demand items in critical condition
    }

    /**
     * Finds the InventoryEntry for a given subcategory.
     * 
     * @param subCategory The subcategory to find.
     * @return The InventoryEntry corresponding to the subcategory, or null if not found.
     */
    private InventoryEntry findEntry(String subCategory) {
        for (InventoryEntry entry : inventory) {
            if (entry.getSubCategory().equalsIgnoreCase(subCategory)) {
                return entry;
            }
        }
        return null;
    }

    /**
     * Adds an item from a Donation object to the inventory.
     * 
     * @param subCategory The subcategory under which the item should be added.
     * @param item The item to add.
     * @param criticalLevel The critical level below which the item should trigger an alert.
     */
    public void addItem(String subCategory, Donation.Item item, int criticalLevel) {
        if (subCategory == null || item == null) {
            throw new IllegalArgumentException("Subcategory and item cannot be null");
        }

        InventoryEntry entry = findEntry(subCategory);
        if (entry != null) {
            boolean itemFound = false;
            for (Item existingItem : entry.getItems()) {
                if (existingItem.getItemName().equalsIgnoreCase(item.getItemName())) {
                    existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
                    existingItem.setCriticalLevel(criticalLevel);
                    itemFound = true;
                    break;
                }
            }
            if (!itemFound) {
                entry.getItems().add(new Item(item.getItemName(), item.getQuantity(), criticalLevel));
            }
        } else {
            InventoryEntry newEntry = new InventoryEntry(subCategory);
            newEntry.getItems().add(new Item(item.getItemName(), item.getQuantity(), criticalLevel));
            inventory.add(newEntry);
        }
        checkCriticalItems();
    }
    
    /**
     * Checks for items that are below their critical level and prints an alert.
     * Also maintains a history of items falling below critical levels.
     */
    private void checkCriticalItems() {
        criticalItemsHistory.clear(); // Clear the history before adding current critical items

        for (InventoryEntry entry : inventory) {
            for (Item item : entry.getItems()) {
                if (item.isCritical()) {
                    System.out.println("ALERT: The item '" + item.getItemName() + "' in subcategory '" + entry.getSubCategory() +
                            "' is at a critical level (Quantity: " + item.getQuantity() + ", Critical Level: " + item.getCriticalLevel() + ")");
                    criticalItemsHistory.add(item);
                }
            }
        }
    }

    /**
     * Lists high-demand items that are currently at or below their critical level.
     */
    private void listCriticalHighDemandItems() {
        System.out.println("\nHigh-Demand Items at Critical Level:");
        if (criticalItemsHistory.getNumberOfEntries() == 0) {
            System.out.println("No high-demand items at critical level.");
            return;
        }

        CircularLinkedList<Item> highDemandItems = new CircularLinkedList<>();
        for (Item item : criticalItemsHistory) {
            if (!highDemandItemsContains(highDemandItems, item)) {
                highDemandItems.add(item);
            }
        }

        for (Item item : highDemandItems) {
            System.out.println(" - " + item.getItemName() + " (Quantity: " + item.getQuantity() +
                    ", Critical Level: " + item.getCriticalLevel() + ")");
        }
    }

    /**
     * Checks if the high-demand list already contains the item.
     * 
     * @param list The list to check.
     * @param item The item to check.
     * @return true if the list contains the item, false otherwise.
     */
    private boolean highDemandItemsContains(CircularLinkedList<Item> list, Item item) {
        for (Item i : list) {
            if (i.getItemName().equalsIgnoreCase(item.getItemName())) {
                return true;
            }
        }
        return false;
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
}