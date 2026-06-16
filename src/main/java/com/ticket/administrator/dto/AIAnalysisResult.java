package com.ticket.administrator.dto;

import com.ticket.administrator.prompt.model.PromptResult;
import lombok.Builder;

@Builder
public record AIAnalysisResult(
        TicketResponse ticketResponse,
        PromptResult promptResult,
        String rawResponse,
        Long executionTimeMs
) {
}
