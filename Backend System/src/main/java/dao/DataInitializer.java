
package dao;

import entity.Inventory;
import entity.Donor;
import entity.Donee;
import entity.Donation;
import adt.CircularLinkedList;
import adt.CustomQueue;

/**
 * DataInitializer class to set up initial data for inventories, donors, donees, and donations.
 *
 * This class initializes predefined data and adds it to circular linked lists.
 * 
 * Author: SOO ZHI WEI
 */
public class DataInitializer {

    private CircularLinkedList<Inventory> inventories = new CircularLinkedList<>();
    private CircularLinkedList<Donor> donors = new CircularLinkedList<>();
    private CircularLinkedList<Donee> doneesCircularList = new CircularLinkedList<>();
    private CircularLinkedList<Donation> donations = new CircularLinkedList<>();
    
        // Add a CustomQueue for Donees
    private CustomQueue<Donee> doneesQueue = new CustomQueue<>();

    public DataInitializer() {
        initializeData();
    }

    private void initializeData() {
        // Initialize Inventory Data
        Inventory inventory1 = new Inventory();
        inventory1.addItem("food", "Milo", 10, 20);
        inventory1.addItem("clothes", "Shirts", 50, 10);
        inventory1.addItem("others", "Books", 30, 10);
        inventories.add(inventory1);

        // Initialize Donor Data
        donors.add(new Donor("DNOR0001", "John Doe", "john@example.com", "123-456-7890"));
        donors.add(new Donor("DNOR0002", "Jane Smith", "jane@example.com", "098-765-4321"));
        donors.add(new Donor("DNOR0003", "Alice Brown", "alice@example.com", "111-222-3333"));
        donors.add(new Donor("DNOR0004", "Bob Johnson", "bob@example.com", "444-555-6666"));
        donors.add(new Donor("DNOR0005", "Charlie Davis", "charlie@example.com", "777-888-9999"));
        donors.add(new Donor("DNOR0006", "Diana White", "diana@example.com", "222-333-4444"));
        donors.add(new Donor("DNOR0007", "Edward Green", "edward@example.com", "555-666-7777"));
        donors.add(new Donor("DNOR0008", "Fiona Blue", "fiona@example.com", "888-999-0000"));
        donors.add(new Donor("DNOR0009", "George Black", "george@example.com", "333-444-5555"));
        donors.add(new Donor("DNOR0010", "Helen Gray", "helen@example.com", "666-777-8888"));

        // Initialize Donee Data
        Donee donee1 = new Donee("DNEE0001", "Community Center", "Individual");
        Donee donee2 = new Donee("DNEE0002", "Orphanage", "Organization");
        Donee donee3 = new Donee("DNEE0003", "Old Age Home", "Organization");
        Donee donee4 = new Donee("DNEE0004", "Animal Shelter", "Organization");
        Donee donee5 = new Donee("DNEE0005", "Food Bank", "Organization");
        Donee donee6 = new Donee("DNEE0006", "Children's Home", "Organization");
        Donee donee7 = new Donee("DNEE0007", "Charity Hospital", "Organization");
        Donee donee8 = new Donee("DNEE0008", "Youth Center", "Organization");
        Donee donee9 = new Donee("DNEE0009", "Homeless Shelter", "Organization");
        Donee donee10 = new Donee("DNEE0010", "Disaster Relief", "Organization");
        
        // Add Donee objects to CircularLinkedList and CustomQueue
        doneesCircularList.add(donee1);
        doneesCircularList.add(donee2);
        doneesCircularList.add(donee3);
        doneesCircularList.add(donee4);
        doneesCircularList.add(donee5);
        doneesCircularList.add(donee6);
        doneesCircularList.add(donee7);
        doneesCircularList.add(donee8);
        doneesCircularList.add(donee9);
        doneesCircularList.add(donee10);

        // If you are using a queue structure as well
        doneesQueue.enqueue(donee1);
        doneesQueue.enqueue(donee2);
        doneesQueue.enqueue(donee3);
        doneesQueue.enqueue(donee4);
        doneesQueue.enqueue(donee5);
        doneesQueue.enqueue(donee6);
        doneesQueue.enqueue(donee7);
        doneesQueue.enqueue(donee8);
        doneesQueue.enqueue(donee9);
        doneesQueue.enqueue(donee10);

        // Initialize Donation Data
        Donation donation1 = new Donation("DON0001", "John Doe", "kind", "food", 0, new CircularLinkedList<>(), "2024-01-23", "123 Jalan ABC", "Selangor");
        donation1.addItem("Milo", 5, "food");
        donations.add(donation1);

        Donation donation2 = new Donation("DON0002", "Jane Smith", "cash", null, 100.0, new CircularLinkedList<>(), "2024-02-23", "456 Jalan DEF", "Kuala Lumpur");
        donations.add(donation2);

        Donation donation3 = new Donation("DON0003", "Alice Brown", "mix", null, 50.0, new CircularLinkedList<>(), "2024-03-23", "789 Jalan GHI", "Penang");
        donation3.addItem("Books", 10, "others");
        donations.add(donation3);

        Donation donation4 = new Donation("DON0004", "Bob Johnson", "kind", "others", 0, new CircularLinkedList<>(), "2024-04-23", "321 Jalan JKL", "Johor");
        donation4.addItem("Pet Food", 20, "others");
        donations.add(donation4);

        Donation donation5 = new Donation("DON0005", "Charlie Davis", "cash", null, 200.0, new CircularLinkedList<>(), "2024-06-23", "654 Jalan MNO", "Malacca");
        donations.add(donation5);

        Donation donation6 = new Donation("DON0006", "Diana White", "mix", null, 150.0, new CircularLinkedList<>(), "2024-07-23", "987 Jalan PQR", "Sarawak");
        donation6.addItem("Toys", 15, "others");
        donations.add(donation6);

        Donation donation7 = new Donation("DON0007", "Edward Green", "kind", "clothes", 0, new CircularLinkedList<>(), "2024-08-23", "234 Jalan STU", "Kedah");
        donation7.addItem("Blankets", 30, "clothes");
        donations.add(donation7);

        Donation donation8 = new Donation("DON0008", "Fiona Blue", "cash", null, 300.0, new CircularLinkedList<>(), "2024-10-23", "567 Jalan VWX", "Sabah");
        donations.add(donation8);

        Donation donation9 = new Donation("DON0009", "George Black", "mix", null, 250.0, new CircularLinkedList<>(), "2024-11-23", "890 Jalan YZA", "Perak");
        donation9.addItem("Clothes", 40, "clothes");
        donations.add(donation9);

        Donation donation10 = new Donation("DON0010", "Helen Gray", "kind", "food", 0, new CircularLinkedList<>(), "2024-12-23", "123 Jalan BCD", "Pahang");
        donation10.addItem("Canned Goods", 60, "food");
        donations.add(donation10);
    }

    // Getter method to provide access to inventories
    public CircularLinkedList<Inventory> getInventories() {
        return inventories;
    }

    public CircularLinkedList<Donor> getDonors() {
        return donors;
    }

    public CircularLinkedList<Donee> getDoneesCircularList() {
        return doneesCircularList;
    }

    public CustomQueue<Donee> getDoneesQueue() {
        return doneesQueue;
    }
    public CircularLinkedList<Donation> getDonations() {
        return donations;
    }
}