
/*
Author: CHEW RUI AN
*/
package entity;

public class Item {
    private String itemId;
    private int quantity;
    private String description;

    public Item(String itemId, int quantity, String description) {
        this.itemId = itemId;
        this.quantity = quantity;
        this.description = description;
    }

    public String getItemId() {
        return itemId;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getDescription() {
        return description;
    }
}
