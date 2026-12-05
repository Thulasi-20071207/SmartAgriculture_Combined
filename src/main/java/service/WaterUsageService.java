package service;

import dao.WaterUsageDAO;
import model.WaterUsage;

public class WaterUsageService {

    private WaterUsageDAO dao = new WaterUsageDAO();

    public void calculateWaterUsage(
            int irrigationId,
            double pumpRuntimeMinutes,
            double flowRate) {

        if (pumpRuntimeMinutes < 0 || flowRate <= 0) {
            System.out.println("Invalid Water Usage Data!");
            return;
        }

        double waterAmount = pumpRuntimeMinutes * flowRate;

        WaterUsage usage = new WaterUsage(
            0,
            irrigationId,
            waterAmount,
            java.time.LocalDate.now().toString()
        );

        dao.saveWaterUsage(usage);

        System.out.println("Estimated Water Usage: "
                + waterAmount + " Litres");
    }
}