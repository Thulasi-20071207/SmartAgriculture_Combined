package dao;

import model.Irrigation;
import service.IrrigationService;

public class TestIrrigation {

    public static void main(String[] args) {

        Irrigation irrigation = new Irrigation(
                0,
                1,
                true,
                2.5,
                "2026-11-30 10:00:00",
                "2026-11-30 10:10:00"
        );

        IrrigationService service = new IrrigationService();

        // Sample sensor readings
        double soilMoisture = 25;
        double temperature = 36;
        double humidity = 65;

        service.processIrrigation(
                irrigation,
                soilMoisture,
                temperature
        );

        System.out.println("Humidity: " + humidity + "%");
        System.out.println("Pump ON: " + service.isPumpOn());
    }
}