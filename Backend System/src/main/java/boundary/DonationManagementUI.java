
/*
Author: SOO ZHI WEI
*/
package boundary;

import adt.CircularLinkedList;
import entity.Donation;
import entity.Inventory;
import control.DonationManagement;
import utility.InputValidator;
import dao.DataInitializer;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * DonationManagementUI.java
 * 
 * This class provides the user interface for interacting with the donation management system.
 * 
 * Key functionalities include:
 * - Adding, removing, and amending donation details.
 * - Searching for specific donations by ID.
 * - Tracking donations by category (cash/kind) and filtering donations by various criteria.
 * - Generating summary reports and listing all donations.
 * 
 * Author: SOO ZHI WEI
 */
public class DonationManagementUI {
    private DataInitializer dataInitializer;
    private CircularLinkedList<Inventory> inventoryList; 
    private DonationManagement donationManagement;
    private Scanner scanner;
    private InputValidator inputValidator;
    private Iterable<Donation> donations;
    private Inventory inventory;

    // Constructor with Scanner and CircularLinkedList<Donation> parameters
    public DonationManagementUI(Scanner scanner, CircularLinkedList<Donation> donations) {
        this.scanner = scanner;
        this.donations = donations;
        this.donationManagement = new DonationManagement(donations);
        this.inputValidator = new InputValidator();
        this.inventory = new Inventory();
    }
    
    // Constructor or method where dataInitializer should be set
    public DonationManagementUI() {
        this.dataInitializer = new DataInitializer(); // or however it's supposed to be initialized
    }

    // Example of how you might set it if it's being passed in
    public void setDataInitializer(DataInitializer dataInitializer) {
        this.dataInitializer = dataInitializer;
    }

    public void displayMenu() {
        int choice = -1;
        do {
            System.out.println("\n--- Donation Management System ---");
            System.out.println("1. Add a new donation");
            System.out.println("2. Remove a donation");
            System.out.println("3. Search donation details");
            System.out.println("4. Amend donation details");
            System.out.println("5. Track donated items by category");
            System.out.println("6. Filter donations based on donor name");
            System.out.println("7. List all donations");
            System.out.println("8. Filter donated items by criteria");
            System.out.println("9. Generate summary report");
            System.out.println("10. Manage inventory");
            System.out.println("11. Return to Main Menu");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        addDonation();
                        break;
                    case 2:
                        removeDonation();
                        break;
                    case 3:
                        searchDonation();
                        break;
                    case 4:
                        amendDonationDetails();
                        break;
                    case 5:
                        trackItemsByCategory();
                        break;
                    case 6:
                        listDonationsByDonor();
                        break;
                    case 7:
                        donationManagement.listDonations();
                        break;
                    case 8:
                        filterDonationsCriteria();
                        break;
                    case 9:
                        donationManagement.generateSummaryReport();
                        break;
                    case 10:
                        manageInventory();
                        break;
                    case 11:
                        System.out.println("Returning to Main Menu.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please select a number between 1 and 11.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // clear invalid input
            }
        } while (choice != 11);
    }

    private void addDonation() {
        // Validate Donation ID
        String id = inputValidator.validateDonationId();

        // Validate Donor Name
        String donorName = inputValidator.validateDonorName();

        // Validate Donor Address
        String streetAddress = inputValidator.validateStreetAddress(); // New validation method for address

        // Validate Donor State
        String State = inputValidator.validateState(); // New validation method for state

        // Validate Category
        String category = inputValidator.validateCategory();

        double cashAmount = 0;
        CircularLinkedList<Donation.Item> items = new CircularLinkedList<>();
        String donationDate = "";

        // Process Items if category is "kind" or "mix"
        String subCategory = ""; // Initialize subCategory
        if (category.equals("kind") || category.equals("mix")) {
            boolean addMoreItems;
            do {
                // Validate Subcategory
                subCategory = inputValidator.validateSubCategory();

                // Validate Item Name
                String itemName = inputValidator.validateItemName();

                // Validate Quantity
                int quantity = inputValidator.validateQuantity();

                // Create and add the item to the list
                items.add(new Donation.Item(itemName, quantity, subCategory));

                // Ask if more items should be added
                addMoreItems = inputValidator.validateYesNo("Do you want to add more items?");
            } while (addMoreItems);
        }

        // Validate Cash Amount if category is "mix" or "cash"
        if (category.equals("mix") || category.equals("cash")) {
            cashAmount = inputValidator.validateCashAmount();
        }

        // Validate Donation Date
        donationDate = inputValidator.validateDate();

        // Create and add donation
        Donation donation;
        if (category.equals("kind")) {
            donation = new Donation(id, donorName, category, subCategory, cashAmount, items, donationDate, streetAddress, State);
        } else if (category.equals("mix")) {
            donation = new Donation(id, donorName, category, subCategory, cashAmount, items, donationDate, streetAddress, State);
        } else { // cash only
            donation = new Donation(id, donorName, category, cashAmount, "", donationDate, streetAddress, State);
        }

        donationManagement.addDonation(donation);
        System.out.println("Donation added successfully.");
    }

