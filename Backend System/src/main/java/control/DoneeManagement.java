/*
Author: TERRANCE TAI CHENG JU
*/
package control;

import entity.Donee;
import adt.CustomQueue;
import dao.DataInitializer;
import java.util.Scanner;
import java.util.function.Predicate;

public class DoneeManagement {
    private CustomQueue<Donee> doneeQueue;
    private Scanner scanner;

    public DoneeManagement() {
        DataInitializer dataInitializer = new DataInitializer();
        this.doneeQueue = dataInitializer.getDoneesQueue();  // Use the queue from the DataInitializer instance
        this.scanner = new Scanner(System.in);
    }

    public void addDonee(Donee donee) {
        doneeQueue.enqueue(donee);
        System.out.println("Donee added: " + donee);
    }

    // Modified removeDonee method to allow user selection
    public void removeDonee() {
        System.out.println("Choose a Donee to remove:");
        CustomQueue<Donee> tempQueue = new CustomQueue<>();
        int index = 1;

        while (!doneeQueue.isEmpty()) {
            Donee donee = doneeQueue.dequeue();
            System.out.println(index + ". " + donee);
            tempQueue.enqueue(donee);
            index++;
        }

        // Ask user to choose the Donee to remove
        int choice = scanner.nextInt();
        scanner.nextLine();  // Consume newline

        // Reset index and go through the tempQueue to find and remove the chosen Donee
        index = 1;
        boolean removed = false;

        while (!tempQueue.isEmpty()) {
            Donee donee = tempQueue.dequeue();
            if (index == choice) {
                System.out.println("Donee removed: " + donee);
                removed = true;
            } else {
                doneeQueue.enqueue(donee);
            }
            index++;
        }

        if (!removed) {
            System.out.println("Invalid choice. No Donee removed.");
        }
    }

    public void updateDonee(String doneeId, String newName, String newType) {
        CustomQueue<Donee> tempQueue = new CustomQueue<>();
        boolean updated = false;

        while (!doneeQueue.isEmpty()) {
            Donee donee = doneeQueue.dequeue();
            if (donee.getDoneeId().equals(doneeId)) {
                donee.setName(newName);
                donee.setType(newType);
                updated = true;
            }
            tempQueue.enqueue(donee);
        }

        doneeQueue = tempQueue;

        if (updated) {
            System.out.println("Donee updated: ID = " + doneeId + ", New Name = " + newName + ", New Type = " + newType);
        } else {
            System.out.println("Donee not found with ID: " + doneeId);
        }
    }

    public void searchDonee(String doneeId) {
        CustomQueue<Donee> tempQueue = new CustomQueue<>();
        Donee foundDonee = null;

        while (!doneeQueue.isEmpty()) {
            Donee donee = doneeQueue.dequeue();
            if (donee.getDoneeId().equals(doneeId)) {
                foundDonee = donee;
            }
            tempQueue.enqueue(donee);
        }

        doneeQueue = tempQueue;

        if (foundDonee != null) {
            System.out.println("Donee found: " + foundDonee);
        } else {
            System.out.println("Donee not found with ID: " + doneeId);
        }
    }

    public void listDonees() {
        CustomQueue<Donee> tempQueue = new CustomQueue<>();

        System.out.println("Listing all donees:");
        while (!doneeQueue.isEmpty()) {
            Donee donee = doneeQueue.dequeue();
            System.out.println(donee);
            tempQueue.enqueue(donee);
        }

        doneeQueue = tempQueue;
    }
}
