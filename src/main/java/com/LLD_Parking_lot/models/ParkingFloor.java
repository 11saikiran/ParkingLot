package com.LLD_Parking_lot.models;

import com.LLD_Parking_lot.models.constants.ParkingSpotStatus;

import java.util.List;

public class ParkingFloor extends  BaseModel {
    private List<ParkingSpot> parkingSpots;
    private int floorNumber;
    private ParkingSpotStatus parkingSpotStatus;

    public List<ParkingSpot> getParkingSpots() {
        return parkingSpots;
    }

    public void setParkingSpots(List<ParkingSpot> parkingSpots) {
        this.parkingSpots = parkingSpots;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    public ParkingSpotStatus getParkingSpotStatus() {
        return parkingSpotStatus;
    }

    public void setParkingSpotStatus(ParkingSpotStatus parkingSpotStatus) {
        this.parkingSpotStatus = parkingSpotStatus;
    }
}
