package service;

import dao.IrrigationDAO;
import model.Irrigation;

public class IrrigationService {

    private IrrigationDAO dao = new IrrigationDAO();

    private boolean pumpOn = false;
    private static final double Dry_LIMIT = 30.0;

    public void processIrrigation(
            Irrigation irrigation,
            double soilMoisture,
            double temperature) {

        // Validate soil moisture
        if (soilMoisture < 0 || soilMoisture > 100) {
            System.out.println("Invalid Soil Moisture!");
            return;
        }

        // Validate temperature
        if (temperature < -40 || temperature > 80) {
            System.out.println("Invalid Temperature!");
            return;
        }

        System.out.println("==============================");
        System.out.println(" SMART IRRIGATION SYSTEM");
        System.out.println("==============================");

        System.out.println(
                "Soil Moisture: " + soilMoisture + "%");

        System.out.println(
                "Temperature: " + temperature + " °C");

        // Pump control based on soil moisture
        if (soilMoisture < 30) {

            pumpOn = true;

            System.out.println("Soil Status: Dry");
            System.out.println("Irrigation Required!");
            System.out.println("Pump Status: ON");
            System.out.println("Water Supply: Started");

            dao.saveIrrigation(irrigation);

        } else {

            pumpOn = false;

            System.out.println("Soil Status: Moist");
            System.out.println("Irrigation Not Required");
            System.out.println("Pump Status: OFF");
            System.out.println("Water Supply: Stopped");
        }

        // Temperature monitoring
        if (temperature >= 35) {
            System.out.println("Temperature Level: HIGH");
        } else if (temperature >= 25) {
            System.out.println("Temperature Level: MODERATE");
        } else {
            System.out.println("Temperature Level: LOW");
        }

        System.out.println("==============================");
    }

    // Get pump status
    public boolean isPumpOn() {
        return pumpOn;
    }
}