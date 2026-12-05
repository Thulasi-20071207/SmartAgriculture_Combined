package dao;

import model.Crop;

public class TestCrop {

    public static void main(String[] args) {

        Crop crop = new Crop(
            0,
            "Rice",
            "Food Crop",
            "2026-11-16"
        );

        CropDAO dao = new CropDAO();

        dao.saveCrop(crop, 1);
    }
}