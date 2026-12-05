package service;

import model.Alert;

public class AlertServiceTest {

    public static void main(String[] args) {

        AlertService service = new AlertService();

        // Generate Alerts
        service.generateAlert(
            "Disease",
            "Crop disease detected"
        );

        service.generateAlert(
            "Irrigation",
            "Soil moisture is low"
        );

        // Display Alert Count
        System.out.println(
            "Total Alerts: " + service.getAlertCount()
        );

        // Retrieve Alerts
        while (service.hasAlerts()) {

            Alert alert = service.getNextAlert();

            System.out.println("Alert Type: "
                    + alert.getAlertType());

            System.out.println("Alert Message: "
                    + alert.getAlertMessage());
        }
    }
}