    private void removeDonation() {
        System.out.print("Enter the ID of the donation to remove: ");
        String id = scanner.nextLine().trim();
        donationManagement.removeDonation(id);
    }
    
    private void searchDonation() {
        System.out.print("Enter Donation ID to search: ");
        String id = scanner.nextLine().trim();
        Donation donation = donationManagement.searchDonation(id);
        if (donation != null) {
            System.out.println("Donation found: " + donation);
        } else {
            System.out.println("Donation with ID " + id + " not found.");
        }
    }
    
    private void amendDonationDetails() {
        // Prompt for Donation ID until a valid ID is entered
        String id = inputValidator.validateDonationId();

        // Search for the existing donation
        Donation existingDonation = donationManagement.searchDonation(id);
        if (existingDonation == null) {
            System.out.println("Donation with ID " + id + " not found.");
            return;
        }

        boolean amendmentMade = false;

        // Amend Donor Name
        System.out.print("Do you want to change the donor name? (or press Enter to keep " + existingDonation.getDonorName() + "): ");
        String donorNameInput = scanner.nextLine().trim();
        if (!donorNameInput.isEmpty()) {
            // Validate and set new donor name
            String validDonorName = inputValidator.validateDonorName();
            if (!validDonorName.isEmpty()) {
                existingDonation.setDonorName(validDonorName);
                amendmentMade = true;
            }
        }

        // Amend Category
        String newCategory = amendCategory(existingDonation);

        // Apply Category-Specific Changes
        if (!newCategory.equals(existingDonation.getCategory())) {
            // Category has changed, apply category-specific changes
            if (newCategory.equals("cash")) {
                existingDonation.setItems(new CircularLinkedList<>()); // Clear items
                if (amendCashAmount(existingDonation)) {
                    amendmentMade = true;
                }
            } else if (newCategory.equals("kind")) {
                existingDonation.setCashAmount(0); // Clear cash amount
                if (amendItems(existingDonation, true)) { // Transition from mix to kind or from cash to kind
                    amendmentMade = true;
                }
            } else if (newCategory.equals("mix")) {
                if (existingDonation.getCategory().equals("cash")) {
                    amendItems(existingDonation, false); // Transition from cash to mix
                    if (amendCashAmount(existingDonation)) {
                        amendmentMade = true;
                    }
                } else if (existingDonation.getCategory().equals("kind")) {
                    amendItems(existingDonation, true); // Transition from kind to mix
                    if (amendCashAmount(existingDonation)) {
                        amendmentMade = true;
                    }
                }
            }
            existingDonation.setCategory(newCategory); // Set the new category
            amendmentMade = true;
        } else {
            // If category remains the same, still allow amendments within that category
            if (newCategory.equals("cash")) {
                if (amendCashAmount(existingDonation)) {
                    amendmentMade = true;
                }
            } else if (newCategory.equals("kind")) {
                if (amendItems(existingDonation, false)) { // No transition, just adjust items
                    amendmentMade = true;
                }
            } else if (newCategory.equals("mix")) {
                if (amendItems(existingDonation, false)) { // Adjust both items and cash
                    if (amendCashAmount(existingDonation)) {
                        amendmentMade = true;
                    }
                }
            }
        }

        // Ensure there is at least one item if the category is "kind" or "mix"
        if ((newCategory.equals("kind") || newCategory.equals("mix")) && existingDonation.getItems().isEmpty()) {
            System.out.println("You must have at least one item for a 'kind' or 'mix' donation.");
            promptToAddNewItem(existingDonation.getItems(), amendSubCategory(existingDonation, newCategory));
            amendmentMade = true;
        }

        // Amend Donation Date
        System.out.print("Do you want to change the donation date? (or press Enter to keep " + existingDonation.getDonationDate() + "): ");
        String donationDate = scanner.nextLine().trim();
        if (!donationDate.isEmpty()) {
            // Validate and set the new donation date
            String validDate = inputValidator.validateDate();
            if (validDate.matches("\\d{4}-\\d{2}-\\d{2}")) {
                existingDonation.setDonationDate(validDate);
                amendmentMade = true;
            } else {
                System.out.println("Invalid date format. Keeping existing date.");
            }
        }

        if (amendmentMade) {
            donationManagement.amendDonationDetails(id, existingDonation);
            System.out.println("Donation details amended successfully.");
        } else {
            System.out.println("No changes made.");
        }
    }

