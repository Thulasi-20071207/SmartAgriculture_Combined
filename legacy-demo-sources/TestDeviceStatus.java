package dao;

import model.DeviceStatus;

public class TestDeviceStatus {

    public static void main(String[] args) {

        DeviceStatus device = new DeviceStatus(
            0,
            "ESP32-S3-CAM",
            true,
            "2026-11-16 11:30:00"
        );

        DeviceStatusDAO dao = new DeviceStatusDAO();

        dao.saveDeviceStatus(device);
    }
}