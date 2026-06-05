/*
Author: CHEW RUI AN
*/

package boundary;

import control.DistributionManagement;
import entity.Distribution;
import entity.Item;
import utility.DistributionInputValidator;

import java.util.Scanner;

public class DonationDistributionUI {
    private DistributionManagement distributionManagement;
    private Scanner scanner;

    public DonationDistributionUI(Scanner scanner) {
        this.distributionManagement = new DistributionManagement();
        this.scanner = scanner;
    }

    public void run() {
        while (true) {
            System.out.println("Distribution Management System");
            System.out.println("1. Add New Distribution");
            System.out.println("2. Update Distribution");
            System.out.println("3. Track Distribution");
            System.out.println("4. Generate Summary Report");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            switch (choice) {
                case 1:
                    addNewDistribution();
                    break;
                case 2:
                    updateDistribution();
                    break;
                case 3:
                    trackDistribution();
                    break;
                case 4:
                    generateSummaryReport();
                    break;
                case 5:
                    return; // Return to main menu
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
    }

    private void addNewDistribution() {
        String distributionId = DistributionInputValidator.getValidatedInput("Enter Distribution ID: ", DistributionInputValidator::isValidId);
        String doneeId = DistributionInputValidator.getValidatedInput("Enter Donee ID: ", DistributionInputValidator::isValidId);
        String date = DistributionInputValidator.getValidatedInput("Enter Date (YYYY-MM-DD): ", DistributionInputValidator::isValidDate);

        Distribution distribution = new Distribution(distributionId, doneeId, date);

        String itemCountStr = DistributionInputValidator.getValidatedInput("Enter number of items: ", DistributionInputValidator::isPositiveInteger);
        int itemCount = Integer.parseInt(itemCountStr);

        for (int i = 0; i < itemCount; i++) {
            String itemId = DistributionInputValidator.getValidatedInput("Enter Item ID: ", DistributionInputValidator::isValidId);
            String quantityStr = DistributionInputValidator.getValidatedInput("Enter Quantity: ", DistributionInputValidator::isPositiveInteger);
            int quantity = Integer.parseInt(quantityStr);
            String description = DistributionInputValidator.getValidatedInput("Enter Description: ", DistributionInputValidator::isNonEmptyString);

            distribution.addItem(new Item(itemId, quantity, description));
        }

        boolean success = distributionManagement.addDistribution(distribution);

        if (success) {
            System.out.println("Distribution added successfully.");
        } else {
            System.out.println("Failed to add distribution.");
        }
    }

    private void updateDistribution() {
        String distributionId = DistributionInputValidator.getValidatedInput("Enter Distribution ID to update: ", DistributionInputValidator::isValidId);

        String doneeId = DistributionInputValidator.getValidatedInput("Enter new Donee ID: ", DistributionInputValidator::isValidId);
        String date = DistributionInputValidator.getValidatedInput("Enter new Date (YYYY-MM-DD): ", DistributionInputValidator::isValidDate);

        Distribution updatedDistribution = new Distribution(distributionId, doneeId, date);

        String itemCountStr = DistributionInputValidator.getValidatedInput("Enter number of items: ", DistributionInputValidator::isPositiveInteger);
        int itemCount = Integer.parseInt(itemCountStr);

        for (int i = 0; i < itemCount; i++) {
            String itemId = DistributionInputValidator.getValidatedInput("Enter Item ID: ", DistributionInputValidator::isValidId);
            String quantityStr = DistributionInputValidator.getValidatedInput("Enter Quantity: ", DistributionInputValidator::isPositiveInteger);
            int quantity = Integer.parseInt(quantityStr);
            String description = DistributionInputValidator.getValidatedInput("Enter Description: ", DistributionInputValidator::isNonEmptyString);

            updatedDistribution.addItem(new Item(itemId, quantity, description));
        }

        boolean success = distributionManagement.updateDistribution(distributionId, updatedDistribution);

        if (success) {
            System.out.println("Distribution updated successfully.");
        } else {
            System.out.println("Failed to update distribution. Distribution not found.");
        }
    }

    private void trackDistribution() {
        String distributionId = DistributionInputValidator.getValidatedInput("Enter Distribution ID to track: ", DistributionInputValidator::isValidId);

        Distribution distribution = distributionManagement.trackDistribution(distributionId);

        if (distribution != null) {
            System.out.println("Distribution ID: " + distribution.getDistributionId());
            System.out.println("Donee ID: " + distribution.getDoneeId());
            System.out.println("Date: " + distribution.getDate());
            System.out.println("Items:");
            for (Item item : distribution.getItems()) {
                System.out.println("  Item ID: " + item.getItemId() + ", Quantity: " + item.getQuantity() + ", Description: " + item.getDescription());
            }
        } else {
            System.out.println("Distribution not found.");
        }
    }

    private void generateSummaryReport() {
        String report = distributionManagement.generateSummaryReport();
        System.out.println(report);
    }
}
