package dao;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import adt.SinglyLinkedList;
import entity.Distribution;
import entity.Distribution.Item;

/**
 * DAO class for initializing distribution data.
 * 
 * Author: CHEW RUI AN
 */
public class DistributionDao {
    private static final String DATE_FORMAT = "yyyy-MM-dd";
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat(DATE_FORMAT);

    /**
     * Initializes data for distributions and returns a list of distributions.
     * 
     * @return A SinglyLinkedList of Distribution objects.
     */
    public static SinglyLinkedList<Distribution> initializeData() {
        SinglyLinkedList<Distribution> distributions = new SinglyLinkedList<>();

        // Sample data
        addDistribution(distributions, "DIST0001", "DNE0001", "2024-09-01", 
                        new Item("(Distributed) Towels", 10, 1), new Item("(Distributed) Jackets", 5, 1));
        addDistribution(distributions, "DIST0002", "DNE0002", "2024-09-02", 
                        new Item("(Distributed) Bottles", 8, 1), new Item("(Distributed) Cups", 12, 1));
        addDistribution(distributions, "DIST0003", "DNE0003", "2024-09-03", 
                        new Item("(Distributed) Plates", 6, 1), new Item("(Distributed) Tissues", 15, 1));
        addDistribution(distributions, "DIST0004", "DNE0004", "2024-09-04", 
                        new Item("(Distributed) Cables", 7, 1), new Item("(Distributed) Wallets", 3, 1));
        addDistribution(distributions, "DIST0005", "DNE0005", "2024-09-05", 
                        new Item("(Distributed) Phones", 2, 1), new Item("(Distributed) Pendants", 9, 1));
        addDistribution(distributions, "DIST0006", "DNE0006", "2024-09-06", 
                        new Item("(Distributed) Towels", 12, 1), new Item("(Distributed) Jackets", 4, 1));
        addDistribution(distributions, "DIST0007", "DNE0007", "2024-09-07", 
                        new Item("(Distributed) Bottles", 10, 1), new Item("(Distributed) Cups", 8, 1));
        addDistribution(distributions, "DIST0008", "DNE0008", "2024-09-08", 
                        new Item("(Distributed) Plates", 5, 1), new Item("(Distributed) Tissues", 18, 1));
        addDistribution(distributions, "DIST0009", "DNE0009", "2024-09-09", 
                        new Item("(Distributed) Cables", 6, 1), new Item("(Distributed) Wallets", 7, 1));
        addDistribution(distributions, "DIST0010", "DNE0010", "2024-09-10", 
                        new Item("(Distributed) Phones", 3, 1), new Item("(Distributed) Pendants", 8, 1));

        return distributions;
    }

    /**
     * Helper method to add a Distribution to the list.
     * 
     * @param distributions The list to add the distribution to.
     * @param distributionID The ID of the distribution.
     * @param doneeID The ID of the donee.
     * @param dateStr The date of the distribution in string format.
     * @param items The array of items in the distribution.
     */
    private static void addDistribution(SinglyLinkedList<Distribution> distributions, 
                                         String distributionID, String doneeID, 
                                         String dateStr, Item... items) {
        try {
            Date date = dateFormat.parse(dateStr);
            Distribution distribution = new Distribution(distributionID, doneeID, date);

            for (Item item : items) {
                distribution.addItem(item);
            }

            distributions.add(distribution);
        } catch (ParseException e) {
            System.out.println("Error parsing date: " + e.getMessage());
        }
    }
}
