package com.LLD_Parking_lot.models;

import com.LLD_Parking_lot.models.constants.ParkingSpotStatus;
import com.LLD_Parking_lot.models.constants.VehicleType;

import java.util.List;

public class ParkingSpot extends BaseModel{
    private int spotNumber;
    private ParkingFloor parkingFloor;
    private List<VehicleType> supportedVehicleTypes;

    public int getSpotNumber() {
        return spotNumber;
    }

    public void setSpotNumber(int spotNumber) {
        this.spotNumber = spotNumber;
    }

    public ParkingFloor getParkingFloor() {
        return parkingFloor;
    }

    public void setParkingFloor(ParkingFloor parkingFloor) {
        this.parkingFloor = parkingFloor;
    }

    public List<VehicleType> getSupportedVehicleTypes() {
        return supportedVehicleTypes;
    }

    public void setSupportedVehicleTypes(List<VehicleType> supportedVehicleTypes) {
        this.supportedVehicleTypes = supportedVehicleTypes;
    }

    public ParkingSpotStatus getParkingSpotStatus() {
        return parkingSpotStatus;
    }

    public void setParkingSpotStatus(ParkingSpotStatus parkingSpotStatus) {
        this.parkingSpotStatus = parkingSpotStatus;
    }

    private ParkingSpotStatus parkingSpotStatus;


}
