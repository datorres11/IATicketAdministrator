package com.ticket.administrator.mappers;

import com.ticket.administrator.dto.TicketPromptRequest;
import com.ticket.administrator.dto.TicketResponse;
import com.ticket.administrator.entity.Ticket;
import com.ticket.administrator.entity.TicketAnalysis;
import com.ticket.administrator.utilities.Category;
import com.ticket.administrator.utilities.Priority;
import org.springframework.stereotype.Component;

@Component
public class TicketAnalysisMappers {

    public TicketAnalysis toEntity(Ticket ticket, TicketResponse ticketResponse){
        return TicketAnalysis.builder()
                .ticket(ticket)
                .category(Category.valueOf(ticketResponse.getCategory()))
                .team(ticketResponse.getTeam())
                .summary(ticketResponse.getSummary())
                .suggestedResponse(ticketResponse.getSuggestedResponse())
                .priority(Priority.valueOf(ticketResponse.getPriority()))
                .confidence(ticketResponse.getConfidence())
                .build();
    }
}
