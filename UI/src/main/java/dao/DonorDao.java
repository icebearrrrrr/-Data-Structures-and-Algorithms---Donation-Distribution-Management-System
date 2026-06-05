/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import adt.ArrayList;
import entity.Donor;

/**
 *
 * @author sjmak
 */
public class DonorDao {
    private ArrayList<Donor> donor = new ArrayList<>();
    
    public DonorDao(){
        initDonor();
    }

    public void initDonor(){
        donor.add(new Donor( "DNOR0001", "Vivian", "011-2345678","Organization"));
        donor.add(new Donor( "DNOR0002", "William", "012-0001111","Individual"));
        donor.add(new Donor( "DNOR0003", "Sarah", "013-2223333","Organization"));
        donor.add(new Donor( "DNOR0004", "Micheal", "014-3334444","Individual"));
        donor.add(new Donor( "DNOR0005", "Sandra", "015-5556666","Organization"));
        donor.add(new Donor( "DNOR0006", "Hannah", "016-9992222","Individual"));
        donor.add(new Donor( "DNOR0007", "Gerald", "017-5550000","Organization"));
        donor.add(new Donor( "DNOR0008", "Benson", "018-3336666","Individual"));
        donor.add(new Donor( "DNOR0009", "Laura", "019-8881111","Organization"));
        donor.add(new Donor( "DNOR0010", "Jessica", "010-8989898","Individual"));
    }
    
    public ArrayList<Donor> getDonor() {
        return donor;
    }
}