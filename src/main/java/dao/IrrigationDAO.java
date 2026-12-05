package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import database.DBConnection;
import model.Irrigation;

public class IrrigationDAO {

    public void saveIrrigation(Irrigation irrigation) {

        String sql = "INSERT INTO Irrigation_History "
                + "(cropId, pumpStatus, estimatedWaterUsage, startTime, endTime) "
                + "VALUES (?, ?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, irrigation.getCropId());
            ps.setBoolean(2, irrigation.isPumpStatus());
            ps.setDouble(3, irrigation.getEstimatedWaterUsage());
            ps.setTimestamp(4, java.sql.Timestamp.valueOf(irrigation.getStartTime()));
            ps.setTimestamp(5, java.sql.Timestamp.valueOf(irrigation.getEndTime()));

            ps.executeUpdate();

            System.out.println("Irrigation Details Saved!");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}