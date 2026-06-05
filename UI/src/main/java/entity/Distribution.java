package entity;

import java.util.Date;
import adt.SinglyLinkedList;

/**
 * Represents a distribution of donations to a donee.
 * 
 * Author: CHEW RUI AN
 */
public class Distribution {
    private String distributionID;
    private String doneeID;
    private Date date;
    private SinglyLinkedList<Item> items;

    public Distribution(String distributionID, String doneeID, Date date) {
        this.distributionID = distributionID;
        this.doneeID = doneeID;
        this.date = date;
        this.items = new SinglyLinkedList<>();
    }

    public String getDistributionID() {
        return distributionID;
    }

    public String getDoneeID() {
        return doneeID;
    }

    public Date getDate() {
        return date;
    }

    public SinglyLinkedList<Item> getItems() {
        return items;
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void removeItem(String itemName) {
        SinglyLinkedList.Node<Item> current = items.getHead();
        SinglyLinkedList.Node<Item> previous = null;

        while (current != null) {
            if (current.data.getItemName().equalsIgnoreCase(itemName)) {
                if (previous == null) {
                    items.setHead(current.next);
                } else {
                    previous.next = current.next;
                }
                return;
            }
            previous = current;
            current = current.next;
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Distribution ID: ").append(distributionID).append("\n");
        sb.append("Donee ID: ").append(doneeID).append("\n");
        sb.append("Date: ").append(date).append("\n");
        sb.append("Items:\n");

        for (Item item : items) {
            sb.append(" - ").append(item.getItemName()).append(" (Quantity: ").append(item.getQuantity()).append(")\n");
        }

        return sb.toString();
    }

    public void setDoneeID(String newDoneeID) {
        this.doneeID = newDoneeID;
    }

    public void setDate(Date newDate) {
        this.date = newDate;
    }

    public static class Item {
        private String itemName;
        private int quantity;
        private int criticalLevel;

        public Item(String itemName, int quantity, int criticalLevel) {
            this.itemName = itemName;
            this.quantity = quantity;
            this.criticalLevel = criticalLevel;
        }

        public String getItemName() {
            return itemName;
        }

        public void setItemName(String itemName) {
            this.itemName = itemName;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public int getCriticalLevel() {
            return criticalLevel;
        }

        public void setCriticalLevel(int criticalLevel) {
            this.criticalLevel = criticalLevel;
        }

       
    }
}
