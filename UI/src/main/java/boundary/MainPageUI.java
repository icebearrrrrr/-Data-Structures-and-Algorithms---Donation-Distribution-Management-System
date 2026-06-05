package boundary;

import java.util.Scanner;
import adt.CircularLinkedList;
import control.DistributionManagement;
import entity.Donation;
import dao.DonationManagementDao;
import java.util.InputMismatchException;

//Author: SOO ZHI WEI

public class MainPageUI {
    private Scanner scanner;
    private CircularLinkedList<Donation> donations;
    private DistributionManagement distributionManagement;

    public static void main(String[] args) {
        // Initialize DonationManagementDao to set up initial data
        DonationManagementDao dataInitializer = new DonationManagementDao();
        
        // Get initialized donations from DonationManagementDao
        CircularLinkedList<Donation> donations = dataInitializer.getDonations();

        // Create Scanner and MainPageUI instances
        Scanner scanner = new Scanner(System.in);
        MainPageUI mainPageUI = new MainPageUI(scanner, donations);

        mainPageUI.displayMenu();
        
        scanner.close();
    }

    public MainPageUI(Scanner scanner, CircularLinkedList<Donation> donations) {
        this.scanner = scanner;
        this.donations = donations;
        this.distributionManagement = new DistributionManagement();
    }

    public void displayMenu() {
        int choice = -1; 
        do {
            System.out.println("\n====== Main Menu ======");
            System.out.println("1. Donor Management");
            System.out.println("2. Donee Management");
            System.out.println("3. Donation Management");
            System.out.println("4. Donation Distribution");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt(); 
                scanner.nextLine(); 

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
                scanner.next();
            }
        } while (choice != 5);
    }

    private void openDonorManagement() {
        DonorManagementUI donorUI = new DonorManagementUI();
        donorUI.donorMenuDisplay();
    }

    private void openDoneeManagement() {
        DoneeManagementUI doneeUI = new DoneeManagementUI();
        doneeUI.start();
    }
    private void openDonationManagement() {
        DonationManagementUI donationUI = new DonationManagementUI(scanner, donations);
        donationUI.displayMenu();
    }

    private void openDonationDistribution() {
        DonationDistributionUI distributionUI = new DonationDistributionUI(scanner, distributionManagement);
        distributionUI.run();
    }
}