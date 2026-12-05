package dao;

import model.WaterUsage;

public class TestWaterUsage {

    public static void main(String[] args) {

        WaterUsage usage = new WaterUsage(
            0,
            1,
            2.5,
            "2026-11-16"
        );

        WaterUsageDAO dao = new WaterUsageDAO();

        dao.saveWaterUsage(usage);
    }
}