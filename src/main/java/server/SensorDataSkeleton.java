package server;

public class SensorDataSkeleton {

    public void processSensorData(String data) {

        System.out.println("Skeleton: Request Received!");

        System.out.println("Processing Sensor Data...");

        System.out.println("Sensor Data: " + data);
        SensorDataStore.update(data);

        System.out.println("Request Processed Successfully!");
    }
}