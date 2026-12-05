package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import database.DBConnection;
import model.WaterUsage;

public class WaterUsageDAO {

    public void saveWaterUsage(WaterUsage usage) {

        String sql = "INSERT INTO Water_Usage "
                + "(irrigationId, waterAmount) VALUES (?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, usage.getIrrigationId());
            ps.setDouble(2, usage.getWaterAmount());

            ps.executeUpdate();

            System.out.println("Water Usage Saved!");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}