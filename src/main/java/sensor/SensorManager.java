package sensor;

import model.SensorReading;
import service.SensorService;
import datastructures.SensorQueue;

public class SensorManager {

    private SensorService service = new SensorService();

    private SensorQueue queue = new SensorQueue();

    public void receiveReading(SensorReading reading) {

        queue.addReading(reading);

        while (!queue.isEmpty()) {

            SensorReading data = queue.getReading();

            service.processSensorReading(data);
        }
    }
}