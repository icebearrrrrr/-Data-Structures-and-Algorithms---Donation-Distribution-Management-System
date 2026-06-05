/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import adt.ArrayList;
import java.util.*;
import entity.Donor;
import dao.DonorDao;
/**
 *
 * @author sjmak
 */


public class DonorManagement {
    
    
    private ArrayList<Donor> donors = new ArrayList<>();  // ArrayList to store donors
    private DonorDao donorDao;
    private Scanner scanner = new Scanner(System.in);
    
    public DonorManagement(){
        donorDao = new DonorDao();
        this.donors = donorDao.getDonor();
    }

    
    public void addDonor() {
        
        System.out.print("Enter donor ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter donor name: ");
        String name = scanner.nextLine();
        System.out.print("Enter donor contact number: ");
        String contact = scanner.nextLine();
        System.out.print("Enter donor category (Individual, Organization): ");
        String donorCat = scanner.nextLine();

        
        Donor newDonor = new Donor(id,name,contact,donorCat);
       
         // Check if the donor already exists
        if (!donors.contains(newDonor)) {
            donors.add(newDonor);
            System.out.println("Donor added successfully: " + newDonor.getDonorName());
        } else {
            System.out.println("A donor with this ID already exists.");
        }
    }

    
    public void removeDonor() { // check whether id exist, then remove, then make room
        System.out.print("Enter donor ID to remove: ");
        String removeId = scanner.nextLine();
        
        if (removeId == null || removeId.isEmpty()) {
            System.out.println("Invalid donor ID. Please provide a valid ID.");
            return;
        }

        boolean donorRemoved = false;  // Flag to check if a donor was removed

        Iterator<Donor> iter = donors.getIterator();
        int currentIndex = 1;
        while (iter.hasNext()) {
            Donor donor = iter.next();
            if (donor.getDonorID().equalsIgnoreCase(removeId)) {
                donors.remove(currentIndex);  // Removes the donor if the ID matches
                System.out.println("Donor removed successfully: " + donor.getDonorID() + " with name " + donor.getDonorName());
                donorRemoved = true;  // Set the flag to true if donor is removed
                break;  // Exit the loop after removing the donor
            }
            currentIndex ++;
        }

        // If the donor with the given ID was not found
        if (!donorRemoved) {
            System.out.println("Donor with ID " + removeId + " not found.");
        }
    }

    
    private Donor searchDonorByID(String donorID) {
        for (int index = 0; index < donors.getNumberOfEntries(); index++) {
            Donor currentDonor = donors.getEntry(index + 1); // getEntry is 1-based in your implementation
            if (currentDonor.getDonorID().equals(donorID)) {
                return currentDonor;  // Return the donor if ID matches
            }
        }
        return null;  // Return null if donor is not found
    }

    
    public void updateDonor() {
        System.out.print("Enter donor ID to update: ");
        String id = scanner.nextLine();

        // Search for the donor by ID
        Donor donorToUpdate = searchDonorByID(id);

        if (donorToUpdate == null) {
            System.out.println("Donor with ID " + id + " not found.");
            return;
        }

        // Proceed to update donor details
        System.out.print("Enter new name: ");
        String name = scanner.nextLine();
        System.out.print("Enter new contact number: ");
        String contact = scanner.nextLine();
        System.out.print("Enter new donor category: ");
        String donorCat = scanner.nextLine();

        // Update donor information
        donorToUpdate.setDonorName(name);
        donorToUpdate.setDonorContactNo(contact);
        donorToUpdate.setDonorCategory(donorCat);

        System.out.println("Donor updated successfully: " + donorToUpdate.getDonorName());
    }


    public void searchDonor() {
        System.out.print("Enter donor ID to search: ");
        String searchId = scanner.nextLine();

        // Validate input to ensure it's not null or empty
        if (searchId == null || searchId.isEmpty()) {
            System.out.println("Invalid donor ID. Please provide a valid ID.");
            return;
        }

        // Search for the donor by ID
        Donor donorFound = searchDonorByID(searchId);

        if(donorFound != null){
            System.out.println(donorFound);
        }else{
            System.out.println("Donor with ID " + searchId + " not found.");
        }
        
    }

    
    
    public void listDonors() {
        if (donors == null || donors.isEmpty()) {
            System.out.println("No donors available to display.");
            return;
        }

        // Header for the donor list
        System.out.println("=== Donor List ===");
        System.out.printf("%-5s %-15s %-25s %-20s %-25s\n", "No.", "Donor ID", "Donor Name", "Donor Contact", "Donor Category");
        System.out.println("-----------------------------------------------------------------------------------------------------------------");

        // Iterate over the donors list and print each donor's details
        Iterator<Donor> iter = donors.getIterator();
        int sequenceNumber = 1;
        while (iter.hasNext()) {
            Donor donor = iter.next();
            System.out.printf("%-5d %-15s %-25s %-20s %-25s\n",
                sequenceNumber,
                donor.getDonorID(),
                donor.getDonorName(),
                donor.getDonorContactNo(),
                donor.getDonorCategory());
            sequenceNumber++;
        }
    }

    public void reverseDonorList() {
        // Reverse the donor list
        donors.reverse();

        // Now list the donors after reversing the order
        listDonors();
    }
  

    public void filterDonors() {
        System.out.print("Enter donor category to display (individual or organization): ");
        String category = scanner.nextLine().trim();
        // Validate the category
        if (category == null || category.isEmpty()) {
            System.out.println("Category cannot be null or empty.");
            return;
        }
 
        // Check if the category is valid
        if (!category.equalsIgnoreCase("individual") && !category.equalsIgnoreCase("organization")) {
            System.out.println("Invalid category. Please use 'individual' or 'organization'.");
            return;
        }

        // Flag to check if any donor is found in the category
        boolean donorFound = false;
        
        Iterator<Donor> iter = donors.getIterator();
        while(iter.hasNext()){
            Donor currentDonor = iter.next();
            if (currentDonor.getDonorCategory().equals(category)) {
                System.out.println(currentDonor);
                donorFound = true;
            }
        }

        // If no donors were found in the given category
        if (!donorFound) {
            System.out.println("There is no donor in the " + category + " category.");
        }
    }

    public void generateSummaryReport() {
        int totalDonors = donors.getNumberOfEntries();  // Total number of donors
        int individualDonors = 0;         // Count of individual donors
        int organizationDonors = 0;       // Count of organization donors
        
        Iterator<Donor> iter = donors.getIterator();
        while(iter.hasNext()){
            Donor donor = iter.next();
            if (donor.getDonorCategory().equalsIgnoreCase("individual")) {
                individualDonors++;
            } else if (donor.getDonorCategory().equalsIgnoreCase("organization")) {
                organizationDonors++;
            }
        }
       

        // Print the summary report
        System.out.println("==== Summary Report ====");
        System.out.println("Total Donors: " + totalDonors);
        System.out.println("Total individual donors: " + individualDonors);
        System.out.println("Total organization donors: " + organizationDonors);

    
  }

}


 