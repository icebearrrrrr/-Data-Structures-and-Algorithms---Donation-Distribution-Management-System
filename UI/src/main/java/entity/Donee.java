/**
 *
 * @author Terrance Tai Cheng Ju
 */
package entity;
import adt.ArrayList;

public class Donee {
    private String doneeId;
    private String name;
    private String type; // Individual, Organization, or Family
    private String email;
    private String phone;
    private ArrayList<String> needs;
    
    public Donee(String doneeId, String name, String type, String email, String phone, ArrayList<String> needs) {
        this.doneeId = doneeId;
        this.name = name;
        this.type = type;
        this.email = email;
        this.phone = phone;
        this.needs = needs;
    }

    public String getDoneeId() {
        return doneeId;
    }

    public void setDoneeId(String doneeId) {
        this.doneeId = doneeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public ArrayList<String> getNeeds() {
        return needs;
    }

    public void setNeeds(ArrayList<String> needs) {
        this.needs = needs;
    }

    

    @Override
    public String toString() {
        return "Donee Information:\n" +
               "------------------\n" +
               "Donee ID : " + doneeId + "\n" +
               "Name     : " + name + "\n" +
               "Type     : " + type + "\n" +
               "Email    : " + email + "\n" +
               "Phone    : " + phone + "\n" +
               "Needs    : \n" + needs + "\n";
    }
}