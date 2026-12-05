package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import database.DBConnection;
import model.DiseaseDetection;

public class DiseaseDetectionDAO {

    public void saveDetection(DiseaseDetection disease) {

        String sql = "INSERT INTO Disease_Detection "
                + "(cropId, diseaseName, confidence, detectionDate, imagePath) "
                + "VALUES (?, ?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, disease.getCropId());
            ps.setString(2, disease.getDiseaseName());
            ps.setDouble(3, Double.parseDouble(disease.getConfidence()));
            ps.setTimestamp(4, java.sql.Timestamp.valueOf(disease.getDetectionDate()));
            ps.setString(5, disease.getImagePath());

            ps.executeUpdate();

            System.out.println("Disease Detection Saved!");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}