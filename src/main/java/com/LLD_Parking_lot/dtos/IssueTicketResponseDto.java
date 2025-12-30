package com.LLD_Parking_lot.dtos;

import com.LLD_Parking_lot.dtos.constants.ResponseStatus;
import com.LLD_Parking_lot.models.Ticket;

public class IssueTicketResponseDto {
    private Ticket ticket;
    private ResponseStatus status;

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public ResponseStatus getStatus() {
        return status;
    }

    public void setStatus(ResponseStatus status) {
        this.status = status;
    }
}
