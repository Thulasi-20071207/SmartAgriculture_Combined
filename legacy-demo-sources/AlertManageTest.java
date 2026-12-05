package alerts;

import model.Alert;

public class AlertManageTest {

    public static void main(String[] args) {

        AlertManager manager = new AlertManager();

        Alert a1 = new Alert(
            1, "Irrigation", "Soil is dry",
            "10:00 AM", false
        );

        Alert a2 = new Alert(
            2, "Disease", "Disease detected",
            "10:05 AM", false
        );

        manager.addAlert(a1);
        manager.addAlert(a2);

        System.out.println("Total Alerts: " +
                manager.getAlertCount());

        while (manager.hasAlerts()) {

            Alert alert = manager.getNextAlert();

            System.out.println("Alert Type: " +
                    alert.getAlertType());

            System.out.println("Message: " +
                    alert.getAlertMessage());
        }
    }
}