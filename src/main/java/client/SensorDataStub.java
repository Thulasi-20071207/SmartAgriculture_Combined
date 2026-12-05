package client;

import java.io.PrintWriter;
import java.net.Socket;

public class SensorDataStub {

    public void sendData(String data) {

        try {
            Socket socket = new Socket("localhost", 5000);

            PrintWriter writer = new PrintWriter(
                socket.getOutputStream(), true
            );

            writer.println(data);

            System.out.println("Stub: Data Sent Successfully!");

            writer.close();
            socket.close();

        } catch (Exception e) {
            System.out.println("Stub Communication Failed!");
            e.printStackTrace();
        }
    }
}