package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import database.DBConnection;

public class AILogsDAO {

    public void saveAILog(String aiFeature,
                          String inputData,
                          String outputResult,
                          double confidence) {

        String sql = "INSERT INTO AI_Logs "
                + "(aiFeature, inputData, outputResult, confidence) "
                + "VALUES (?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, aiFeature);
            ps.setString(2, inputData);
            ps.setString(3, outputResult);
            ps.setDouble(4, confidence);

            ps.executeUpdate();

            System.out.println("AI Log Saved!");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}