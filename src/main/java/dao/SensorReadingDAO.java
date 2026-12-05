
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import database.DBConnection;
import model.SensorReading;

public class SensorReadingDAO {

    public void saveReading(SensorReading reading) {

        String sql = "INSERT INTO sensor_readings "
                + "(soilMoisture, temperature, humidity) "
                + "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, reading.getSoilMoisture());
            ps.setDouble(2, reading.getTemperature());
            ps.setDouble(3, reading.getHumidity());

            ps.executeUpdate();

            System.out.println("Sensor Reading Saved!");

        } catch (Exception e) {
            System.out.println("Database Insert Failed!");
            e.printStackTrace();
        }
    }
}
