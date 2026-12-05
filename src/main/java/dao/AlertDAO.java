package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import database.DBConnection;
import model.Alert;

public class AlertDAO {

    public void saveAlert(Alert alert) {

        String sql = "INSERT INTO Alerts "
                + "(alertType, alertMessage, isRead) "
                + "VALUES (?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, alert.getAlertType());
            ps.setString(2, alert.getAlertMessage());
            ps.setBoolean(3, alert.isRead());

            ps.executeUpdate();

            System.out.println("Alert Saved!");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}