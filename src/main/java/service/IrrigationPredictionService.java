package service;

public class IrrigationPredictionService {

    public String predictIrrigation(
            double soilMoisture,
            double temperature,
            double humidity) {

        if (soilMoisture < 0 || soilMoisture > 100 ||
            humidity < 0 || humidity > 100) {

            return "Invalid Sensor Data";
        }

        if (soilMoisture < 30 && temperature > 30) {
            return "High Irrigation Requirement";
        }

        if (soilMoisture < 40) {
            return "Irrigation Required";
        }

        return "Irrigation Not Required";
    }
}