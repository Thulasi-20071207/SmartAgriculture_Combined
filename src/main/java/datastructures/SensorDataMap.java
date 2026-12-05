package datastructures;

import java.util.HashMap;
import model.SensorReading;

public class SensorDataMap {

    private HashMap<Integer, SensorReading> sensorMap =
            new HashMap<>();

    public void addReading(int id, SensorReading reading) {

        sensorMap.put(id, reading);

        System.out.println("Sensor Data Added to HashMap!");
    }

    public SensorReading getReading(int id) {

        return sensorMap.get(id);
    }

    public void removeReading(int id) {

        sensorMap.remove(id);

        System.out.println("Sensor Data Removed!");
    }

    public int getMapSize() {

        return sensorMap.size();
    }
}