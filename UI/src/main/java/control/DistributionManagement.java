package control;

import entity.Distribution;
import entity.Inventory;
import adt.SinglyLinkedList;

/**
 * Manages distributions of donations.
 * 
 * Author: CHEW RUI AN
 */
public class DistributionManagement {
    private static SinglyLinkedList<Distribution> distributions = new SinglyLinkedList<>();

    // Add a distribution to the list
    public void addDistribution(Distribution distribution) {
        distributions.add(distribution);
        updateInventory(distribution);
    }

    // Remove a distribution by its ID
    public void removeDistribution(String distributionID) {
        SinglyLinkedList.Node<Distribution> current = distributions.getHead();
        SinglyLinkedList.Node<Distribution> previous = null;

        while (current != null) {
            if (current.data.getDistributionID().equals(distributionID)) {
                if (previous == null) {
                    distributions.setHead(current.next);
                } else {
                    previous.next = current.next;
                }
                return;
            }
            previous = current;
            current = current.next;
        }
    }

    // Track (search) a distribution by its ID
    public Distribution trackDistribution(String distributionID) {
        for (Distribution distribution : distributions) {
            if (distribution.getDistributionID().equals(distributionID)) {
                return distribution;
            }
        }
        return null;
    }

    // Generate a summary report of all distributions
    public void generateSummaryReport() {
        for (Distribution distribution : distributions) {
            System.out.println(distribution);
            System.out.println("----------------------------------------");
        }
    }



    // Update inventory based on the distribution
  // Update inventory based on the distribution
    // Update inventory based on the distribution
    public void updateInventory(Distribution distribution) {
        Inventory inventory = Inventory.getInstanceOf();

        for (Distribution.Item item : distribution.getItems()) {
            String itemName = item.getItemName();
            int quantity = item.getQuantity();

            // Iterate through inventory and update quantities
            boolean itemFound = false;  // 新增标志位，用于标记是否找到对应的物品
            for (Inventory.InventoryEntry entry : inventory) {
                for (Inventory.Item inventoryItem : entry.getItems()) {
                    if (inventoryItem.getItemName().equalsIgnoreCase(itemName)) {
                        inventoryItem.setQuantity(inventoryItem.getQuantity() - quantity);
                        itemFound = true;  // 标记已找到该物品
                        // Optionally, check if item is below critical level and update history
                        if (inventoryItem.isCritical()) {
                            inventory.getCriticalItemsHistory().add(inventoryItem);
                        }
                        break;  // 跳出当前循环，继续处理下一个分发物品
                    }
                }
                if (itemFound) {
                    break;  // 如果找到物品，跳出外层循环，继续处理下一个分发物品
                }
            }
            if (itemFound) {
                // Update item name in Distribution to indicate it has been distributed
                item.setItemName("(Distributed) " + itemName);
            } else {
                System.out.println("Warning: Item '" + itemName + "' not found in inventory.");
            }
        }
    }
    
}
