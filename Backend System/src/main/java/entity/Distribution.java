/*
Author: CHEW RUI AN
*/
package entity;

import adt.SinglyLinkedList;

public class Distribution {
    private String distributionId;
    private String doneeId;
    private String date;
    private SinglyLinkedList<Item> items;

    public Distribution(String distributionId, String doneeId, String date) {
        this.distributionId = distributionId;
        this.doneeId = doneeId;
        this.date = date;
        this.items = new SinglyLinkedList<>();
    }

    // Getters
    public String getDistributionId() {
        return distributionId;
    }

    public String getDoneeId() {
        return doneeId;
    }

    public String getDate() {
        return date;
    }

    public SinglyLinkedList<Item> getItems() {
        return items;
    }

    // Setters
    public void setDoneeId(String doneeId) {
        this.doneeId = doneeId;
    }

    public void setDate(String date) {
        this.date = date;
    }

    // Methods
    public void addItem(Item item) {
        items.add(item);
    }
}
