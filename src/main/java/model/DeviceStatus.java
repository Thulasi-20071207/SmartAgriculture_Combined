package model;

public class DeviceStatus {

    private int deviceId;
    private String deviceName;
    private boolean online;
    private String lastUpdated;

    public DeviceStatus(int deviceId, String deviceName,
                        boolean online, String lastUpdated) {

        this.deviceId = deviceId;
        this.deviceName = deviceName;
        this.online = online;
        this.lastUpdated = lastUpdated;
    }

    public int getDeviceId() {
        return deviceId;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public boolean isOnline() {
        return online;
    }

    public String getLastUpdated() {
        return lastUpdated;
    }
}