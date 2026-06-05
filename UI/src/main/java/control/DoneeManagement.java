/**
 *
 * @author Terrance Tai Cheng Ju
 */
package control;

import adt.ArrayList;
import entity.Donee;
import adt.LinkedQueue;
import dao.DoneeDao;
import java.util.Iterator;
import java.util.Scanner;

public class DoneeManagement {
    private LinkedQueue<Donee> doneeQueue;
    private Scanner scanner;

    public DoneeManagement() {
        DoneeDao doneeDao = new DoneeDao();
        this.doneeQueue = doneeDao.getDoneesQueue();  // Use the queue from the DataInitializer instance
        this.scanner = new Scanner(System.in);
    }
    
    public void addDonee() {
        ArrayList<String> needs = new ArrayList<>();
        System.out.print("Enter Donee ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Donee Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Donee Type (Individual/Organization/Family): ");
        String type = scanner.nextLine();
        System.out.print("Enter Donee email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Donee phone: ");
        String phone = scanner.nextLine();
        
        boolean addMore = true;
        while(addMore){
            System.out.print("Enter your needs: ");
            String item = scanner.nextLine();
            needs.add(item);
            System.out.println("Add successfully");
            System.out.print("Add more items? Y/N: ");
            String response = scanner.nextLine();
            
            addMore = response.equals("Y");
        }
        
        
        Donee donee = new Donee(id, name, type, email, phone, needs);
        doneeQueue.enqueue(donee);
        System.out.println("Donee added: " + donee);
        System.out.println("Donee added successfully!");
    }


    // Modified removeDonee method to allow user selection
    public void removeDonee() {
        System.out.println("Choose a Donee to remove:");

        System.out.println("Below is the list of donees. Please enter the number corresponding to the donee you want to remove.");

        LinkedQueue<Donee> tempQueue = new LinkedQueue<>();
        int index = 1;

        while (!doneeQueue.isEmpty()) {
            Donee donee = doneeQueue.dequeue();
            System.out.println(index + ". " + donee); 
            tempQueue.enqueue(donee);
            index++;
        }

        System.out.print("Enter your choice (1-" + (index - 1) + "): ");
        int choice = scanner.nextInt();
        scanner.nextLine();  // Consume newline

        index = 1;
        boolean removed = false;

        while (!tempQueue.isEmpty()) {
            Donee donee = tempQueue.dequeue();
            if (index == choice) {
                System.out.println("Donee removed: " + donee);
                removed = true;
            } else {
                doneeQueue.enqueue(donee);
            }
            index++;
        }

        if (!removed) {
            System.out.println("Invalid choice. No Donee removed.");
        }
    }

    public void updateDonee() {
        System.out.print("Enter Donee ID to update: ");
        String doneeId = scanner.nextLine();
        System.out.print("Enter New Name: ");
        String newName = scanner.nextLine();
        System.out.print("Enter New Type (Individual/Organization/Family): ");
        String newType = scanner.nextLine();
        System.out.print("Enter New Email: ");
        String newEmail = scanner.nextLine();
        System.out.print("Enter New Phone: ");
        String newPhone = scanner.nextLine();

        ArrayList<String> newNeeds = new ArrayList<>();
        boolean addMore = true;
        while (addMore) {
            System.out.print("Enter a new need: ");
            String need = scanner.nextLine();
            newNeeds.add(need);
            System.out.print("Add more needs? (Y/N): ");
            String response = scanner.nextLine();
            addMore = response.equalsIgnoreCase("Y");
        }

        LinkedQueue<Donee> tempQueue = new LinkedQueue<>();
        boolean updated = false;

        while (!doneeQueue.isEmpty()) {
            Donee donee = doneeQueue.dequeue();
            if (donee.getDoneeId().equals(doneeId)) {
                donee.setName(newName);
                donee.setType(newType);
                donee.setEmail(newEmail);
                donee.setPhone(newPhone);
                donee.setNeeds(newNeeds); 
                updated = true;
            }
            tempQueue.enqueue(donee);
        }

        doneeQueue = tempQueue; 

        if (updated) {
            System.out.println("Donee updated: ID = " + doneeId + ", New Name = " + newName + ", New Type = " + newType + 
                               ", New Email = " + newEmail + ", New Phone: " + newPhone + ", New Needs: " + newNeeds);
        } else {
            System.out.println("Donee not found with ID: " + doneeId);
        }
    }

    public void searchDonee() {
        System.out.print("Enter Donee ID to search: ");
        String doneeId = scanner.nextLine();
        LinkedQueue<Donee> tempQueue = new LinkedQueue<>();
        Donee foundDonee = null;

        while (!doneeQueue.isEmpty()) {
            Donee donee = doneeQueue.dequeue();
            if (donee.getDoneeId().equals(doneeId)) {
                foundDonee = donee;
            }
            tempQueue.enqueue(donee);
        }

        doneeQueue = tempQueue;

        if (foundDonee != null) {
            System.out.println("Donee found: " + foundDonee);
        } else {
            System.out.println("Donee not found with ID: " + doneeId);
        }
    }

