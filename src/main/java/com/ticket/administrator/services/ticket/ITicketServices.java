package com.ticket.administrator.services.ticket;

import com.ticket.administrator.dto.TicketPromptRequest;
import com.ticket.administrator.entity.Ticket;

public interface ITicketServices {

    public Ticket savingTicket(TicketPromptRequest ticketPromptRequest);
}
