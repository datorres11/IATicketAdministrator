package com.ticket.administrator.services.executions;

import com.ticket.administrator.dto.AIAnalysisResult;
import com.ticket.administrator.dto.PromptMetricsResponse;
import com.ticket.administrator.entity.PromptExecution;
import com.ticket.administrator.entity.TicketAnalysis;
import com.ticket.administrator.prompt.model.PromptResult;
import com.ticket.administrator.repository.PromptExcutionRepository;
import com.ticket.administrator.mappers.PromptExecutionMappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PromptExceutionServices implements IPromptExecutionServices {

    private final PromptExecutionMappers promptExecutionMappers;
    private final PromptExcutionRepository promptExcutionRepository;

    @Override
    public void savingPrompExecution(TicketAnalysis ticketAnalysis, AIAnalysisResult aiAnalysisResult) {
        PromptExecution entity =
                promptExecutionMappers.toEntity(
                        ticketAnalysis,
                        aiAnalysisResult
                );

        log.info(
                "Entity => version={}, template={}",
                entity.getPromptVersion(),
                entity.getTemplateName()
        );
        promptExcutionRepository.save(entity);
    }
}
