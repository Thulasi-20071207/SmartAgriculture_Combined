package model;

public class Irrigation {

    private int irrigationId;
    private int cropId;
    private boolean pumpStatus;
    private double estimatedWaterUsage;
    private String startTime;
    private String endTime;

    public Irrigation(int irrigationId, int cropId,
                      boolean pumpStatus, double estimatedWaterUsage,
                      String startTime, String endTime) {

        this.irrigationId = irrigationId;
        this.cropId = cropId;
        this.pumpStatus = pumpStatus;
        this.estimatedWaterUsage = estimatedWaterUsage;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public int getIrrigationId() {
        return irrigationId;
    }

    public int getCropId() {
        return cropId;
    }

    public boolean isPumpStatus() {
        return pumpStatus;
    }

    public double getEstimatedWaterUsage() {
        return estimatedWaterUsage;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }
}