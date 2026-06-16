package com.ticket.administrator.mappers;

import com.ticket.administrator.dto.TicketPromptRequest;
import com.ticket.administrator.entity.Ticket;
import com.ticket.administrator.utilities.TicketStatus;
import org.springframework.stereotype.Component;

@Component
public class TicketMappers {

    public Ticket toEntity(TicketPromptRequest ticketPromptRequest){
        return Ticket.builder()
                .title(ticketPromptRequest.getTitle())
                .description(ticketPromptRequest.getDescription())
                .status(TicketStatus.valueOf("OPEN")).build();
    }
}