    private boolean amendItems(Donation existingDonation, boolean transitioningFromKindOrMix) {
        CircularLinkedList<Donation.Item> items = existingDonation.getItems();
        boolean itemsAdjusted = false;

        if (transitioningFromKindOrMix || existingDonation.getCategory().equals("kind") || existingDonation.getCategory().equals("mix")) {
            System.out.print("Do you want to adjust the existing items? (yes/no): ");
            if (inputValidator.validateYesNo(scanner.nextLine())) {
                items.clear();
                String newSubCategory = amendSubCategory(existingDonation, existingDonation.getCategory());
                promptToAddNewItem(items, newSubCategory);
                itemsAdjusted = true;
            }
        }

        existingDonation.setItems(items);
        return itemsAdjusted;
    }

    private String amendSubCategory(Donation existingDonation, String newCategory) {
        // Ask for subcategory if the category is 'kind' or 'mix'
        if (newCategory.equals("kind") || newCategory.equals("mix")) {
            return inputValidator.validateSubCategory();
        }
        return existingDonation.getSubCategory();
    }
    
    private String amendCategory(Donation existingDonation) {
        System.out.print("Do you want to change the category? (or press Enter to keep " + existingDonation.getCategory() + "): ");
        String inputCategory = scanner.nextLine().trim().toLowerCase();

        if (inputCategory.isEmpty()) {
            return existingDonation.getCategory(); // Keep existing category if input is empty
        }

        // Validate the new category using the existing InputValidator instance
        String validatedCategory = inputValidator.validateCategory(); // This will prompt the user for a valid input if needed

        if (validatedCategory.equals(inputCategory)) {
            return inputCategory; // Return the new category if valid
        } else {
            System.out.println("Invalid category. Keeping existing category.");
            return existingDonation.getCategory(); // Return existing category if new input is invalid
        }
    }

    private boolean amendCashAmount(Donation existingDonation) {
        double existingAmount = existingDonation.getCashAmount();
        double newCashAmount = existingAmount;
        boolean cashAmountAmended = false;

        // Prompt user for new cash amount
        while (true) {
            System.out.print("Enter new Cash Amount (or press Enter to keep " + existingAmount + "): $");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                if (existingAmount > 0) {
                    break; // Keep the existing amount if input is empty
                } else {
                    System.out.println("A valid cash amount is required since the current amount is zero.");
                }
            } else {
                try {
                    newCashAmount = Double.parseDouble(input);
                    if (newCashAmount > 0) {
                        existingDonation.setCashAmount(newCashAmount);
                        cashAmountAmended = true;
                        break;
                    } else {
                        System.out.println("Amount must be greater than zero.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid cash amount. Please enter a valid number.");
                }
            }
        }
        return cashAmountAmended;
    }

