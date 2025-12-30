package com.LLD_Parking_lot.factories;

import com.LLD_Parking_lot.models.constants.ParkingSpotStrategyType;
import com.LLD_Parking_lot.strategies.NearestSpotAssignmentStrategy;
import com.LLD_Parking_lot.strategies.ParkingSpotAssingmentStrategy;

public class ParkingSpotAssignmentStrategyFactory {
    public static ParkingSpotAssingmentStrategy getParkingSpotAssignmentStrategy(ParkingSpotStrategyType type) {
        if(type.equals(ParkingSpotStrategyType.NEAREST)){
            return new NearestSpotAssignmentStrategy();
        }
        return null;
    }
}
