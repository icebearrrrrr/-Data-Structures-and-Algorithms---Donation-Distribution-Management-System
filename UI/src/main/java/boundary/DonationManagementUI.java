package boundary;

import adt.CircularLinkedList;
import entity.Donation;
import entity.Inventory;
import control.DonationManagement;
import utility.InputValidator;
import dao.DonationManagementDao;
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
    private DonationManagementDao dataInitializer;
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
        this.dataInitializer = new DonationManagementDao(); // or however it's supposed to be initialized
    }

    // Example of how you might set it if it's being passed in
    public void setDataInitializer(DonationManagementDao dataInitializer) {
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
            System.out.println("10. Return to Main Menu");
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
                        System.out.println("Returning to Main Menu.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please select a number between 1 and 10.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // clear invalid input
            }
        } while (choice != 10);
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
                addMoreItems = inputValidator.validateYesNo("Do you want to add more items? (yes/no): ");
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
        
        if (category.equals("kind") || category.equals("mix")) {
            Inventory inventoryInstance = Inventory.getInstanceOf();
            for (Donation.Item item : items) {
                inventoryInstance.addItem(subCategory, item.getItemName(), item.getQuantity(), 10); // Example capacity
            }
        }
        System.out.println("Donation added successfully.");
    }

    private void removeDonation() {
    System.out.print("Enter the ID of the donation to remove: ");
    String id = scanner.nextLine().trim();

    // Retrieve the donation to be removed
    Donation donationToRemove = donationManagement.searchDonation(id);
    if (donationToRemove == null) {
        System.out.println("Donation with ID " + id + " not found.");
        return;
    }

    Inventory inventory = Inventory.getInstanceOf();

    // Debug: Print donation details
    System.out.println("Removing donation with ID " + id);
    System.out.println("Category: " + donationToRemove.getCategory());

    // Remove items from the inventory if the donation has items
    if (donationToRemove.getCategory().equals("kind") || donationToRemove.getCategory().equals("mix")) {
        for (Donation.Item item : donationToRemove.getItems()) {
            // Debug: Print item details
            System.out.println("Removing item from inventory: " + item.getItemName() + " (Subcategory: " + item.getSubCategory() + ")");
            inventory.removeItem(item.getSubCategory(), item.getItemName());
        }
    } else {
        System.out.println("No items to remove for this category.");
    }

    // Now remove the donation from the donation management system
    donationManagement.removeDonation(id);
    System.out.println("Donation with ID " + id + " removed successfully.");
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
        System.out.print("Enter anything to change donor name (or press Enter to keep " + existingDonation.getDonorName() + "): ");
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
        Inventory inventory = Inventory.getInstanceOf(); // Access the Inventory singleton

        if (transitioningFromKindOrMix || existingDonation.getCategory().equals("kind") || existingDonation.getCategory().equals("mix")) {
            String promptMessage = "Do you want to adjust the existing items? (yes/no): ";
            if (inputValidator.validateYesNo(promptMessage)) {
                // Clear current donation items
                for (Donation.Item item : items) {
                    // Remove these items from inventory as well
                    inventory.removeItemFromInventory(item.getSubCategory(), item.getItemName());
                }

                items.clear();
                String newSubCategory = amendSubCategory(existingDonation, existingDonation.getCategory());
                promptToAddNewItem(items, newSubCategory);
                itemsAdjusted = true;

                // Sync the new items with the inventory
                for (Donation.Item item : items) {
                    inventory.updateItemQuantity(item.getSubCategory(), item.getItemName(), item.getQuantity(), 10); // Assuming critical level is 10
                }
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
        // Prompt user to enter the new category or press Enter to keep the existing one
        System.out.print("Enter Category (cash/kind/mix) (or press Enter to keep " + existingDonation.getCategory() + "): ");
        String inputCategory = scanner.nextLine().trim().toLowerCase();

        // If the user presses Enter without input, return the existing category
        if (inputCategory.isEmpty()) {
            return existingDonation.getCategory(); 
        }

        // Validate the entered category
        if (inputCategory.equals("cash") || inputCategory.equals("kind") || inputCategory.equals("mix")) {
            return inputCategory; // Return valid category
        } else {
            System.out.println("Invalid category. Keeping existing category.");
            return existingDonation.getCategory(); // Return existing category if the input is invalid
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
            addMoreItems = inputValidator.validateYesNo("Do you want to add more items? (yes/no) ");
            if (addMoreItems) {
                changeSubCategory = inputValidator.validateYesNo("Do you want to change the subcategory for the next item? (yes/no) ");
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
}