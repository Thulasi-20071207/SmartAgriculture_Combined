package sensor;

public class SensorMain {

    public static void main(String[] args) {

        SensorSimulator simulator = new SensorSimulator();
       

        SensorManager manager = new SensorManager();

        manager.receiveReading(simulator.generateReading());

        System.out.println("Sensor System Completed!");
    }
}