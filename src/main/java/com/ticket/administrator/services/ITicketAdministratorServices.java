package com.ticket.administrator.services;

import com.ticket.administrator.dto.TicketPromptRequest;
import com.ticket.administrator.dto.TicketResponse;

public interface ITicketAdministratorServices {
    public TicketResponse ticketAnalyzing(TicketPromptRequest prompt);
}
