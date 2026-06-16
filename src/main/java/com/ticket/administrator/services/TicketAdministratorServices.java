package com.ticket.administrator.services;


import com.ticket.administrator.ai.AIService;
import com.ticket.administrator.dto.AIAnalysisResult;
import com.ticket.administrator.dto.TicketPromptRequest;
import com.ticket.administrator.dto.TicketResponse;
import com.ticket.administrator.entity.Ticket;
import com.ticket.administrator.entity.TicketAnalysis;
import com.ticket.administrator.prompt.selector.IPromptModeSelector;
import com.ticket.administrator.services.analysis.ITicketAnalysisServices;
import com.ticket.administrator.services.executions.IPromptExecutionServices;
import com.ticket.administrator.services.ticket.ITicketServices;
import com.ticket.administrator.utilities.TicketStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class TicketAdministratorServices implements ITicketAdministratorServices {

    @Autowired
    ITicketServices iTicketServices;

    @Autowired
    IPromptExecutionServices iPromptExecutionServices;

    @Autowired
    IPromptModeSelector iPromptModeSelector;

    @Autowired
    ITicketAnalysisServices iTicketAnalysisServices;

    private final AIService aiService;

    @Transactional
    @Override
    public TicketResponse ticketAnalyzing(TicketPromptRequest ticketRequest) {
        Ticket ticket = iTicketServices.savingTicket(ticketRequest);
        AIAnalysisResult aiAnalysisResult = aiService.analyzeTicket(ticketRequest, iPromptModeSelector.determinePromptMode(ticketRequest));
        TicketAnalysis ticketAnalysis = iTicketAnalysisServices.savingTicketAnalysis(ticket,aiAnalysisResult.ticketResponse());
        if(ticketAnalysis.getConfidence().doubleValue()>70){
            ticketAnalysis.setStatus(TicketStatus.REVIEW_REQUIRED.name());
        }
        iPromptExecutionServices.savingPrompExecution(ticketAnalysis,aiAnalysisResult);

        return aiAnalysisResult.ticketResponse();
    }
}
