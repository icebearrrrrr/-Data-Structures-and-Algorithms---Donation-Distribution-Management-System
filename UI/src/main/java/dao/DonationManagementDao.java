package dao;

import entity.Inventory;
import entity.Donation;
import adt.CircularLinkedList;
/**
 * DataInitializer class to set up initial data for inventories, donors, donees, and donations.
 *
 * This class initializes predefined data and adds it to circular linked lists.
 * 
 * Author: SOO ZHI WEI
 */
public class DonationManagementDao {
    private CircularLinkedList<Donation> donations = new CircularLinkedList<>();

    public DonationManagementDao() {
        initializeData();
    }

    private void initializeData() {
        Inventory inventory = Inventory.getInstanceOf();

        // Adding items (they get stored in their respective subcategories)
        inventory.addItem("Clothes", "T-Shirt", 5, 10);  // Adds T-Shirt in "Clothes" subcategory
        inventory.addItem("Clothes", "Jeans", 10, 5);    // Adds Jeans in "Clothes" subcategory
        inventory.addItem("Food", "Rice", 50, 30);       // Adds Rice in "Food" subcategory

        // Initialize Donation Data
        Donation donation1 = new Donation("DON0001", "John Doe", "kind", "food", 0, new CircularLinkedList<>(), "2024-01-23", "123 Jalan ABC", "Selangor");
        donation1.addItem("Milo", 5, "food");
        donations.add(donation1);
        updateInventoryFromDonation(donation1);

        Donation donation2 = new Donation("DON0002", "Jane Smith", "cash", null, 100.0, new CircularLinkedList<>(), "2024-02-23", "456 Jalan DEF", "Kuala Lumpur");
        donations.add(donation2);

        Donation donation3 = new Donation("DON0003", "Alice Brown", "mix", null, 50.0, new CircularLinkedList<>(), "2024-03-23", "789 Jalan GHI", "Penang");
        donation3.addItem("Books", 10, "others");
        donations.add(donation3);
        updateInventoryFromDonation(donation3);

        Donation donation4 = new Donation("DON0004", "Bob Johnson", "kind", "others", 0, new CircularLinkedList<>(), "2024-04-23", "321 Jalan JKL", "Johor");
        donation4.addItem("Pet Food", 20, "others");
        donations.add(donation4);
        updateInventoryFromDonation(donation4);


        Donation donation5 = new Donation("DON0005", "Charlie Davis", "cash", null, 200.0, new CircularLinkedList<>(), "2024-06-23", "654 Jalan MNO", "Malacca");
        donations.add(donation5);

        Donation donation6 = new Donation("DON0006", "Diana White", "mix", null, 150.0, new CircularLinkedList<>(), "2024-07-23", "987 Jalan PQR", "Sarawak");
        donation6.addItem("Toys", 15, "others");
        donations.add(donation6);
        updateInventoryFromDonation(donation6);


        Donation donation7 = new Donation("DON0007", "Edward Green", "kind", "clothes", 0, new CircularLinkedList<>(), "2024-08-23", "234 Jalan STU", "Kedah");
        donation7.addItem("Blankets", 30, "clothes");
        donations.add(donation7);
        updateInventoryFromDonation(donation7);


        Donation donation8 = new Donation("DON0008", "Fiona Blue", "cash", null, 300.0, new CircularLinkedList<>(), "2024-10-23", "567 Jalan VWX", "Sabah");
        donations.add(donation8);

        Donation donation9 = new Donation("DON0009", "George Black", "mix", null, 250.0, new CircularLinkedList<>(), "2024-11-23", "890 Jalan YZA", "Perak");
        donation9.addItem("Clothes", 40, "clothes");
        donations.add(donation9);
        updateInventoryFromDonation(donation9);


        Donation donation10 = new Donation("DON0010", "Helen Gray", "kind", "food", 0, new CircularLinkedList<>(), "2024-12-23", "123 Jalan BCD", "Pahang");
        donation10.addItem("Canned Goods", 60, "food");
        donations.add(donation10);
        updateInventoryFromDonation(donation3);
    }
    
    private void updateInventoryFromDonation(Donation donation) {
        Inventory inventory = Inventory.getInstanceOf();  // Get the singleton inventory instance

        // If Donation.Item doesn't have getSubCategory(), use donation's subcategory
        String donationSubCategory = donation.getSubCategory();

        // Add each donated item to the inventory
        for (Donation.Item donatedItem : donation.getItems()) {
            // Use a default critical level if necessary, e.g., 10

            inventory.addItem(
                donatedItem.getSubCategory() != null ? donatedItem.getSubCategory() : donationSubCategory,
                donatedItem.getItemName(),
                donatedItem.getQuantity(),
                10
            );
        }
    }

    public CircularLinkedList<Donation> getDonations() {
        return donations;
    }
}