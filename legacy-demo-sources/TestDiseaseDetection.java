package dao;

import model.DiseaseDetection;

public class TestDiseaseDetection {

    public static void main(String[] args) {

        DiseaseDetection disease = new DiseaseDetection(
            0,
            1,
            "Leaf Spot",
            "95.5",
            "2026-11-16 11:30:00",
            "images/leaf.jpg"
        );

        DiseaseDetectionDAO dao = new DiseaseDetectionDAO();

        dao.saveDetection(disease);
    }
}