    public void listDonees() {
          Iterator<Donee> iter = doneeQueue.getIterator();
          while(iter.hasNext()){
              Donee donee = iter.next();
              ArrayList<String> needs = donee.getNeeds();
              System.out.println(donee);
          }
    }
     public void displaySummaryReport() {
        Scanner scanner = new Scanner(System.in);
        
        // Display menu options
        System.out.println("\nSummary Report Menu:");
        System.out.println("1. Total Number of Donees");
        System.out.println("2. Most Common Needs");
        System.out.println("3. Donee Contact Information");
        System.out.print("Enter the option (1-3): ");
        
        int choice = scanner.nextInt();
        switch (choice) {
            case 1:
                displayTotalNumberOfDonees();
                break;
            case 2:
                displayMostCommonNeeds();
                break;
            case 3:
                displayDoneeContactInformation();
                break;
            default:
                System.out.println("Invalid option! Please select 1, 2, or 3.");
                break;
        }
    }

    // Method to display the total number of Donees
  private void displayTotalNumberOfDonees() {
        int totalIndividuals = 0;
        int totalFamilies = 0;
        int totalOrganizations = 0;

        Iterator<Donee> iter = doneeQueue.getIterator(); 
        while (iter.hasNext()) {
            Donee donee = iter.next();
            if (donee.getType().equalsIgnoreCase("Individual")) {
                totalIndividuals++;
            } else if (donee.getType().equalsIgnoreCase("Family")) {
                totalFamilies++;
            } else if (donee.getType().equalsIgnoreCase("Organization")) {
                totalOrganizations++;
            }
        }

        int totalDonees = totalIndividuals + totalFamilies + totalOrganizations;
        System.out.println("Total Number of Donees: " + totalDonees);
        System.out.println("  - Individuals: " + totalIndividuals);
        System.out.println("  - Families: " + totalFamilies);
        System.out.println("  - Organizations: " + totalOrganizations);
    }

    private void displayMostCommonNeeds() {
        ArrayList<String> allNeeds = new ArrayList<>();

        Iterator<Donee> doneeIterator = doneeQueue.getIterator(); 
        while (doneeIterator.hasNext()) {
            Donee donee = doneeIterator.next();
            ArrayList<String> needs = donee.getNeeds();

            Iterator<String> needsIterator = needs.getIterator(); 
            while (needsIterator.hasNext()) {
                allNeeds.add(needsIterator.next());
            }
        }

        String mostCommonNeed = findMostCommonNeed(allNeeds);
        System.out.println("Most Common Needs: " + mostCommonNeed);
    }

    // Helper function to find the most common need
    private String findMostCommonNeed(ArrayList<String> allNeeds) {
        ArrayList<String> uniqueNeeds = new ArrayList<>();
        ArrayList<Integer> needCounts = new ArrayList<>();

        // Using iterator to count occurrences
        Iterator<String> needsIterator = allNeeds.getIterator(); 
        while (needsIterator.hasNext()) {
            String need = needsIterator.next();

            // Check if the need is already in the uniqueNeeds list
            int index = -1;
            for (int i = 1; i <= uniqueNeeds.getNumberOfEntries(); i++) { // 1-based index for getEntry
                if (uniqueNeeds.getEntry(i).equals(need)) {
                    index = i; // Record the 1-based index
                    break;
                }
            }

            // If the need is found in uniqueNeeds, update the count
            if (index != -1) {
                int currentCount = needCounts.getEntry(index);
                needCounts.replace(index, currentCount + 1); // Adjust for 1-based index
            } else {
                // Add new need to uniqueNeeds and set its count to 1
                uniqueNeeds.add(need);
                needCounts.add(1);
            }
        }

        // Finding the most common need
        String mostCommonNeed = "";
        int maxCount = 0;

        // Iterate through uniqueNeeds to find the one with the highest count
        for (int i = 1; i <= uniqueNeeds.getNumberOfEntries(); i++) { 
            int currentCount = needCounts.getEntry(i);
            if (currentCount > maxCount) {
                maxCount = currentCount;
                mostCommonNeed = uniqueNeeds.getEntry(i);
            }
        }

        return mostCommonNeed;
    }

    private void displayDoneeContactInformation() {
      System.out.println("\nDonee Contact Information:");

      Iterator<Donee> doneeIterator = doneeQueue.getIterator();
      while (doneeIterator.hasNext()) {
          Donee donee = doneeIterator.next();
          System.out.println("Name: " + donee.getName() + 
                             " | Email: " + donee.getEmail() + 
                             " | Phone: " + donee.getPhone());
      }
  }
}
