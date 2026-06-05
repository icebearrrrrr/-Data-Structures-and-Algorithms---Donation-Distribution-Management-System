package utility;

import java.util.Scanner;
import adt.CircularLinkedList;

/**
 * InputValidator.java
 * 
 * Provides methods to validate user input for donation management, including donation IDs, dates, donor names,
 * item quantities, and categories. Ensures that inputs conform to required formats and constraints.
 * 
 * Author: SOO ZHI WEI
 */
public class InputValidator {

    private Scanner scanner;

    public InputValidator() {
        this.scanner = new Scanner(System.in);
    }

    // Validates the donation ID format "DONxxxx"
    public String validateDonationId() {
        String id;
        while (true) {
            System.out.print("Enter Donation ID: ");
            id = scanner.nextLine().trim();
            if (id.matches("^DON\\d{4}$")) {
                break;
            } else {
                System.out.println("Invalid Donation ID format. Please enter an ID like 'DON0001'.");
            }
        }
        return id;
    }

    // Validates donor name input
    public boolean isValidDonorName(String donorName) {
        return !donorName.isEmpty();
    }
    
    // Ensures donor name is not empty
    public String validateDonorName() {
        String donorName;
        while (true) {
            System.out.print("Enter Donor Name: ");
            donorName = scanner.nextLine().trim();
            if (!donorName.isEmpty()) {
                break;
            } else {
                System.out.println("Donor Name cannot be empty. Please enter a valid name.");
            }
        }
        return donorName;
    }

    // Ensures the category is either "cash", "kind", or "mix"
    public String validateCategory() {
        String category;
        while (true) {
            System.out.print("Enter Category (cash/kind/mix): ");
            category = scanner.nextLine().trim().toLowerCase();
            if (category.equals("cash") || category.equals("kind") || category.equals("mix")) {
                break;
            } else {
                System.out.println("Category must be either 'cash', 'kind', or 'mix'. Please enter a valid category.");
            }
        }
        return category;
    }

    public boolean isValidCategory(String category) {
        return category.equals("cash") || category.equals("kind") || category.equals("mix");
    }
    
    // Validates and returns a valid subcategory
    public String validateSubCategory() {
        String subCategory;
        while (true) {
            System.out.println("Choose a subcategory:");
            System.out.println("1. Food");
            System.out.println("2. Clothes");
            System.out.println("3. Others");
            System.out.print("Enter choice: ");
            int subCategoryChoice;
            try {
                subCategoryChoice = Integer.parseInt(scanner.nextLine().trim());
                switch (subCategoryChoice) {
                    case 1:
                        return "food";
                    case 2:
                        return "clothes";
                    case 3:
                        return "others";
                    default:
                        System.out.println("Invalid choice. Please select a valid subcategory.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // Ensures the item name contains only alphabetic characters
    public String validateItemName() {
        String itemName;
        while (true) {
            System.out.print("Enter Item Name: ");
            itemName = scanner.nextLine().trim();
            if (itemName.matches("[a-zA-Z ]+")) {
                break;
            } else {
                System.out.println("Item Name should contain only alphabetic characters. Please enter a valid name.");
            }
        }
        return itemName;
    }

    // Validates that the entered quantity is a positive integer
    public int validateQuantity() {
        int quantity;
        while (true) {
            try {
                System.out.print("Enter Quantity: ");
                quantity = Integer.parseInt(scanner.nextLine().trim());
                if (quantity > 0) {
                    break;
                } else {
                    System.out.println("Quantity must be greater than zero. Please enter a valid quantity.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format for Quantity. Please enter a valid integer.");
            }
        }
        return quantity;
    }

    // Validates that the cash amount is a positive number
    public double validateCashAmount() {
        double cashAmount;
        while (true) {
            try {
                System.out.print("Enter Amount: $");
                cashAmount = Double.parseDouble(scanner.nextLine().trim());
                if (cashAmount > 0) {
                    break;
                } else {
                    System.out.println("Amount must be greater than zero. Please enter a valid amount.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format for Amount. Please enter a valid number.");
            }
        }
        return cashAmount;
    }

    // Validates the donation date in the format YYYY-MM-DD
    public String validateDate() {
        String date;
        while (true) {
            System.out.print("Enter Donation Date (YYYY-MM-DD): ");
            date = scanner.nextLine().trim();
            if (date.matches("\\d{4}-\\d{2}-\\d{2}")) {
                break;
            } else {
                System.out.println("Invalid date format. Please enter a valid date (YYYY-MM-DD).");
            }
        }
        return date;
    }

    // Validates a yes/no input and returns the result as a boolean
    public boolean validateYesNo(String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);  // Display the prompt only once
            input = scanner.nextLine().trim().toLowerCase();  // Get the user input

            if (input.equals("yes")) {
                return true;  // Return true if input is 'yes'
            } else if (input.equals("no")) {
                return false;  // Return false if input is 'no'
            } else {
                System.out.println("Invalid input. Please enter 'yes' or 'no'.");  // Display error message
            }
        }
    }
    
    // Validates the address input
    public String validateStreetAddress() {
        String address;
        while (true) {
            System.out.print("Enter Address: ");
            address = scanner.nextLine().trim();
            if (!address.isEmpty()) {
                break;
            } else {
                System.out.println("Address cannot be empty. Please enter a valid address.");
            }
        }
        return address;
    }
    
    // Validates and returns a valid state
    public String validateState() {
        CircularLinkedList<String> states = new CircularLinkedList<>();
        states.add("Johor");
        states.add("Kedah");
        states.add("Kelantan");
        states.add("Malacca");
        states.add("Negeri Sembilan");
        states.add("Pahang");
        states.add("Penang");
        states.add("Perak");
        states.add("Perlis");
        states.add("Sabah");
        states.add("Sarawak");
        states.add("Selangor");
        states.add("Terengganu");
        states.add("Kuala Lumpur");
        states.add("Putrajaya");
        states.add("Labuan");

        String state;
        while (true) {
            System.out.print("Enter State (e.g., Johor, Kuala Lumpur): ");
            state = scanner.nextLine().trim();
            boolean isValid = false;
            for (String s : states) {
                if (s.equalsIgnoreCase(state)) {
                    isValid = true;
                    break;
                }
            }
            if (isValid) {
                return state;
            } else {
                System.out.println("Invalid state name. Please enter a valid Malaysian state.");
            }
        }
    }
    
    // Validates donation criteria
    public boolean isValidCriteria(String criteria) {
        return criteria.equals("cash") || criteria.equals("quantity");
    }
}