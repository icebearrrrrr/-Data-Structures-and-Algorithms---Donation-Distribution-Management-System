/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import java.util.ArrayList;
import java.util.List; 
import java.util.stream.Collectors;
import java.util.*;
import entity.Donor;

/**
 *
 * @author MARK SHI JIE
 */


public class DonorSystem {
    
    private ArrayList<Donor> donors = new ArrayList<>();  // ArrayList to store donors

    public void iterateDonors() {
        // Creating an iterator for the donors list
        Iterator<Donor> iterator = donors.iterator();

        // Using the iterator to traverse the list
        while (iterator.hasNext()) { // Check if there's a next element
            Donor donor = iterator.next(); // Get the next element
            System.out.println("Donor Category: " + donor.getDonorCategory());
            System.out.println("Donor ID: " + donor.getDonorID());
            System.out.println("Donor Name: " + donor.getDonorName());
            System.out.println("Donor Contact: " + donor.getDonorContactNo());
            System.out.println("Donation Type: " + donor.getDonationCategory());
            System.out.println();
        }
    }
    
    public void addDonor(Donor donor) {
        if (donor == null){
            System.out.println("Invalid donor. Cannot add null donor. Please try again.");
            return;
        }
       
        donors.add(donor);  // Adds donor to the ArrayList
        System.out.println("Donor added successfully: " + donor.getDonorName());
    }

    
    public void removeDonor(String removeId) { // check whether id exist, then remove, then make room
        // Check if the input donor ID is null or empty
        if (removeId == null || removeId.isEmpty()) {
            System.out.println("Invalid donor ID. Please provide a valid ID.");
            return;
        }

        boolean donorRemoved = false;  // Flag to check if a donor was removed

        Iterator<Donor> iterator = donors.iterator();
        while (iterator.hasNext()) {
            Donor donor = iterator.next();
            if (donor.getDonorID().equalsIgnoreCase(removeId)) {
                iterator.remove();  // Removes the donor if the ID matches
                System.out.println("Donor removed successfully: " + donor.getDonorID() + " with name " + donor.getDonorName());
                donorRemoved = true;  // Set the flag to true if donor is removed
                break;  // Exit the loop after removing the donor
            }
        }

        // If the donor with the given ID was not found
        if (!donorRemoved) {
            System.out.println("Donor with ID " + removeId + " not found.");
        }
    }

    
    public void updateDonor(String donorId, Donor updatedDonor) {
    // Check if updatedDonor is null to avoid NullPointerException
    if (updatedDonor == null) {
        System.out.println("Updated donor cannot be null.");
        return;
    }

    // Iterate through the list to find the donor by ID
    for (int i = 0; i < donors.size(); i++) {
        Donor currentDonor = donors.get(i); // Get the current donor in the list

        // Compare the current donor's ID with the provided donorId
        if (currentDonor.getDonorID().equals(donorId)) {
            // Update the donor information
            donors.set(i, updatedDonor); // Update the donor at the specified index
            System.out.println("Donor updated successfully: " + updatedDonor.getDonorName());
            return; // Exit the method after a successful update
        }
    }

        // If the loop completes without finding a matching donorId
         System.out.println("Donor with ID " + donorId + " not found.");
    }


    public Donor searchDonor(String donorId) {
    
    if (donorId == null || donorId.isEmpty()){
        System.out.println("Invalid donor ID. Please provide a valid ID");
    }

    // Iterate over the donors list to find a donor with the given ID
    for (Donor donor : donors) {
        if (donor.getDonorID().equals(donorId)) {  // Compare donor IDs correctly
            return donor;  // Return the donor if found
        }
    }

    // Return null if no donor with the given ID is found
    System.out.println("Donor with ID " + donorId + " not found.");
    return null;
    }
    
    public void listDonors() {
        // Check if the donors list is empty
        if (donors == null || donors.isEmpty()) {
            System.out.println("No donors available to display.");
            return;
        }

        // Header for the donor list
        System.out.println("=== Donor List ===");
        System.out.printf("%-5s %-15s %-25s %-20s %-25s %-10s\n", "No.", "Donor ID", "Donor Name", "Donor Contact", "Donor Category", "Donation Category");
        
        System.out.println("-----------------------------------------------------------------------------------------------------------------");

        // Iterate over the donors list and print each donor's details with a sequence number
        int sequenceNumber = 1;
        for (Donor donor : donors) {
            System.out.printf("%-5d %-15s %-25s %-20s %-25s %-10s\n",
                sequenceNumber,
                donor.getDonorID(),
                donor.getDonorName(),
                donor.getDonorContactNo(),
                donor.getDonorCategory(),
                donor.getDonationCategory());
            sequenceNumber++;
        }
        System.out.println("\n\n");
    }
    