    private void promptToAddNewItem(CircularLinkedList<Donation.Item> items, String initialSubCategory) {
        String subCategory = initialSubCategory;
        boolean changeSubCategory = false;
        boolean addMoreItems;

        do {
            // If user wants to change subcategory or it hasn't been set yet
            if (changeSubCategory || subCategory == null) {
                subCategory = inputValidator.validateSubCategory();
            }

            // Prompt user for item details
            String itemName = inputValidator.validateItemName();
            int quantity = inputValidator.validateQuantity();

            // Add new item to the list with the chosen subcategory
            items.add(new Donation.Item(itemName, quantity, subCategory));

            // Ask user if they want to add more items
            addMoreItems = inputValidator.validateYesNo("Do you want to add more items?");
            if (addMoreItems) {
                changeSubCategory = inputValidator.validateYesNo("Do you want to change the subcategory for the next item?");
            }

        } while (addMoreItems);
    }

    private void trackItemsByCategory() {
        System.out.print("Enter category to track donations (cash/kind): ");
        String category = scanner.nextLine().trim().toLowerCase();

        InputValidator inputValidator = new InputValidator(); // Ensure this is instantiated or injected as needed

        // Validate category using the InputValidator
        if (!inputValidator.isValidCategory(category)) {
            System.out.println("Invalid category. Please enter 'cash' or 'kind'.");
            return;
        }

        // Track items by category using the donationManagement object
        CircularLinkedList<Donation> trackedItem = donationManagement.trackItemsByCategory(category);

        if (trackedItem.getNumberOfEntries() == 0) {
            System.out.println("No donations found for category: " + category);
            return;
        }

        switch (category) {
            case "cash":
                double totalCash = 0;
                for (Donation donation : trackedItem) {
                    totalCash += donation.getCashAmount();
                }
                System.out.println("Total cash donated: $" + totalCash);
                break;

            case "kind":
                // Use arrays to track items and quantities
                String[] foodItems = new String[100];
                int[] foodQuantities = new int[100];
                int foodCount = 0;

                String[] clothesItems = new String[100];
                int[] clothesQuantities = new int[100];
                int clothesCount = 0;

                String[] otherItems = new String[100];
                int[] otherQuantities = new int[100];
                int otherCount = 0;

                // Iterate over donations and categorize items
                for (Donation donation : trackedItem) {
                    for (Donation.Item item : donation.getItems()) {
                        String subCategory = item.getSubCategory();
                        String itemName = item.getItemName();
                        int quantity = item.getQuantity();

                        switch (subCategory) {
                            case "food":
                                foodItems[foodCount] = itemName;
                                foodQuantities[foodCount] = quantity;
                                foodCount++;
                                break;
                            case "clothes":
                                clothesItems[clothesCount] = itemName;
                                clothesQuantities[clothesCount] = quantity;
                                clothesCount++;
                                break;
                            case "others":
                                otherItems[otherCount] = itemName;
                                otherQuantities[otherCount] = quantity;
                                otherCount++;
                                break;
                        }
                    }
                }

                // Print the categorized items
                System.out.println("Items donated:");

                if (foodCount > 0) {
                    System.out.println("Food:");
                    for (int i = 0; i < foodCount; i++) {
                        System.out.println("- " + foodItems[i] + ": " + foodQuantities[i]);
                    }
                }

                if (clothesCount > 0) {
                    System.out.println("Clothes:");
                    for (int i = 0; i < clothesCount; i++) {
                        System.out.println("- " + clothesItems[i] + ": " + clothesQuantities[i]);
                    }
                }

                if (otherCount > 0) {
                    System.out.println("Others:");
                    for (int i = 0; i < otherCount; i++) {
                        System.out.println("- " + otherItems[i] + ": " + otherQuantities[i]);
                    }
                }
                break;

            default:
                System.out.println("Invalid category.");
        }
    }
    
    private void listDonationsByDonor() {
        System.out.print("Enter Donor Name to filter: ");
        String donorName = scanner.nextLine().trim();

        // Validate donor name using InputValidator's method
        if (!inputValidator.isValidDonorName(donorName)) {
            System.out.println("Donor Name cannot be empty or contain invalid characters. Please enter a valid name.");
            return;
        }

        CircularLinkedList<Donation> filteredDonations = donationManagement.listDonationsByDonor(donorName);

        if (filteredDonations.isEmpty()) {
            System.out.println("No donations found for donor: " + donorName);
        } else {
            System.out.println("Donations by " + donorName + ":");
            for (Donation donation : filteredDonations) {
                System.out.println(donation);
            }
        }
    }
    
