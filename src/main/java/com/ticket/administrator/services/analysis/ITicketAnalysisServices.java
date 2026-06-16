package com.ticket.administrator.services.analysis;

import com.ticket.administrator.dto.TicketResponse;
import com.ticket.administrator.entity.Ticket;
import com.ticket.administrator.entity.TicketAnalysis;

public interface ITicketAnalysisServices {

    public TicketAnalysis savingTicketAnalysis(Ticket ticket, TicketResponse ticketResponse);
}

