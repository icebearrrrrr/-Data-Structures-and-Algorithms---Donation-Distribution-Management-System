/*
Author: CHEW RUI AN
*/
package control;

import adt.SinglyLinkedList;
import entity.Distribution;
import entity.Item;

public class DistributionManagement {
    private SinglyLinkedList<Distribution> distributionList;

    public DistributionManagement() {
        this.distributionList = new SinglyLinkedList<>();
    }

    public boolean addDistribution(Distribution distribution) {
        if (distribution == null || distribution.getDistributionId() == null) {
            return false; // Invalid distribution or ID
        }

        Distribution existing = distributionList.find(distribution);
        if (existing != null) {
            return false; // Distribution with the same ID already exists
        }

        distributionList.add(distribution);
        return true; // Successfully added
    }

    public boolean updateDistribution(String distributionId, Distribution updatedDistribution) {
        Distribution existing = trackDistribution(distributionId);
        if (existing != null) {
            existing.setDoneeId(updatedDistribution.getDoneeId());
            existing.setDate(updatedDistribution.getDate());

            SinglyLinkedList<Item> newItems = updatedDistribution.getItems();
            existing.getItems().clear();
            for (Item item : newItems.toList()) {
                existing.addItem(item);
            }
            return true;
        }
        return false; // Distribution not found
    }

    public Distribution trackDistribution(String distributionId) {
        for (Distribution distribution : distributionList.toList()) {
            if (distribution.getDistributionId().equals(distributionId)) {
                return distribution;
            }
        }
        return null; // Distribution not found
    }

    public String generateSummaryReport() {
        int totalDistributions = 0;
        int totalItems = 0;
        StringBuilder report = new StringBuilder();

        report.append("Distribution Summary Report\n");
        report.append("============================\n");

        for (Distribution distribution : distributionList.toList()) {
            totalDistributions++;
            totalItems += distribution.getItems().size();

            report.append("Distribution ID: ").append(distribution.getDistributionId()).append("\n");
            report.append("Donee ID: ").append(distribution.getDoneeId()).append("\n");
            report.append("Date: ").append(distribution.getDate()).append("\n");
            report.append("Items:\n");
            for (Item item : distribution.getItems().toList()) {
                report.append("  Item ID: ").append(item.getItemId()).append(", ");
                report.append("Quantity: ").append(item.getQuantity()).append(", ");
                report.append("Description: ").append(item.getDescription()).append("\n");
            }
            report.append("\n");
        }

        report.append("Total Distributions: ").append(totalDistributions).append("\n");
        report.append("Total Items Distributed: ").append(totalItems).append("\n");

        return report.toString();
    }
}
