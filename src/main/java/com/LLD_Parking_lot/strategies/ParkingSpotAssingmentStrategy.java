package com.LLD_Parking_lot.strategies;

import com.LLD_Parking_lot.models.ParkingLot;
import com.LLD_Parking_lot.models.ParkingSpot;
import com.LLD_Parking_lot.models.Vehicle;

public interface ParkingSpotAssingmentStrategy {
    ParkingSpot assignSpot(Vehicle vehicle, ParkingLot parkingLot);
}
