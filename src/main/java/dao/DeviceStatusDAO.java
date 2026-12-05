package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import database.DBConnection;
import model.DeviceStatus;

public class DeviceStatusDAO {

    public void saveDeviceStatus(DeviceStatus device) {

        String sql = "INSERT INTO Device_Status "
                + "(deviceName, isOnline) VALUES (?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, device.getDeviceName());
            ps.setBoolean(2, device.isOnline());

            ps.executeUpdate();

            System.out.println("Device Status Saved!");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}