package com.ticket.administrator.services.analysis;

import com.ticket.administrator.dto.TicketResponse;
import com.ticket.administrator.entity.Ticket;
import com.ticket.administrator.entity.TicketAnalysis;
import com.ticket.administrator.mappers.TicketAnalysisMappers;
import com.ticket.administrator.repository.TicketAnalysisRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TicketAnalysisServices implements ITicketAnalysisServices {

    private final TicketAnalysisMappers ticketAnalysisMappers;
    private final TicketAnalysisRepository ticketAnalysisRepository;

    @Override
    public TicketAnalysis savingTicketAnalysis(Ticket ticket, TicketResponse ticketResponse) {
        return ticketAnalysisRepository.save(ticketAnalysisMappers.toEntity(ticket,ticketResponse));
    }
}
