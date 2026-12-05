package model;

public class DiseaseDetection {

    private int detectionId;
    private int cropId;
    private String diseaseName;
    private String confidence;
    private String detectionDate;
    private String imagePath;

    public DiseaseDetection(int detectionId, int cropId,
                            String diseaseName, String confidence,
                            String detectionDate, String imagePath) {

        this.detectionId = detectionId;
        this.cropId = cropId;
        this.diseaseName = diseaseName;
        this.confidence = confidence;
        this.detectionDate = detectionDate;
        this.imagePath = imagePath;
    }

    public int getDetectionId() {
        return detectionId;
    }

    public int getCropId() {
        return cropId;
    }

    public String getDiseaseName() {
        return diseaseName;
    }

    public String getConfidence() {
        return confidence;
    }

    public String getDetectionDate() {
        return detectionDate;
    }

    public String getImagePath() {
        return imagePath;
    }
}