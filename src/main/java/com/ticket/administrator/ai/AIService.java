package com.ticket.administrator.ai;

import com.ticket.administrator.dto.AIAnalysisResult;
import com.ticket.administrator.dto.TicketPromptRequest;
import com.ticket.administrator.dto.TicketResponse;
import com.ticket.administrator.prompt.builder.PromptBuilder;
import com.ticket.administrator.parser.ResponseParserService;
import com.ticket.administrator.prompt.model.PromptResult;
import com.ticket.administrator.utilities.PromptMode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AIService {

    private final AIResponseSanitizer aiResponseSanitizer;

    private final PromptBuilder promptBuilder;

    private final GeminiService geminiService;

    private final ResponseParserService parserService;


    public AIAnalysisResult analyzeTicket(TicketPromptRequest request, PromptMode promptMode){
        long startTime = System.currentTimeMillis();

        PromptResult promptResult= promptBuilder.build(request,promptMode);

        String response= geminiService.generate(promptResult.prompt());

        long executionTime = System.currentTimeMillis() - startTime;

        TicketResponse ticketResponse= parserService.parse(aiResponseSanitizer.sanitize(response));
        return AIAnalysisResult.builder()
                .promptResult(promptResult)
                .ticketResponse(ticketResponse)
                .rawResponse(response)
                .executionTimeMs(executionTime).build();

    }

}
