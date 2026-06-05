/*
Author: SOO ZHI WEI
*/
package entity;

import adt.CircularLinkedList;
import entity.Donation;
import entity.Donation.Item;

public class Inventoryy {
    private CircularLinkedList<Item> items;
    private final int criticalLevel;

    public Inventoryy(int criticalLevel) {
        this.items = new CircularLinkedList<>();
        this.criticalLevel = criticalLevel;
    }

    /**
     * Adds items from a donation to the inventory. 
     * If an item already exists, it updates the quantity.
     */
    public void addItemsFromDonation(Donation donation) {
        for (Item newItem : donation.getItems()) {
            boolean itemUpdated = false;

            // Update quantity if item already exists
            for (Item existingItem : items) {
                if (existingItem.equals(newItem)) {
                    existingItem.setQuantity(existingItem.getQuantity() + newItem.getQuantity());
                    itemUpdated = true;
                    break;
                }
            }

            // Add new item if not already in inventory
            if (!itemUpdated) {
                items.add(new Item(newItem.getItemName(), newItem.getQuantity(), newItem.getSubCategory()));
            }
        }
    }

    /**
     * Displays the inventory and highlights items below the critical level.
     */
    public void displayInventory() {
        System.out.println("Inventory:");
        for (Item item : items) {
            String status = item.getQuantity() < criticalLevel ? " (Critical)" : "";
            System.out.println(item.getItemName() + ": " + item.getQuantity() + status);
        }
    }

    /**
     * Gets the current quantity of a specific item.
     */
    public int getItemQuantity(String itemName, String subCategory) {
        for (Item item : items) {
            if (item.getItemName().equalsIgnoreCase(itemName) && item.getSubCategory().equalsIgnoreCase(subCategory)) {
                return item.getQuantity();
            }
        }
        return 0; // Item not found
    }
}