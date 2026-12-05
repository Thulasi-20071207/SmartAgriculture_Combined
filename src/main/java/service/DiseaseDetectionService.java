package service;

import dao.DiseaseDetectionDAO;
import model.DiseaseDetection;

public class DiseaseDetectionService {

    private DiseaseDetectionDAO dao =
            new DiseaseDetectionDAO();

    public void processDiseaseDetection(
            DiseaseDetection disease) {

        if (disease.getDiseaseName() == null ||
            disease.getDiseaseName().isEmpty()) {

            System.out.println("Invalid Disease Result!");
            return;
        }

        double confidence =
                Double.parseDouble(disease.getConfidence());

        if (confidence < 0 || confidence > 100) {
            System.out.println("Invalid Confidence Value!");
            return;
        }

        dao.saveDetection(disease);

        System.out.println("Disease Detection Processed!");
    }
}