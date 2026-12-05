package datastructures;

import java.util.ArrayList;
import model.SensorReading;

public class SensorHistory {

    private ArrayList<SensorReading> history =
            new ArrayList<>();

    public void addReading(SensorReading reading) {

        history.add(reading);

        System.out.println("Reading Added to History!");
    }

    public void displayHistory() {

        for (SensorReading reading : history) {

            System.out.println(
                "Soil Moisture: " + reading.getSoilMoisture()
            );

            System.out.println(
                "Temperature: " + reading.getTemperature()
            );

            System.out.println(
                "Humidity: " + reading.getHumidity()
            );
        }
    }

    public int getHistorySize() {

        return history.size();
    }
}