package com.ticket.administrator.services.executions;

import com.ticket.administrator.dto.AIAnalysisResult;
import com.ticket.administrator.dto.PromptMetricsResponse;
import com.ticket.administrator.entity.TicketAnalysis;
import com.ticket.administrator.prompt.model.PromptResult;

import java.util.List;

public interface IPromptExecutionServices {

    public void savingPrompExecution(TicketAnalysis ticketAnalysis, AIAnalysisResult aiAnalysisResult);
}
