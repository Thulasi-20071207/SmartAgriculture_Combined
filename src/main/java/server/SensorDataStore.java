
package server;

public class SensorDataStore {

    public static volatile double soilMoisture = 25;
    public static volatile double temperature = 36;
    public static volatile double humidity = 65;
    public static volatile double waterLevel = 80;
    public static volatile String pumpStatus = "ON";

    public static void update(String data) {

        try {
            String[] values = data.split(",");

            for (String value : values) {

                String[] pair = value.split("=");

                if (pair.length != 2) {
                    continue;
                }

                String key = pair[0].trim().toLowerCase();
                double number = Double.parseDouble(pair[1].trim());

                switch (key) {
                    case "soilmoisture":
                        soilMoisture = number;
                        break;

                    case "temperature":
                        temperature = number;
                        break;

                    case "humidity":
                        humidity = number;
                        break;

                    case "waterlevel":
                        waterLevel = number;
                        break;
                }
            }

            if (waterLevel > 95) {
                pumpStatus = "OFF";
            } else if (soilMoisture < 30) {
                pumpStatus = "ON";
            } else {
                pumpStatus = "OFF";
            }

        } catch (Exception e) {
            System.out.println("Invalid Sensor Data!");
        }
    }
}