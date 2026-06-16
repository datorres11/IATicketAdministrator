package com.ticket.administrator.mappers;

import com.ticket.administrator.dto.AIAnalysisResult;
import com.ticket.administrator.entity.PromptExecution;
import com.ticket.administrator.entity.TicketAnalysis;
import org.springframework.stereotype.Component;

@Component
public class PromptExecutionMappers {

    public PromptExecution toEntity(TicketAnalysis ticketAnalysis, AIAnalysisResult aiAnalysisResult){
        return PromptExecution.builder()
                .analysis(ticketAnalysis)
                .templateName(aiAnalysisResult.promptResult().templateName())
                .promptVersion(aiAnalysisResult.promptResult().promptVersion())
                .rawResponse(aiAnalysisResult.rawResponse())
                .executionsTimesMs(aiAnalysisResult.executionTimeMs()).build();
    }
}
