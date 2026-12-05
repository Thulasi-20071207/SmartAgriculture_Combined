package service;

import dao.SensorReadingDAO;
import model.SensorReading;

public class SensorService {

    private SensorReadingDAO dao = new SensorReadingDAO();

    public void processSensorReading(SensorReading reading) {

        if (reading.getSoilMoisture() < 0 ||
            reading.getSoilMoisture() > 100) {

            System.out.println("Invalid Soil Moisture Value!");
            return;
        }

        if (reading.getTemperature() < -40 ||
            reading.getTemperature() > 80) {

            System.out.println("Invalid Temperature Value!");
            return;
        }

        if (reading.getHumidity() < 0 ||
            reading.getHumidity() > 100) {

            System.out.println("Invalid Humidity Value!");
            return;
        }

        dao.saveReading(reading);

        System.out.println("Sensor Data Processed Successfully!");
    }
}