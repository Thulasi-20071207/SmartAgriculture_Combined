package datastructures;

import java.util.LinkedList;
import java.util.Queue;
import model.SensorReading;

public class SensorQueue {

    private Queue<SensorReading> sensorQueue =
            new LinkedList<>();

    public void addReading(SensorReading reading) {
        sensorQueue.add(reading);
        System.out.println("Sensor Reading Added to Queue!");
    }

    public SensorReading getReading() {
        return sensorQueue.poll();
    }

    public boolean isEmpty() {
        return sensorQueue.isEmpty();
    }

    public int getQueueSize() {
        return sensorQueue.size();
    }
}