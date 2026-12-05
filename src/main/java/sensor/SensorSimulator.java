package sensor;

import model.SensorReading;

public class SensorSimulator {

    public SensorReading generateReading() {

        double soilMoisture = 25.5;
        double temperature = 32.0;
        double humidity = 60.0;

        SensorReading reading = new SensorReading(
            0,
            soilMoisture,
            temperature,
            humidity,
            java.time.LocalDateTime.now().toString()
        );

        System.out.println("Sensor Data Generated!");

        return reading;
    }
}