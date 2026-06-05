/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package boundary;

/**
 *
 * @author MARK SHI JIE
 */
import java.util.InputMismatchException;
import java.util.Scanner;
import control.DonorSystem;
import entity.Donor;

public class DonorUI {
    private DonorSystem donorSystem;
    private Scanner scanner;

    public static void main(String[] args) {
                
        DonorUI dUI = new DonorUI();
        dUI.donorMenuDisplay();
    }
    
    public DonorUI(){
        donorSystem = new DonorSystem();
        scanner = new Scanner(System.in);
    }

    public void donorMenuDisplay() {
        int choice = 0;
        do{
            System.out.println("\n=== Donor Management System ===");
            System.out.println("1. Add Donor");
            System.out.println("2. Remove Donor");
            System.out.println("3. Update Donor");
            System.out.println("4. Search Donor");
            System.out.println("5. List All Donors");
            System.out.println("6. Filter Donors");
            System.out.println("7. Categorize Donor");
            System.out.println("8. Generate Summary Report");
            System.out.println("9. Sort Donor");
            System.out.println("10. Exit");
            System.out.print("Enter your choice: ");

            try{
                choice = scanner.nextInt();
                scanner.nextLine();
                
                switch (choice) {
                    case 1:
                        addDonor();
                        break;
                    case 2:
                        removeDonor();
                        break;
                    case 3:
                        updateDonor();
                        break;
                    case 4:
                        searchDonor();
                        break;
                    case 5:
                        listDonors();
                        break;
                    case 6:
                        filterDonors();
                        break;
                    case 7:
                        categorizeDonor();
                        break;
                    case 8:
                        generateSummaryReport();
                        break;
                    case 9:
                        sortDonorsByName();
                        break;
                    case 10:
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid choice, please select a number between 1-9.");
                } 
            }catch (InputMismatchException e){
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // clear invalid input
            }
        } while (choice != 10);
    }

    private void addDonor() {
        System.out.print("Enter donor category (Individual, Organization): ");
        String donorCat = scanner.nextLine();
        System.out.print("Enter donor name: ");
        String name = scanner.nextLine();
        System.out.print("Enter donor ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter donor contact number: ");
        String contact = scanner.nextLine();
        System.out.print("Enter donor category (Cash, Kind, Mix): ");
        String donationCat = scanner.nextLine();
        if("Kind".equals(donationCat)){
            System.out.println("Enter a subcategory of kind (Food, Clothes, Others):");
            donationCat = scanner.nextLine();
        } 
        
        Donor newDonor = new Donor(donorCat, name, id, contact);
        donorSystem.addDonor(newDonor);
    }

    private void removeDonor() {
        System.out.print("Enter donor ID to remove: ");
        String removeId = scanner.nextLine();
        donorSystem.removeDonor(removeId);
    }
    
    private void updateDonor() {
        System.out.print("Enter donor ID to update: ");
        String id = scanner.nextLine();
        System.out.print("Enter new donor category: ");
        String donorCat = scanner.nextLine();
        System.out.print("Enter new name: ");
        String name = scanner.nextLine();
        System.out.print("Enter new contact number: ");
        String contact = scanner.nextLine();
        System.out.print("Enter new donation category: ");
        String donationCat = scanner.nextLine();       
        Donor updatedDonor = new Donor(donorCat, name, id, contact);
        donorSystem.updateDonor(id, updatedDonor);
    }


    private void searchDonor() {
        System.out.print("Enter donor ID to search: ");
        String id = scanner.nextLine();
        Donor foundDonor = donorSystem.searchDonor(id);
        if (foundDonor != null) {
            System.out.println("Donor found: " + foundDonor.getDonorName());
        } else {
            System.out.println("Donor not found.");
        }
    }

    private void listDonors() {
        donorSystem.listDonors();
    }

    private void filterDonors() {
        System.out.print("Enter filter donation criteria (Cash, Food, Clothes, Mix, Others): ");
        String criteria = scanner.nextLine().trim();
        
        donorSystem.filterDonors(criteria);
    }

    private void categorizeDonor() {
    // Prompt for the donor category
    System.out.print("Enter donor category to display (individual or organization): ");
    String category = scanner.nextLine().trim();
    
    donorSystem.categorizeDonor(category);

    }

    private void generateSummaryReport() {
        donorSystem.generateSummaryReport();
    }
    
    private void sortDonorsByName(){
        System.out.println("Sorted donor name list:\n");
        donorSystem.sortDonorsByName();
    }
}
