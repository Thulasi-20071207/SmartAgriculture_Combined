package server;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;

import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class DashboardApiServer {

    public void startApi() {

        try {
            HttpServer server = HttpServer.create(
                    new InetSocketAddress(8080), 0);

            server.createContext("/api/sensors/latest",
                    this::sendSensorData);

            server.start();

            System.out.println(
                    "Dashboard API Started: http://localhost:8080");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void sendSensorData(HttpExchange exchange) {

        try {
            exchange.getResponseHeaders().set(
                    "Access-Control-Allow-Origin", "*");

            exchange.getResponseHeaders().set(
                    "Content-Type", "application/json");

            String json = "{"
                    + "\"soilMoisture\":" + SensorDataStore.soilMoisture + ","
                    + "\"temperature\":" + SensorDataStore.temperature + ","
                    + "\"humidity\":" + SensorDataStore.humidity + ","
                    + "\"waterLevel\":" + SensorDataStore.waterLevel + ","
                    + "\"pumpStatus\":\"" + SensorDataStore.pumpStatus + "\""
                    + "}";

            byte[] response = json.getBytes(StandardCharsets.UTF_8);

            exchange.sendResponseHeaders(200, response.length);

            OutputStream output = exchange.getResponseBody();
            output.write(response);
            output.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}