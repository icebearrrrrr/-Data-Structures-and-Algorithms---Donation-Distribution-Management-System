/*
Author: TERRANCE TAI CHENG JU
*/
package entity;

public class Donee {
    private String doneeId;
    private String name;
    private String type; // Individual, Organization, or Family

    public Donee(String doneeId, String name, String type) {
        this.doneeId = doneeId;
        this.name = name;
        this.type = type;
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

    @Override
    public String toString() {
        return "Donee ID: " + doneeId + ", Name: " + name + ", Type: " + type;
    }
}