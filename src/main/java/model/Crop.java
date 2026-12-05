package model;

public class Crop {

    private int cropId;
    private String cropName;
    private String cropType;
    private String plantingDate;

    public Crop(int cropId, String cropName, String cropType, String plantingDate) {
        this.cropId = cropId;
        this.cropName = cropName;
        this.cropType = cropType;
        this.plantingDate = plantingDate;
    }

    public int getCropId() {
        return cropId;
    }

    public String getCropName() {
        return cropName;
    }

    public String getCropType() {
        return cropType;
    }

    public String getPlantingDate() {
        return plantingDate;
    }
}