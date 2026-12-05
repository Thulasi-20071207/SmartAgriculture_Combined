package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import database.DBConnection;
import model.Crop;

public class CropDAO {

    public void saveCrop(Crop crop, int farmerId) {

        String sql = "INSERT INTO Crop_Details "
                + "(farmerId, cropName, cropType, plantingDate) "
                + "VALUES (?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, farmerId);
            ps.setString(2, crop.getCropName());
            ps.setString(3, crop.getCropType());
            ps.setDate(4, java.sql.Date.valueOf(crop.getPlantingDate()));

            ps.executeUpdate();

            System.out.println("Crop Details Saved!");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}