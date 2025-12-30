package com.LLD_Parking_lot.services;

import com.LLD_Parking_lot.exceptions.GateNotFoundException;
import com.LLD_Parking_lot.models.Gate;
import com.LLD_Parking_lot.models.ParkingLot;
import com.LLD_Parking_lot.models.Ticket;
import com.LLD_Parking_lot.models.Vehicle;
import com.LLD_Parking_lot.repositories.GateRepository;
import com.LLD_Parking_lot.repositories.VehicleRepository;
import com.LLD_Parking_lot.strategies.ParkingSpotAssingmentStrategy;

import java.util.Date;
import java.util.Optional;

public class TicketService {
    private GateRepository gateRepository;
    private VehicleRepository vehicleRepository;
    private ParkingSpotAssingmentStrategy parkingSpotAssingmentStrategy;
    public TicketService(GateRepository gateRepository, VehicleRepository vehicleRepository,ParkingSpotAssingmentStrategy parkingSpotAssingmentStrategy) {
        this.gateRepository = gateRepository;
        this.vehicleRepository = vehicleRepository;
        this.parkingSpotAssingmentStrategy = parkingSpotAssingmentStrategy;
    }
    public Ticket issueTicket(String vehicleNumber,
                              String ownerName,
                              Long gateId,
                              Long operatorId) throws GateNotFoundException {
        Ticket ticket = new Ticket();
        ticket.setEntryTime(new Date());

        Optional<Gate> optionalGate = gateRepository.getGateById(gateId);
        if(optionalGate.isEmpty()) {
            throw new GateNotFoundException("Wrong gate id!");
        }

        Gate gate = optionalGate.get();
        ticket.setGate(gate);
        ticket.setOperator(gate.getOperator());
        Optional<Vehicle> optionalVehicle = vehicleRepository.findByVehicleNumber(vehicleNumber);
        Vehicle vehicle = null;
        if(optionalVehicle.isEmpty()){
            vehicle = new Vehicle();
            vehicle.setVehicleNumber(vehicleNumber);
            vehicle.setOwnerName(ownerName);
            vehicle = vehicleRepository.save(vehicle);
        } else {
            vehicle = optionalVehicle.get();
        }
        ticket.setVehicle(vehicle);
        ParkingLot parkingLot = gate.getParkingLot();
        ticket.setParkingSpot(parkingSpotAssingmentStrategy.assignSpot(vehicle, parkingLot));
        return ticket;
    }
}
