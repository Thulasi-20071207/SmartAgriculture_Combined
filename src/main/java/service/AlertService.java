package service;

import dao.AlertDAO;
import model.Alert;
import alerts.AlertManager;

public class AlertService {

    private AlertDAO dao = new AlertDAO();

    private AlertManager manager = new AlertManager();

    public void generateAlert(String alertType, String message) {

        Alert alert = new Alert(
            0,
            alertType,
            message,
            java.time.LocalDateTime.now().toString(),
            false
        );

        // Save alert in MySQL Database
        dao.saveAlert(alert);

        // Add alert to Priority Queue
        manager.addAlert(alert);

        System.out.println("Alert Generated Successfully!");
    }

    public Alert getNextAlert() {
        return manager.getNextAlert();
    }

    public boolean hasAlerts() {
        return manager.hasAlerts();
    }

    public int getAlertCount() {
        return manager.getAlertCount();
    }
}