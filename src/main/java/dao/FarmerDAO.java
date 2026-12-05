package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import database.DBConnection;
import model.Farmer;

public class FarmerDAO {

    public void saveFarmer(Farmer farmer) {

        String sql = "INSERT INTO Farmer "
                + "(farmerName, phoneNumber, location) "
                + "VALUES (?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, farmer.getFarmerName());
            ps.setString(2, farmer.getPhoneNumber());
            ps.setString(3, farmer.getLocation());

            ps.executeUpdate();

            System.out.println("Farmer Details Saved!");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}