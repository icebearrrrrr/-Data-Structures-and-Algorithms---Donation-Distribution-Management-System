/*
Author: SOO ZHI WEI
*/
package control;

import entity.Donation;
import adt.CircularLinkedList;
import entity.Inventory;
import java.util.Iterator;
import java.time.LocalDate;

/**
 * DonationManagement.java
 * 
 * Handles the management of donations, including operations such as adding, removing, searching, and generating reports on donations.
 * This class provides the core functionality for maintaining and reporting donation records.
 * 
 * Author: SOO ZHI WEI
 */
public class DonationManagement {

    private CircularLinkedList<Donation> donations;
    private Inventory inventory;

    public DonationManagement(CircularLinkedList<Donation> donations) {
        this.donations = donations;
        donations = new CircularLinkedList<>();
        inventory = new Inventory();
    }

    public void addDonation(Donation donation) {
        if (donation.getCategory().equalsIgnoreCase("kind")) {
            if (donation.getSubCategory() == null || donation.getSubCategory().isEmpty()) {
                throw new IllegalArgumentException("Subcategory must be specified for 'kind' donations.");
            }
            for (Donation.Item item : donation.getItems()) {
                int criticalLevel = determineCriticalLevel(item); // Determine the critical level based on some logic
                inventory.addItem(donation.getSubCategory(), item.getItemName(), item.getQuantity(), criticalLevel);
            }
        }
        donations.add(donation);
    }
    
    public int determineCriticalLevel(Donation.Item item) {
        // Example logic: return different critical levels based on the item name
        switch (item.getItemName().toLowerCase()) {
            case "milo":
                return 20;
            case "shirts":
                return 10;
            case "books":
                return 10;
            case "pet food":
                return 10;
            case "toys":
                return 10;
            case "blankets":
                return 20;
            case "canned goods":
                return 30;
            default:
                return 15; // Default critical level
        }
    }

    public void removeDonation(String donationId) {
        Iterator<Donation> iterator = donations.iterator();
        while (iterator.hasNext()) {
            Donation donation = iterator.next();
            if (donation.getId().equals(donationId)) {
                donations.remove(donation);
                System.out.println("Donation removed successfully.");
                return;
            }
        }
        System.out.println("Donation with ID " + donationId + " not found.");
    }

    public Donation searchDonation(String donationId) {
        for (Donation donation : donations) {
            if (donation.getId().equals(donationId)) {
                return donation;
            }
        }
        return null;
    }

    public void amendDonationDetails(String donationId, Donation amendedDonation) {
        for (int i = 0; i < donations.getNumberOfEntries(); i++) {
            Donation donation = donations.get(i);
            if (donation.getId().equals(donationId)) {
                donations.set(i, amendedDonation);
                return;
            }
        }
        System.out.println("Donation with ID " + donationId + " not found.");
    }

    public CircularLinkedList<Donation> trackItemsByCategory(String category) {
        CircularLinkedList<Donation> itemByCategory = new CircularLinkedList<>();

        if (!category.equalsIgnoreCase("cash") && !category.equalsIgnoreCase("kind") && !category.equalsIgnoreCase("mix")) {
            throw new IllegalArgumentException("Invalid category. Use 'cash', 'kind', or 'mix'.");
        }

        for (Donation donation : donations) {
            boolean isCash = donation.getCashAmount() > 0;
            boolean isKind = donation.getItems() != null && !donation.getItems().isEmpty();

            if (category.equalsIgnoreCase("cash") && isCash) {
                itemByCategory.add(donation);
            } else if (category.equalsIgnoreCase("kind") && isKind) {
                itemByCategory.add(donation);
            } else if (category.equalsIgnoreCase("mix") && isCash && isKind) {
                itemByCategory.add(donation);
            }
        }
        return itemByCategory;
    }

    public CircularLinkedList<Donation> listDonationsByDonor(String donorName) {
        CircularLinkedList<Donation> donorDonations = new CircularLinkedList<>();
        for (Donation donation : donations) {
            if (donation.getDonorName().equalsIgnoreCase(donorName)) {
                donorDonations.add(donation);
            }
        }
        return donorDonations;
    }

    public void listDonations() {
        for (Donation donation : donations) {
            System.out.println(donation);
        }
    }

    public CircularLinkedList<Donation> filterDonationsByCriteria(String itemName) {
        CircularLinkedList<Donation> filteredDonations = new CircularLinkedList<>();
        for (Donation donation : donations) {
            if (donation.getItems() != null) {
                for (Donation.Item item : donation.getItems()) {
                    if (item.getItemName().equalsIgnoreCase(itemName)) {
                        filteredDonations.add(donation);
                        break;
                    }
                }
            }
        }
        return filteredDonations;
    }

    public CircularLinkedList<Donation> filterDonationsByCashAmount(double minCashAmount) {
        CircularLinkedList<Donation> filteredDonations = new CircularLinkedList<>();
        for (Donation donation : donations) {
            if (donation.getCashAmount() >= minCashAmount) {
                filteredDonations.add(donation);
            }
        }
        return filteredDonations;
    }

