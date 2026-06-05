package boundary;

import java.util.Scanner;
import adt.CircularLinkedList;
import entity.Donation;
import dao.DataInitializer;  // Import the DataInitializer class
import java.util.InputMismatchException;

public class MainPageUI {
    private Scanner scanner;
    private CircularLinkedList<Donation> donations;

    public static void main(String[] args) {
        // Initialize DataInitializer to set up initial data
        DataInitializer dataInitializer = new DataInitializer();
        
        // Get initialized donations from DataInitializer
        CircularLinkedList<Donation> donations = dataInitializer.getDonations();

        // Create Scanner and MainPageUI instances
        Scanner scanner = new Scanner(System.in);
        MainPageUI mainPageUI = new MainPageUI(scanner, donations);

        // Display menu
        mainPageUI.displayMenu();
        
        // Close the scanner
        scanner.close();
    }

    public MainPageUI(Scanner scanner, CircularLinkedList<Donation> donations) {
        this.scanner = scanner;
        this.donations = donations;
    }

    public void displayMenu() {
        int choice = -1; // Initialize choice to -1
        do {
            System.out.println("\n====== Main Menu ======");
            System.out.println("1. Donor Management");
            System.out.println("2. Donee Management");
            System.out.println("3. Donation Management");
            System.out.println("4. Donation Distribution");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt(); // Read user input
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        openDonorManagement();
                        break;
                    case 2:
                        openDoneeManagement();
                        break;
                    case 3:
                        openDonationManagement();
                        break;
                    case 4:
                        openDonationDistribution();
                        break;
                    case 5:
                        System.out.println("Exiting Main Menu.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please select a number between 1 and 5.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Clear invalid input
            }
        } while (choice != 5); // Continue looping until user chooses to exit
    }

    private void openDonorManagement() {
        DonorManagementUI donorUI = new DonorManagementUI(scanner);
        donorUI.displayMenu();
    }

    private void openDoneeManagement() {
        DoneeManagementUI doneeUI = new DoneeManagementUI(scanner);
        doneeUI.start(); // Call the start() method to display the Donee Management menu
    }
    private void openDonationManagement() {
        DonationManagementUI donationUI = new DonationManagementUI(scanner, donations);
        donationUI.displayMenu();
    }

    private void openDonationDistribution() {
        DonationDistributionUI distributionUI = new DonationDistributionUI(scanner);
        distributionUI.run(); // Run the UI for donation distribution
    }
}
