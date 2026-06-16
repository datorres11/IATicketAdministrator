package com.ticket.administrator.services.ticket;

import com.ticket.administrator.dto.TicketPromptRequest;
import com.ticket.administrator.entity.Ticket;
import com.ticket.administrator.repository.TicketRepository;
import com.ticket.administrator.mappers.TicketMappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TicketServices implements ITicketServices {

    private final TicketRepository ticketRepository;
    private final TicketMappers ticketMappers;


    @Override
    public Ticket savingTicket(TicketPromptRequest ticketPromptRequest) {
        return ticketRepository.save(ticketMappers.toEntity(ticketPromptRequest));
    }
}