    public CircularLinkedList<Donation> filterDonationsByItemQuantity(int minQuantity) {
        CircularLinkedList<Donation> filteredDonations = new CircularLinkedList<>();
        for (Donation donation : donations) {
            if (donation.getItems() != null) {
                for (Donation.Item item : donation.getItems()) {
                    if (item.getQuantity() >= minQuantity) {
                        filteredDonations.add(donation);
                        break;
                    }
                }
            }
        }
        return filteredDonations;
    }

    public class CategoryCount {
        private String category;
        private int count;

        public CategoryCount(String category) {
            this.category = category;
            this.count = 0;
        }

        public String getCategory() {
            return category;
        }

        public int getCount() {
            return count;
        }

        public void increment() {
            count++;
        }
    }
    
    public void generateSummaryReport() {
        int totalDonations = 0;
        double totalCash = 0.0;

        // Initialize arrays for categories and subcategories
        String[] categories = {"cash", "kind", "mix"};
        String[] subcategories = {"food", "clothes", "others"};
        int[][] categoryCountsByQuarter = new int[4][categories.length];
        int[][][] subcategoryCountsByQuarter = new int[4][categories.length][subcategories.length];

        // Initialize counts
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < categories.length; j++) {
                categoryCountsByQuarter[i][j] = 0;
                for (int k = 0; k < subcategories.length; k++) {
                    subcategoryCountsByQuarter[i][j][k] = 0;
                }
            }
        }

        // CircularLinkedList to group donations by quarter
        CircularLinkedList<CircularLinkedList<Donation>> donationsByQuarter = new CircularLinkedList<>();
        // Create lists for each quarter
        for (int i = 1; i <= 4; i++) {
            donationsByQuarter.add(new CircularLinkedList<>());
        }

        // Process each donation in the donations list
        for (Donation donation : donations) {
            totalDonations++;
            totalCash += donation.getCashAmount();

            // Determine the quarter of the donation date
            LocalDate date = LocalDate.parse(donation.getDonationDate());
            int monthValue = date.getMonthValue();
            int quarter = (monthValue - 1) / 3 + 1;
            String quarterLabel = "Quarter" + quarter + " " + date.getYear();

            // Add the donation to the respective quarter list
            CircularLinkedList<Donation> quarterList = donationsByQuarter.get(quarter - 1);
            quarterList.add(donation);

            // Find index for the category
            int categoryIndex = -1;
            for (int i = 0; i < categories.length; i++) {
                if (categories[i].equalsIgnoreCase(donation.getCategory())) {
                    categoryIndex = i;
                    break;
                }
            }

            if (categoryIndex != -1) {
                categoryCountsByQuarter[quarter - 1][categoryIndex]++;

                // Process items for 'kind' and 'mix' categories
                if (donation.getCategory().equalsIgnoreCase("kind") || donation.getCategory().equalsIgnoreCase("mix")) {
                    for (Donation.Item item : donation.getItems()) {
                        int subcategoryIndex = -1;
                        for (int i = 0; i < subcategories.length; i++) {
                            if (subcategories[i].equalsIgnoreCase(item.getSubCategory())) {
                                subcategoryIndex = i;
                                break;
                            }
                        }

                        if (subcategoryIndex != -1) {
                            subcategoryCountsByQuarter[quarter - 1][categoryIndex][subcategoryIndex]++;
                        }
                    }
                }
            }
        }

        // Print the summary report
        System.out.println("Summary Report:");
        System.out.println("Total Donations: " + totalDonations);
        System.out.println("Total Cash Amount: $" + totalCash);

        // Print sorted donations by quarter
        System.out.println("\nSorted Donations by Quarter and State:");
        for (int i = 0; i < donationsByQuarter.size(); i++) {
            CircularLinkedList<Donation> quarterList = donationsByQuarter.get(i);
            String quarterLabel = "Quarter" + (i + 1) + " " + LocalDate.now().getYear();
            System.out.println("\n" + quarterLabel + ":");
            for (Donation donation : quarterList) {
                System.out.println(" - Donation ID: " + donation.getId() + ", State: " + donation.getState() + ", Amount: $" + donation.getCashAmount());
            }

            // Print donations by category and subcategory for each quarter
            System.out.println("Donations by Category and Subcategory:");
            for (int j = 0; j < categories.length; j++) {
                if (categoryCountsByQuarter[i][j] > 0) { // Only display if there are donations
                    System.out.println(" - " + categories[j] + ": " + categoryCountsByQuarter[i][j] + " donations");
                    if (categories[j].equalsIgnoreCase("kind") || categories[j].equalsIgnoreCase("mix")) {
                        for (int k = 0; k < subcategories.length; k++) {
                            if (subcategoryCountsByQuarter[i][j][k] > 0) { // Only display if there are items
                                System.out.println("   - " + subcategories[k] + ": " + subcategoryCountsByQuarter[i][j][k] + " items");
                            }
                        }
                    }
                }
            }
        }
    }
}