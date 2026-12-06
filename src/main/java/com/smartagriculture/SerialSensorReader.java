package com.smartagriculture;

import com.fazecast.jSerialComm.*;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

import java.io.File;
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

        try {

            // Detect Docker environment
            boolean runningInDocker =
                    new File("/.dockerenv").exists();

            // Serial is disabled by default in Docker
            String defaultSetting =
                    runningInDocker ? "false" : "true";

            boolean serialEnabled = Boolean.parseBoolean(
                    System.getenv().getOrDefault(
                            "SMART_AGRI_SERIAL_ENABLED",
                            defaultSetting
                    )
            );

            if (!serialEnabled) {

                latestData.put(
                        "connection",
                        "Serial disabled - Docker mode"
                );

                System.out.println(
                        "Serial sensor disabled. Application running."
                );

                return;
            }

            // Connect to ESP32 serial port
            port = SerialPort.getCommPort(PORT_NAME);

            port.setBaudRate(115200);

            port.setComPortTimeouts(
                    SerialPort.TIMEOUT_NONBLOCKING,
                    0,
                    0
            );

            if (!port.openPort()) {

                latestData.put(
                        "connection",
                        "ESP32 serial port unavailable"
                );

                System.out.println(
                        "Cannot open serial port: " + PORT_NAME
                );

                return;
            }

            latestData.put(
                    "connection",
                    "USB Serial connected"
            );

            System.out.println(
                    "ESP32 connected through " + PORT_NAME
            );

            port.addDataListener(
                    new SerialPortDataListener() {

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

                                String line =
                                        buffer.toString().trim();

                                buffer.setLength(0);

                                parseLine(line);

                            } else if (c != '\r') {

                                buffer.append(c);
                            }
                        }
                    }
                }
            });

        } catch (Exception e) {

            latestData.put(
                    "connection",
                    "Serial unavailable: " + e.getMessage()
            );

            System.out.println(
                    "Serial initialization failed. Application continues."
            );

            e.printStackTrace();
        }
    }

    private void parseLine(String line) {

        String[] values = line.split(",");

        if (values.length != 5) {
            return;
        }

        try {

            double temperature =
                    values[0].trim().equals("NaN")
                    ? ((Number) latestData.get(
                            "temperature")).doubleValue()
                    : Double.parseDouble(values[0].trim());

            double humidity =
                    values[1].trim().equals("NaN")
                    ? ((Number) latestData.get(
                            "humidity")).doubleValue()
                    : Double.parseDouble(values[1].trim());

            int raw =
                    Integer.parseInt(values[2].trim());

            int moisture =
                    Integer.parseInt(values[3].trim());

            String pump = (raw >= 2800) ? "ON" : "OFF";

            // Update live dashboard data
            latestData.put("temperature", temperature);
            latestData.put("humidity", humidity);
            latestData.put("soilRaw", raw);
            latestData.put("soilMoisture", moisture);
            latestData.put("pumpStatus", pump);

            // Generate sensor prediction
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

            latestData.put(
                    "connection",
                    "USB Serial connected"
            );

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

            System.out.println(
                    "Invalid serial data: " + line
            );

            e.printStackTrace();
        }
    }

    @PreDestroy
    public void stopSerial() {

        try {

            if (port != null && port.isOpen()) {

                port.removeDataListener();
                port.closePort();

                System.out.println(
                        "ESP32 serial connection closed."
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "Error while closing serial port: "
                    + e.getMessage()
            );
        }
    }
}