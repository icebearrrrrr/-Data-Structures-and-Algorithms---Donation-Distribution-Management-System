
/*
Author: MARK SHI JIE
*/
package entity;

public class Donor {

    private String donorCategory;
    private String donorID;
    private String donorName;
    private String donorContactNo;
    private String donationCategory;
    
    static void addDonor(Donor donor1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    static void listDonors() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    static void removeDonor(String d001) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    
    public Donor(String donorCategory, String donorName, String donorID, String donorContactNo) {
        this.donorCategory = donorCategory;
        this.donorName = donorName;
        this.donorID = donorID;
        this.donorContactNo = donorContactNo;
        this.donationCategory = donationCategory;
    }

    // Getters and Setters

    public String getDonorCategory() {
        return donorCategory;
    }

    public void setDonorCategory(String donorCategory) {
        this.donorCategory = donorCategory;
    }
    
    public String getDonorID() {
        return donorID;
    }

    public void setDonorID(String donorID) {
        this.donorID = donorID;
    }

    public String getDonorName() {
        return donorName;
    }

    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }
    
    public String getDonorContactNo() {
        return donorContactNo;
    }

    public void setDonorContactNo(String donorContactNo) {
        this.donorContactNo = donorContactNo;
    }
    
    public String getDonationCategory() {
        return donationCategory;
    }

    public void setDonationCategory(String donationCategory) {
        this.donationCategory = donationCategory;
    }

    

    @Override
    public String toString() {
        return '}' +
                "Donor{" +
                "\nDonor category = " + donorCategory +
                "\nID = " + donorID +
                "\nName = " + donorName +
                "\nContact number = " + donorContactNo +
                "\nDonation category = " + donorCategory + '}';
    }
    
}