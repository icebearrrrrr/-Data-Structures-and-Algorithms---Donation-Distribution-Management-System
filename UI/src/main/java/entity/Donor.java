package entity;

public class Donor{

    private String donorID;
    private String donorName;
    private String donorContactNo;
    private String donorCategory;
    
    
    static void addDonor(Donor donor1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    static void listDonors() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    static void removeDonor(String d001) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    
    public Donor(String donorID, String donorName, String donorContactNo, String donorCategory) {
        this.donorID = donorID;
        this.donorName = donorName;
        this.donorContactNo = donorContactNo;
        this.donorCategory = donorCategory;
    }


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

    public void reverse() {

    }


    @Override
    public String toString() {
        return (
                "\nDonor" +
                "\nID = " + donorID +
                "\nName = " + donorName +
                "\nContact number = " + donorContactNo +
                "\nDonor category = " + donorCategory ) ;
    }
    
}