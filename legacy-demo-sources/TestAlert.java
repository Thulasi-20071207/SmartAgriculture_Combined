package dao;

import model.Alert;

public class TestAlert {

    public static void main(String[] args) {

        Alert alert = new Alert(
            0,
            "Soil Moisture",
            "Soil moisture level is low",
            "2026-11-16 11:30:00",
            false
        );

        AlertDAO dao = new AlertDAO();

        dao.saveAlert(alert);
    }
}