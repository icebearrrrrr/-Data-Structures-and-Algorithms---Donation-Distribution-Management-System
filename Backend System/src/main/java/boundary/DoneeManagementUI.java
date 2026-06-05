
/*
Author: TERRANCE TAI CHENG JU*/
package boundary;

import control.DoneeManagement;
import entity.Donee;
import java.util.Scanner;

public class DoneeManagementUI {
    private DoneeManagement doneeManagement = new DoneeManagement();
    private Scanner scanner;

    
    public DoneeManagementUI(Scanner scanner) {
    this.scanner = scanner; // Assign the passed scanner to the instance variable
    }
    public void start() {
        while (true) {
            System.out.println("\n--- Donee Management ---");
            System.out.println("1. Add Donee");
            System.out.println("2. Remove Donee");
            System.out.println("3. Update Donee");
            System.out.println("4. Search Donee");
            System.out.println("5. List All Donees");
            System.out.println("6. Exit to Main Menu");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addDonee();
                    break;
                case 2:
                    removeDonee();
                    break;
                case 3:
                    updateDonee();
                    break;
                case 4:
                    searchDonee();
                    break;
                case 5:
                    listDonees();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void addDonee() {
        System.out.print("Enter Donee ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Donee Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Donee Type (Individual/Organization/Family): ");
        String type = scanner.nextLine();

        Donee donee = new Donee(id, name, type);
        doneeManagement.addDonee(donee);
        System.out.println("Donee added successfully!");
    }

    private void removeDonee() {
        // Call the removeDonee method, which now handles everything internally.
        doneeManagement.removeDonee();
        // No need to capture a returned Donee, since the method returns void.
    }

    private void updateDonee() {
        System.out.print("Enter Donee ID to update: ");
        String id = scanner.nextLine();
        System.out.print("Enter New Name: ");
        String newName = scanner.nextLine();
        System.out.print("Enter New Type: ");
        String newType = scanner.nextLine();

        doneeManagement.updateDonee(id, newName, newType);
    }

    private void searchDonee() {
        System.out.print("Enter Donee ID to search: ");
        String id = scanner.nextLine();
        
        doneeManagement.searchDonee(id);
    }

    private void listDonees() {
        doneeManagement.listDonees();
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a Scanner instance
        DoneeManagementUI ui = new DoneeManagementUI(scanner); // Pass the Scanner instance to the constructor
        ui.start();
    }

}
