package service;

public class SensorAnomalyService {

    public String checkSensorAnomaly(
            double soilMoisture,
            double temperature,
            double humidity) {

        if (soilMoisture < 0 || soilMoisture > 100) {
            return "Soil Moisture Sensor: Abnormal Reading";
        }

        if (temperature < -40 || temperature > 80) {
            return "Temperature Sensor: Abnormal Reading";
        }

        if (humidity < 0 || humidity > 100) {
            return "Humidity Sensor: Abnormal Reading";
        }

        return "All Sensor Readings are Normal";
    }
}