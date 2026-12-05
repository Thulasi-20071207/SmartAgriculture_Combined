package server;

public class ServerMain {

    public static void main(String[] args) {

        // Dashboard API start
        DashboardApiServer api =
                new DashboardApiServer();

        Thread apiThread = new Thread(() -> {
            api.startApi();
        });

        apiThread.start();

        // Existing sensor server
        SensorDataServer server =
                new SensorDataServer();

        server.startServer();
    }
}