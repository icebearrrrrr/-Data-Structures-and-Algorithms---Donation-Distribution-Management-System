package boundary;

import adt.SinglyLinkedList;
import java.util.Date;
import java.util.InputMismatchException;
import java.util.Scanner;
import control.DistributionManagement;
import dao.DistributionDao;
import entity.Distribution;
import entity.Distribution.Item;

/**
 * User interface for managing donation distributions.
 * 
 * Author: CHEW RUI AN
 */
public class DonationDistributionUI {
    private Scanner scanner;
    private DistributionManagement distributionManagement;
    private SinglyLinkedList<Distribution> distributions;
    
    


    public DonationDistributionUI(Scanner scanner, DistributionManagement distributionManagement1) {
        this.scanner = scanner;
        this.distributionManagement = new DistributionManagement();
        this.distributions = DistributionDao.initializeData();
    }

    public void run() {
        int choice = 0;
        do {
            System.out.println("\n====== Donation Distribution Menu ======");
            System.out.println("1. Add Distribution");
            System.out.println("2. Remove Distribution");
            System.out.println("3. Update Distribution");
            System.out.println("4. Track Distribution");
            System.out.println("5. Generate Summary Report");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        addDistribution();
                        break;
                    case 2:
                        removeDistribution();
                    case 3:
                        updateDistribution();
                        break;
                    case 4:
                        trackDistribution();
                        break;
                    case 5:
                        generateSummaryReport();
                        break;
                    case 6:
                        System.out.println("Exiting Donation Distribution Menu.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please select a number between 1 and 5.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Clear invalid input
            }
        } while (choice != 6);
    }

    private void addDistribution() {
        System.out.print("Enter Distribution ID: ");
        String distributionID = scanner.nextLine();
        System.out.print("Enter Donee ID: ");
        String doneeID = scanner.nextLine();
        System.out.print("Enter Date (yyyy-MM-dd): ");
        Date date;
        try {
            date = new java.text.SimpleDateFormat("yyyy-MM-dd").parse(scanner.nextLine());
        } catch (Exception e) {
            System.out.println("Invalid date format.");
            return;
        }

        Distribution distribution = new Distribution(distributionID, doneeID, date);

        System.out.print("Enter number of items: ");
        int numItems;
        try {
            numItems = scanner.nextInt();
            scanner.nextLine(); // Consume newline
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next(); // Clear invalid input
            return;
        }

        for (int i = 0; i < numItems; i++) {
            System.out.print("Enter Item Name: ");
            String itemName = scanner.nextLine();
            System.out.print("Enter Item Quantity: ");
            int quantity;
            try {
                quantity = scanner.nextInt();
                scanner.nextLine(); // Consume newline
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Clear invalid input
                return;
            }
            System.out.print("Enter Critical Level: ");
            int criticalLevel;
            try {
                criticalLevel = scanner.nextInt();
                scanner.nextLine(); // Consume newline
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Clear invalid input
                return;
            }

            distribution.addItem(new Item(itemName, quantity, criticalLevel));
        }

        distributionManagement.addDistribution(distribution);
        System.out.println("Distribution added successfully.");
    }

    private void removeDistribution() {
        System.out.print("Enter Distribution ID to remove: ");
        String distributionID = scanner.nextLine();
        distributionManagement.removeDistribution(distributionID);
        System.out.println("Distribution removed successfully.");
    }

    private void trackDistribution() {
        System.out.print("Enter Distribution ID to track: ");
        String distributionID = scanner.nextLine();
        Distribution distribution = distributionManagement.trackDistribution(distributionID);
        if (distribution != null) {
            System.out.println(distribution);
        } else {
            System.out.println("Distribution not found.");
        }
    }

    private void generateSummaryReport() {
        System.out.println("====== Distribution Summary Report ======");
        for (Distribution dist : distributions) {
            System.out.println(dist);
        }
        distributionManagement.generateSummaryReport();
    }

    private void updateDistribution() {
        System.out.print("Enter Distribution ID to update: ");
        String distributionID = scanner.nextLine();
        Distribution distribution = distributionManagement.trackDistribution(distributionID);

        if (distribution == null) {
            System.out.println("Distribution not found.");
            return;
        }

        System.out.println("Updating Distribution ID: " + distributionID);

        // Update Donee ID
        System.out.print("Enter new Donee ID (leave blank to keep current): ");
        String newDoneeID = scanner.nextLine();
        if (!newDoneeID.isEmpty()) {
            distribution.setDoneeID(newDoneeID);
        }

        // Update Date
        System.out.print("Enter new Date (yyyy-MM-dd) (leave blank to keep current): ");
        String dateInput = scanner.nextLine();
        if (!dateInput.isEmpty()) {
            try {
                Date newDate = new java.text.SimpleDateFormat("yyyy-MM-dd").parse(dateInput);
                distribution.setDate(newDate);
            } catch (Exception e) {
                System.out.println("Invalid date format.");
                return;
            }
        }

        // Update Items
        System.out.print("Enter new number of items (leave blank to keep current): ");
        String numItemsInput = scanner.nextLine();
        if (!numItemsInput.isEmpty()) {
            int numItems;
            try {
                numItems = Integer.parseInt(numItemsInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format.");
                return;
            }

            // Clear existing items
            distribution.getItems().clear();

            for (int i = 0; i < numItems; i++) {
                System.out.print("Enter Item Name: ");
                String itemName = scanner.nextLine();

                System.out.print("Enter Item Quantity: ");
                int quantity;
                try {
                    quantity = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid quantity format.");
                    return;
                }

                System.out.print("Enter Critical Level: ");
                int criticalLevel;
                try {
                    criticalLevel = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid critical level format.");
                    return;
                }

                distribution.addItem(new Distribution.Item(itemName, quantity, criticalLevel));
            }
        }

        // Notify the user that distribution has been updated
        System.out.println("Distribution updated successfully.");

        // Update the inventory based on the updated distribution
        distributionManagement.updateInventory(distribution);
    }










    


}
