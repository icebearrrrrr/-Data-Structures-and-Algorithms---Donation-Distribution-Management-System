/**
 *
 * @author Terrance Tai Cheng Ju
 */

package dao;

import adt.ArrayList;
import adt.LinkedQueue;
import entity.Donee;


public class DoneeDao {
    private LinkedQueue<Donee> doneesQueue = new LinkedQueue<>();
    
    public DoneeDao(){
        initDonee();
    }

    public void initDonee(){
        ArrayList<String> needs1 = new ArrayList<>();
        ArrayList<String> needs2 = new ArrayList<>();
        ArrayList<String> needs3 = new ArrayList<>();
        ArrayList<String> needs4 = new ArrayList<>();
        ArrayList<String> needs5 = new ArrayList<>();
        ArrayList<String> needs6 = new ArrayList<>();
        ArrayList<String> needs7 = new ArrayList<>();
        ArrayList<String> needs8 = new ArrayList<>();
        ArrayList<String> needs9 = new ArrayList<>();
        ArrayList<String> needs10 = new ArrayList<>();
        
        needs1.add("Food Supplies");           
        needs1.add("Clothing");

        needs2.add("School Supplies");
        needs2.add("Books");

        needs3.add("Medical Equipment");       
        needs3.add("Healthcare Volunteers");

        needs4.add("Pet Food");
        needs4.add("Shelter for Animals");

        needs5.add("School Supplies");          
        needs5.add("Cash Donation for Rent");

        needs6.add("Educational Toys");
        needs6.add("School Supplies");         

        needs7.add("Medicine");
        needs7.add("Wheelchairs");

        needs8.add("Sports Equipment");
        needs8.add("Tutors for After-School Programs");

        needs9.add("Bedding and Linens");
        needs9.add("Temporary Shelter");

        needs10.add("Emergency Supplies");
        needs10.add("Medical Equipment");      

        
        // Initialize Donee Data
        Donee donee1 = new Donee("DNEE0001", "Community Center", "Individual", "community@example.com", "123-456-7890", needs1);
        Donee donee2 = new Donee("DNEE0002", "Orphanage", "Organization", "orphanage@example.com", "123-456-7891", needs2);
        Donee donee3 = new Donee("DNEE0003", "Old Age Home", "Organization", "oldagehome@example.com", "123-456-7892", needs3);
        Donee donee4 = new Donee("DNEE0004", "Animal Shelter", "Organization", "animalshelter@example.com", "123-456-7893", needs4);
        Donee donee5 = new Donee("DNEE0005", "Food Bank", "Organization", "foodbank@example.com", "123-456-7894", needs5);
        Donee donee6 = new Donee("DNEE0006", "Children's Home", "Organization", "childrenshome@example.com", "123-456-7895", needs6);
        Donee donee7 = new Donee("DNEE0007", "Charity Hospital", "Organization", "charityhospital@example.com", "123-456-7896", needs7);
        Donee donee8 = new Donee("DNEE0008", "Youth Center", "Organization", "youthcenter@example.com", "123-456-7897", needs8);
        Donee donee9 = new Donee("DNEE0009", "Homeless Shelter", "Organization", "homelessshelter@example.com", "123-456-7898", needs9);
        Donee donee10 = new Donee("DNEE0010", "Disaster Relief", "Organization", "disasterrelief@example.com", "123-456-7899", needs10);
        
        // Add Donee objects to CircularLinkedList and LinkedQueue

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
    }
    
    public LinkedQueue<Donee> getDoneesQueue() {
        return doneesQueue;
    }
         
}
