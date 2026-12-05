
package com.smartagriculture;

import com.fazecast.jSerialComm.*;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import dao.SensorReadingDAO;
import model.SensorReading;

@Component
public class SerialSensorReader {

    private static final String PORT_NAME =
            System.getenv().getOrDefault(
                    "SMART_AGRI_SERIAL_PORT", "COM3");

    private SerialPort port;

    private final StringBuilder buffer = new StringBuilder();

    private final SensorReadingDAO sensorReadingDAO =
            new SensorReadingDAO();

    public static final Map<String, Object> latestData =
            new ConcurrentHashMap<>();

    public SerialSensorReader() {

        latestData.put("temperature", 0.0);
        latestData.put("humidity", 0.0);
        latestData.put("soilRaw", -1);
        latestData.put("soilMoisture", -1);
        latestData.put("pumpStatus", "OFF");
        latestData.put("aiPrediction", "Waiting");
        latestData.put("connection", "Waiting for ESP32");
    }

    @PostConstruct
    public void startSerial() {

        port = SerialPort.getCommPort(PORT_NAME);
        port.setBaudRate(115200);

        port.setComPortTimeouts(
                SerialPort.TIMEOUT_NONBLOCKING, 0, 0);

        if (!port.openPort()) {

            latestData.put("connection",
                    "Cannot open COM port. Close Serial Monitor.");

            return;
        }

        latestData.put("connection", "USB Serial connected");

        port.addDataListener(new SerialPortDataListener() {

            @Override
            public int getListeningEvents() {
                return SerialPort.LISTENING_EVENT_DATA_RECEIVED;
            }

            @Override
            public void serialEvent(SerialPortEvent event) {

                synchronized (buffer) {

                    for (byte b : event.getReceivedData()) {

                        char c = (char) (b & 255);

                        if (c == '\n') {

                            String line = buffer.toString().trim();
                            buffer.setLength(0);

                            parseLine(line);

                        } else if (c != '\r') {

                            buffer.append(c);
                        }
                    }
                }
            }
        });
    }

    private void parseLine(String line) {

        String[] values = line.split(",");

        if (values.length != 5) {
            return;
        }

        try {

            double temperature =
                    values[0].equals("NaN")
                    ? ((Number) latestData.get("temperature")).doubleValue()
                    : Double.parseDouble(values[0]);

            double humidity =
                    values[1].equals("NaN")
                    ? ((Number) latestData.get("humidity")).doubleValue()
                    : Double.parseDouble(values[1]);

            int raw = Integer.parseInt(values[2].trim());

            int moisture = Integer.parseInt(values[3].trim());

            String pump = values[4].trim();

            // Update live dashboard data

            latestData.put("temperature", temperature);
            latestData.put("humidity", humidity);
            latestData.put("soilRaw", raw);
            latestData.put("soilMoisture", moisture);
            latestData.put("pumpStatus", pump);

            String prediction;

            if (moisture < 0) {
                prediction = "Sensor Error";
            } else if (moisture < 35) {
                prediction = "Water Needed";
            } else if (moisture > 75) {
                prediction = "Too Wet";
            } else {
                prediction = "Normal";
            }

            latestData.put("aiPrediction", prediction);
            latestData.put("connection", "USB Serial connected");

            // Save sensor reading into MySQL

            SensorReading reading = new SensorReading(
                    0,
                    moisture,
                    temperature,
                    humidity,
                    null
            );

            sensorReadingDAO.saveReading(reading);

        } catch (Exception e) {

            System.out.println("Invalid serial data: " + line);
            e.printStackTrace();
        }
    }

    @PreDestroy
    public void stopSerial() {

        if (port != null && port.isOpen()) {
            port.closePort();
        }
    }
}
