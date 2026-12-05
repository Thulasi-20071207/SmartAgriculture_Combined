package model;

public class Alert {

    private int alertId;
    private String alertType;
    private String alertMessage;
    private String alertTime;
    private boolean isRead;

    public Alert(int alertId, String alertType,
                 String alertMessage, String alertTime,
                 boolean isRead) {

        this.alertId = alertId;
        this.alertType = alertType;
        this.alertMessage = alertMessage;
        this.alertTime = alertTime;
        this.isRead = isRead;
    }

    public int getAlertId() {
        return alertId;
    }

    public String getAlertType() {
        return alertType;
    }

    public String getAlertMessage() {
        return alertMessage;
    }

    public String getAlertTime() {
        return alertTime;
    }

    public boolean isRead() {
        return isRead;
    }
}