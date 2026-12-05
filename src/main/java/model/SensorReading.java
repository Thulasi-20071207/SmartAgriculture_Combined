package model;

public class SensorReading {

    private int readingId;
    private double soilMoisture;
    private double temperature;
    private double humidity;
    private String recordedTime;

    public SensorReading(int readingId, double soilMoisture,
                         double temperature, double humidity,
                         String recordedTime) {

        this.readingId = readingId;
        this.soilMoisture = soilMoisture;
        this.temperature = temperature;
        this.humidity = humidity;
        this.recordedTime = recordedTime;
    }

    public int getReadingId() {
        return readingId;
    }

    public double getSoilMoisture() {
        return soilMoisture;
    }

    public double getTemperature() {
        return temperature;
    }

    public double getHumidity() {
        return humidity;
    }

    public String getRecordedTime() {
        return recordedTime;
    }
}