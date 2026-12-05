package alerts;

import model.Alert;
import datastructures.AlertPriorityQueue;

public class AlertManager {

    private AlertPriorityQueue alertQueue;

    public AlertManager() {
        alertQueue = new AlertPriorityQueue();
    }

    public void addAlert(Alert alert) {
        alertQueue.addAlert(alert);
    }

    public Alert getNextAlert() {
        return alertQueue.getNextAlert();
    }

    public boolean hasAlerts() {
        return !alertQueue.isEmpty();
    }

    public int getAlertCount() {
        return alertQueue.getQueueSize();
    }
}