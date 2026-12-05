package model;

public class Farmer {

    private int farmerId;
    private String farmerName;
    private String phoneNumber;
    private String location;

    public Farmer(int farmerId, String farmerName,
                  String phoneNumber, String location) {

        this.farmerId = farmerId;
        this.farmerName = farmerName;
        this.phoneNumber = phoneNumber;
        this.location = location;
    }

    public int getFarmerId() {
        return farmerId;
    }

    public String getFarmerName() {
        return farmerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getLocation() {
        return location;
    }
}