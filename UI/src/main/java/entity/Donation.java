package entity;

import adt.CircularLinkedList;

/**
 * Represents a donation including details like donor, category, cash amount, items, date, address, and state.
 *
 * The Donation class handles both cash and item donations. It provides methods to add items, 
 * check donation criteria, and generate a string representation of the donation.
 * 
 * Author: SOO ZHI WEI
 */
public class Donation {
    private String id;
    private String donorName;
    private String category;
    private double cashAmount;
    private CircularLinkedList<Item> items;
    private String donationDate;
    private String subCategory; // "food", "clothes", "others"
    private String streetAddress;
    private String state;
    private String quarter;

    // Constructor for donations including items
    public Donation(String id, String donorName, String category, String subCategory, double cashAmount, 
                    CircularLinkedList<Item> items, String donationDate, String streetAddress, String state) {
        this.id = id;
        this.donorName = donorName;
        this.category = category;
        this.subCategory = subCategory;
        this.cashAmount = cashAmount;
        this.items = items != null ? items : new CircularLinkedList<>(); // Initialize to empty if null
        this.donationDate = donationDate;
        this.streetAddress = streetAddress;
        this.state = state;
    }

    // Constructor for donations without items, using a string to specify items
    public Donation(String id, String donorName, String category, double cashAmount, String items, 
                    String donationDate, String streetAddress, String state) {
        this.id = id;
        this.donorName = donorName;
        this.category = category;
        this.cashAmount = cashAmount;
        this.items = new CircularLinkedList<>();
        setItems(items); // Parse and set items from string
        this.donationDate = donationDate;
        this.streetAddress = streetAddress;
        this.state = state;
    }

    // Inner class representing an Item
    public static class Item {
        private String itemName;
        private int quantity;
        private String subCategory;
        private String category;

        public Item(String itemName, int quantity, String subCategory) {
            this.itemName = itemName;
            this.quantity = quantity;
            this.subCategory = subCategory;
        }

        public String getItemName() {
            return itemName;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public void printCategory() {
            System.out.println(this.category);
        }
        
        public String getSubCategory() {
            return subCategory;
        }

        @Override
        public String toString() {
            return itemName + ": " + quantity;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Item otherItem = (Item) obj;
            return itemName.equalsIgnoreCase(otherItem.itemName) && subCategory.equalsIgnoreCase(otherItem.subCategory);
        }

        @Override
        public int hashCode() {
            return itemName.toLowerCase().hashCode() + subCategory.toLowerCase().hashCode();
        }
    }

    // Helper method to parse items from a String
    private void parseItems(String items) {
        if (items != null && !items.trim().isEmpty()) {
            String[] itemArray = items.split(",");
            for (String item : itemArray) {
                String[] parts = item.split(":");
                String itemName = parts[0].trim();
                int quantity = parts.length > 1 ? Integer.parseInt(parts[1].trim()) : 1; // Default quantity is 1 if not specified
                this.addItem(itemName, quantity, this.subCategory); // Use the current subCategory
            }
        }
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getDonorName() {
        return donorName;
    }

    public String getCategory() {
        return category;
    }

    public double getCashAmount() {
        return cashAmount;
    }

    public CircularLinkedList<Item> getItems() {
        return items;
    }

    public String getDonationDate() {
        return donationDate;
    }

    public String getSubCategory() {
        return subCategory;
    }

    public String getStreetAddress() {
        return streetAddress;
    }

    public String getState() {
        return state;
    }

    // Setters
    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setCashAmount(double cashAmount) {
        this.cashAmount = cashAmount;
    }

    public void setItems(CircularLinkedList<Item> items) {
        this.items = items != null ? items : new CircularLinkedList<>();
    }

    public void setItems(String items) {
        this.items = new CircularLinkedList<>();
        parseItems(items);
    }

    public void setDonationDate(String donationDate) {
        this.donationDate = donationDate;
    }

    public void setSubCategory(String subCategory) {
        this.subCategory = subCategory;
    }
    
    public void setStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
    }

    public void setState(String State) {
        this.state = state;
    }
    
    
    public String getQuarter(){
        return quarter;
    }
    
    public void setQuarter(String quarter) {
        this.quarter = quarter;
    }

    // Method to add items to the donation
    public void addItem(String itemName, int quantity, String subCategory) {
        Item newItem = new Item(itemName, quantity, subCategory);
        for (Item item : items) {
            if (item.equals(newItem)) {
                item.setQuantity(item.getQuantity() + quantity);
                return; // Exit after merging
            }
        }
        items.add(newItem); // Add as a new item if no match found
    }

    // Method to add cash to the donation (if category is "cash")
    public void addCash(double amount) {
        if (this.category.equalsIgnoreCase("cash")) {
            this.cashAmount += amount;
        }
    }

    // Method to check if the donation matches a certain criteria (e.g., donor name)
    public boolean matchesCriteria(String criteria) {
        return donorName.equalsIgnoreCase(criteria) || category.equalsIgnoreCase(criteria);
    }

    // Merge this donation with another donation
    public void mergeWith(Donation other) {
        if (this.category.equals(other.category) && this.subCategory.equals(other.subCategory)) {
            this.cashAmount += other.cashAmount;

            for (Item item : other.getItems()) {
                this.addItem(item.getItemName(), item.getQuantity(), item.getSubCategory());
            }
        } else {
            throw new IllegalArgumentException("Donations do not match in category or subcategory");
        }
    }

    @Override
    public String toString() {
        // Initialize a string builder for the items
        StringBuilder itemsString = new StringBuilder();

        // Initialize a variable to track the current subcategory
        String currentSubCategory = null;

        // Iterate over the items in the CircularLinkedList
        for (Item item : items) {
            // Append subcategory label only if it has changed
            String itemSubCategory = item.getSubCategory();

            if (itemSubCategory != null && !itemSubCategory.equals(currentSubCategory)) {
                if (currentSubCategory != null) {
                    itemsString.append(", ");
                }
                itemsString.append(" (").append(itemSubCategory).append(") ");
                currentSubCategory = itemSubCategory;
            } else if (currentSubCategory != null) {
                itemsString.append(", ");
            }

            // Append the item name and quantity
            itemsString.append(item.getItemName()).append(": ").append(item.getQuantity());
        }

        // If items are empty, specify "None"
        if (itemsString.length() == 0) {
            itemsString.append("None");
        }

        // Construct and return the final string
        return "Donation ID: " + id + "\n" +
               "Donor: " + donorName + "\n" +
               "Category: " + category + "\n" +
               "Cash Amount: $" + cashAmount + "\n" +
               "Address: " + streetAddress + "\n" +
               "State: " + state + "\n" +
               "Items: " + itemsString.toString() + "\n" +
               "Date: " + donationDate + "\n";
    }
}