package com.LLD_Parking_lot.controllers;

import com.LLD_Parking_lot.dtos.IssueTicketRequestDto;
import com.LLD_Parking_lot.dtos.IssueTicketResponseDto;
import com.LLD_Parking_lot.dtos.constants.ResponseStatus;
import com.LLD_Parking_lot.models.Gate;
import com.LLD_Parking_lot.models.Ticket;
import com.LLD_Parking_lot.models.Vehicle;
import com.LLD_Parking_lot.services.TicketService;

public class TicketController {
    private TicketService ticketService;
    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }
    public IssueTicketResponseDto issueTicket(IssueTicketRequestDto issueTicketRequestDto) {
        // Logic to issue a parking ticket
        IssueTicketResponseDto responseDto = new IssueTicketResponseDto();
        try {
            Ticket ticket = ticketService.issueTicket(
                    issueTicketRequestDto.getVehicleNumber(),
                    issueTicketRequestDto.getOwnerName(),
                    issueTicketRequestDto.getGateId(),
                    issueTicketRequestDto.getOperatorId()
            );
            responseDto.setTicket(ticket);
            responseDto.setStatus(ResponseStatus.SUCCESS);
        }catch (Exception e){
            responseDto.setStatus(ResponseStatus.FAILURE);

        }
        return responseDto;
    }
}
