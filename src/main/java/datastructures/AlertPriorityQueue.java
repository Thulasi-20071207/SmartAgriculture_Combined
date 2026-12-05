package datastructures;

import java.util.PriorityQueue;
import java.util.Comparator;
import model.Alert;

public class AlertPriorityQueue {

    private PriorityQueue<Alert> alertQueue =
            new PriorityQueue<>(
                Comparator.comparing(Alert::getAlertType)
            );

    public void addAlert(Alert alert) {

        alertQueue.add(alert);

        System.out.println("Alert Added to PriorityQueue!");
    }

    public Alert getNextAlert() {

        return alertQueue.poll();
    }

    public boolean isEmpty() {

        return alertQueue.isEmpty();
    }

    public int getQueueSize() {

        return alertQueue.size();
    }
}