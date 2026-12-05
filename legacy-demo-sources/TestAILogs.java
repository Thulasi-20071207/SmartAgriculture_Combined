package dao;

public class TestAILogs {

    public static void main(String[] args) {

        AILogsDAO dao = new AILogsDAO();

        dao.saveAILog(
            "Crop Disease Detection",
            "Leaf Image",
            "Leaf Spot Detected",
            95.5
        );
    }
}