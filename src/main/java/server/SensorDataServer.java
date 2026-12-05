package server;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class SensorDataServer {

    public void startServer() {

        SensorDataSkeleton skeleton =
                new SensorDataSkeleton();

        try {

            ServerSocket server =
                    new ServerSocket(5000);

            System.out.println("Server Started!");
            System.out.println("Waiting for Client...");

            while (true) {

                Socket socket = server.accept();

                BufferedReader reader =
                    new BufferedReader(
                        new InputStreamReader(
                            socket.getInputStream()
                        )
                    );

                String data = reader.readLine();

                skeleton.processSensorData(data);
                System.out.print("Received from esp32:" + data);

                socket.close();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}