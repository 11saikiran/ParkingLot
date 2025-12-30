package com.LLD_Parking_lot;

import com.LLD_Parking_lot.controllers.TicketController;
import com.LLD_Parking_lot.dtos.IssueTicketRequestDto;
import com.LLD_Parking_lot.dtos.IssueTicketResponseDto;
import com.LLD_Parking_lot.factories.ParkingSpotAssignmentStrategyFactory;
import com.LLD_Parking_lot.models.Gate;
import com.LLD_Parking_lot.models.Ticket;
import com.LLD_Parking_lot.models.constants.ParkingSpotStrategyType;
import com.LLD_Parking_lot.repositories.GateRepository;
import com.LLD_Parking_lot.repositories.VehicleRepository;
import com.LLD_Parking_lot.services.TicketService;
import com.LLD_Parking_lot.strategies.ParkingSpotAssingmentStrategy;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        GateRepository gateRepository = new GateRepository();
        VehicleRepository vehicleRepository = new VehicleRepository();
        ParkingSpotAssingmentStrategy parkingSpotAssingmentStrategy =
                ParkingSpotAssignmentStrategyFactory.
                        getParkingSpotAssignmentStrategy(ParkingSpotStrategyType.NEAREST);
        TicketService  ticketService =
                new TicketService(gateRepository, vehicleRepository, parkingSpotAssingmentStrategy);
        TicketController ticketController = new TicketController(ticketService);
        IssueTicketRequestDto issueTicketRequestDto = new IssueTicketRequestDto();
        issueTicketRequestDto.setVehicleNumber("KA-01-HH-1234");
        issueTicketRequestDto.setOwnerName("John Doe");
        issueTicketRequestDto.setGateId(1L);
        issueTicketRequestDto.setOperatorId(1L);
        IssueTicketResponseDto responseTicket = ticketController.issueTicket(issueTicketRequestDto);
        Ticket ticket = responseTicket.getTicket();


    }
}