/*
Author: MARK SHI JIE
*/
package control;

import entity.Donor;
import utility.InputValidator;

public class DonorManagement {

    private InputValidator validator;

    public DonorManagement() {
        this.validator = new InputValidator();
    }

    public Donor createDonor(String donorName, String contactNumber, String emailAddress) {
        // Generate a unique ID for the new donor
        String id = "DNOR" + System.currentTimeMillis(); // Simple unique ID generation based on timestamp

        // Create a new Donor object
        Donor newDonor = new Donor(id, donorName, contactNumber, emailAddress);

        // Output the donor information
        System.out.println("Donor Information:");
        System.out.println(newDonor);

        return newDonor;
    }
}