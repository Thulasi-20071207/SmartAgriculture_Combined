package client;

public class ClientMain {

    public static void main(String[] args) {

        SensorDataStub stub = new SensorDataStub();

        String sensorData =
                "Soil Moisture: 45.5, Temperature: 30.0, Humidity: 65.0";

        stub.sendData(sensorData);
    }
}