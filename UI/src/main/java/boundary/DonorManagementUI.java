package boundary;


/**
 *
 * @author sjmak
 */
import java.util.InputMismatchException;
import java.util.Scanner;
import control.DonorManagement;


public class DonorManagementUI {
    private DonorManagement donorManagement;
    private Scanner scanner;
    
    public DonorManagementUI(){
        donorManagement = new DonorManagement();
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
            System.out.println("6. Reverse Donors");
            System.out.println("7. Filter Donors");
            System.out.println("8. Generate Summary Report");
            System.out.println("9. Return to Main Menu");
            System.out.print("Enter your choice: ");

            try{
                choice = scanner.nextInt();
                scanner.nextLine();
                
                switch (choice) {
                    case 1:
                        donorManagement.addDonor();;
                        break;
                    case 2:
                        donorManagement.removeDonor();
                        break;
                    case 3:
                        donorManagement.updateDonor();
                        break;
                    case 4:
                        donorManagement.searchDonor();
                        break;
                    case 5:
                        donorManagement.listDonors();
                        break;
                    case 6:
                        donorManagement.reverseDonorList();
                        break;
                    case 7:
                        donorManagement.filterDonors();
                        break;
                    case 8:
                        donorManagement.generateSummaryReport();
                        break;
                    case 9:
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid choice, please select a number between 1-9.");
                } 
            }catch (InputMismatchException e){
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // clear invalid input
            }
        } while (choice != 9);
    }

}

