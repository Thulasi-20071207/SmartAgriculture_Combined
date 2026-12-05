package dao;

import model.Farmer;

public class TestFarmer {

    public static void main(String[] args) {

        Farmer farmer = new Farmer(
            0,
            "Ravi",
            "9876543210",
            "Chennai"
        );

        FarmerDAO dao = new FarmerDAO();

        dao.saveFarmer(farmer);
    }
}