    private void filterDonationsCriteria() {
        System.out.print("Enter criteria to track donations (cash/quantity): ");
        String criteria = scanner.nextLine().trim().toLowerCase();

        // Validate criteria using InputValidator's method
        if (!inputValidator.isValidCriteria(criteria)) {
            System.out.println("Invalid criteria. Please enter 'cash' or 'quantity'.");
            return;
        }

        switch (criteria) {
            case "cash":
                filterDonationsByCashAmount();
                break;
            case "quantity":
                filterDonationsByItemQuantity();
                break;
            default:
                System.out.println("Invalid criteria. Please enter 'cash' or 'quantity'.");
                break;
        }
    }

    private void filterDonationsByCashAmount() {
        // Use InputValidator to get a valid cash amount
        double minCashAmount = inputValidator.validateCashAmount(); // This ensures the amount is valid

        CircularLinkedList<Donation> filteredDonations = donationManagement.filterDonationsByCashAmount(minCashAmount);

        if (filteredDonations.getNumberOfEntries() == 0) {
            System.out.println("No donations found with cash amount of $" + minCashAmount + " or more.");
        } else {
            System.out.println("Donations with cash amount of $" + minCashAmount + " or more:");
            for (Donation donation : filteredDonations) {
                System.out.println(donation);
            }
        }
    }

    private void filterDonationsByItemQuantity() {
        // Use InputValidator to get a valid quantity
        int minQuantity = inputValidator.validateQuantity(); // This ensures the quantity is valid

        CircularLinkedList<Donation> filteredDonations = donationManagement.filterDonationsByItemQuantity(minQuantity);

        if (filteredDonations.getNumberOfEntries() == 0) {
            System.out.println("No donations found with item quantity of " + minQuantity + " or more.");
        } else {
            System.out.println("Donations with item quantity of " + minQuantity + " or more:");
            for (Donation donation : filteredDonations) {
                System.out.println(donation);
            }
        }
    }
    
    private void manageInventory() {
        int choice = -1;
        do {
            System.out.println("\n--- Inventory Management ---");
            System.out.println("1. Add new item to inventory");
            System.out.println("2. Remove item from inventory");
            System.out.println("3. List inventory items");
            System.out.println("4. Return to Donation Management Menu");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        addItemToInventory();
                        break;
                    case 2:
                        removeItemFromInventory();
                        break;
                    case 3:
                        listInventory();
                        break;
                    case 4:
                        System.out.println("Returning to Donation Management Menu.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please select a number between 1 and 4.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        } while (choice != 4);
    }

    private void addItemToInventory() {
        // Validate Subcategory
        String subCategory = inputValidator.validateSubCategory();

        // Validate Item Name
        String itemName = inputValidator.validateItemName();

        // Validate Quantity
        int quantity = inputValidator.validateQuantity();

        // Validate Critical Level
        Donation.Item item = new Donation.Item(itemName, quantity, subCategory);
        int criticalLevel = donationManagement.determineCriticalLevel(item);

        // Add item to inventory
        inventory.addItem(subCategory, itemName, quantity, criticalLevel);
        System.out.println("Item added to inventory.");
    }

    private void removeItemFromInventory() {
        // Validate Subcategory
        String subCategory = inputValidator.validateSubCategory();

        // Validate Item Name
        String itemName = inputValidator.validateItemName();

        // Remove item from inventory
        inventory.removeItem(subCategory, itemName);
        System.out.println("Item removed from inventory.");
    }

    public void listInventory() {
        // Retrieve inventories from DataInitializer
        CircularLinkedList<Inventory> inventories = dataInitializer.getInventories();

        // Ensure inventory is not empty
        if (inventories.getNumberOfEntries() == 0) {
            System.out.println("Inventory is empty.");
            return;
        }

        // Loop through all inventory entries and list their items
        for (Inventory inventory : inventories) {
            System.out.println("Inventory:");
            inventory.listInventory(); // Call the listInventory method of each inventory
        }
    }
}