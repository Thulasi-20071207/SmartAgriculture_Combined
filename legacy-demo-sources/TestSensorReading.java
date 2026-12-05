package dao;

import model.SensorReading;

public class TestSensorReading {

    public static void main(String[] args) {

        SensorReading reading = new SensorReading(
            0, 45.5, 30.0, 65.0, "2026-11-16"
        );

        SensorReadingDAO dao = new SensorReadingDAO();

        dao.saveReading(reading);
    }
}