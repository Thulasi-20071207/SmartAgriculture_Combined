package model;

public class WaterUsage {

    private int usageId;
    private int irrigationId;
    private double waterAmount;
    private String usageDate;

    public WaterUsage(int usageId, int irrigationId,
                      double waterAmount, String usageDate) {

        this.usageId = usageId;
        this.irrigationId = irrigationId;
        this.waterAmount = waterAmount;
        this.usageDate = usageDate;
    }

    public int getUsageId() {
        return usageId;
    }

    public int getIrrigationId() {
        return irrigationId;
    }

    public double getWaterAmount() {
        return waterAmount;
    }

    public String getUsageDate() {
        return usageDate;
    }
}