    public void filterDonors(String category) {
        // Check if the category is null or empty and return immediately if so
        if (category == null || category.isEmpty()) {
            System.out.println("Please provide a valid donation category.");
            return;
        }

        // Convert category to lowercase to ensure case-insensitive comparison
        String lowerCaseCategory = category.toLowerCase();

        // Use Java Streams to filter donors based on the donation category
        List<Donor> filteredDonors = donors.stream()
            .filter(donor -> donor.getDonationCategory().equalsIgnoreCase(lowerCaseCategory))
            .collect(Collectors.toList());

        // Check if the filtered list is empty
        if (filteredDonors.isEmpty()) {
            System.out.println("No donors found for the contribution of " + category);
        } else {
            System.out.println("Donors who contributed to the donation of " + category + "\n");
            for (Donor donor : filteredDonors) {
                System.out.println("Donor ID: " + donor.getDonorID());
                System.out.println("Donor Name: " + donor.getDonorName());
                System.out.println("Donor Contact: " + donor.getDonorContactNo());
                System.out.println("Donation Type: " + donor.getDonationCategory());
                System.out.println();
            }
        }
    }


    public void categorizeDonor(String category) {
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

        // Iterate over the donors list to find donors with the given category
        for (Donor donor : donors) {
            if (donor.getDonorCategory().equalsIgnoreCase(category)) {
                // Set flag to true as at least one donor is found
                donorFound = true;
                System.out.println("Donor ID: " + donor.getDonorID());
                System.out.println("Donor Name: " + donor.getDonorName());
                System.out.println("Donor Category: " + donor.getDonorCategory());
                System.out.println();
            }
        }

        // If no donors were found in the given category
        if (!donorFound) {
            System.out.println("There is no donor in the " + category + " category.");
        }
    }




    public void generateSummaryReport() {
        int totalDonors = donors.size();  // Total number of donors
        int individualDonors = 0;         // Count of individual donors
        int organizationDonors = 0;       // Count of organization donors
        int cashDonors = 0;               // Count of donors who donated cash
        int foodDonors = 0;               // Count of donors who donated food
        int clothesDonors = 0;            // Count of donors who donated clothes
        int othersDonors = 0;             // Count of donors who donated other items
        int mixDonors = 0;                // Count of donors who donated multiple categories

        // Iterate over each donor to compute totals
        for (Donor donor : donors) {
            // Check donor category (individual or organization)
            if (donor.getDonorCategory().equalsIgnoreCase("individual")) {
                individualDonors++;
            } else if (donor.getDonorCategory().equalsIgnoreCase("organization")) {
                organizationDonors++;
            }

            // Check donation type category
            String donationType = donor.getDonationCategory(); // Assuming Donor has a method to get donation type
            if (donationType.equalsIgnoreCase("cash")) {
                cashDonors++;
            } else if (donationType.equalsIgnoreCase("food")) {
                foodDonors++;
            } else if (donationType.equalsIgnoreCase("clothes")) {
                clothesDonors++;
            } else if (donationType.equalsIgnoreCase("others")) {
                othersDonors++;
            } else if (donationType.equalsIgnoreCase("mix")) {
                mixDonors++;
            }
        }

        // Print the summary report
        System.out.println("==== Summary Report ====");
        System.out.println("Total Donors: " + totalDonors);
        System.out.println("Total individual donors: " + individualDonors);
        System.out.println("Total organization donors: " + organizationDonors);
        System.out.println("Total Cash donation: " + cashDonors);
        System.out.println("Total Food donation: " + foodDonors);
        System.out.println("Total Clothes donation: " + clothesDonors);
        System.out.println("Total Others donation: " + othersDonors);
        System.out.println("Total Mix donation: " + mixDonors);
    }
    
    public void sortDonorsByName() {
        Collections.sort(donors, new Comparator<Donor>() {
            @Override
            public int compare(Donor d1, Donor d2) {
                return d1.getDonorName().compareToIgnoreCase(d2.getDonorName());
            }
        });
        
        for (Donor donor : donors) {
            System.out.println("Donor ID: " + donor.getDonorID());
            System.out.println("Donor Name: " + donor.getDonorName());
            System.out.println("Donor Contact: " + donor.getDonorContactNo());
            System.out.println("Donation Type: " + donor.getDonorCategory());
            System.out.println("Donation Type: " + donor.getDonationCategory());
            System.out.println();
        }
    }

    
}
