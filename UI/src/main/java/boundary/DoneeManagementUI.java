/**
 *
 * @author Terrance Tai Cheng Ju
 */
package boundary;

import control.DoneeManagement;
import java.util.Scanner;

public class DoneeManagementUI {
    private DoneeManagement doneeManagement = new DoneeManagement();
    private Scanner scanner;

    public DoneeManagementUI() {
        doneeManagement = new DoneeManagement();
        scanner = new Scanner(System.in);
    }
    public void start() {
        while (true) {
            System.out.println("\n--- Donee Management ---");
            System.out.println("1. Add Donee");
            System.out.println("2. Remove Donee");
            System.out.println("3. Update Donee");
            System.out.println("4. Search Donee");
            System.out.println("5. List All Donees");
            System.out.println("6. Summary Report");
            System.out.println("7. Exit to Main Menu");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    doneeManagement.addDonee();
                    break;
                case 2:
                    doneeManagement.removeDonee();
                    break;
                case 3:
                    doneeManagement.updateDonee();
                    break;
                case 4:
                    doneeManagement.searchDonee();
                    break;
                case 5:
                    doneeManagement.listDonees();
                    break;
                case 6:
                    doneeManagement.displaySummaryReport();
                    break;
                case 7:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
