package com.ticket.administrator.services.metrics;

import com.ticket.administrator.dto.PromptMetricsResponse;
import com.ticket.administrator.entity.PromptExecution;
import com.ticket.administrator.entity.TicketAnalysis;
import com.ticket.administrator.repository.PromptExcutionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PromptMetricsService  implements IPromptMetricsService{

    private final PromptExcutionRepository promptExcutionRepository;
    @Override
    public List<PromptMetricsResponse> getMetrics() {
        Map<String,List<PromptExecution>> grouped =
                promptExcutionRepository.findAll()
                        .stream()
                        .collect(
                                Collectors.groupingBy(
                                        PromptExecution::getPromptVersion
                                )
                        );

        return grouped.entrySet()
                .stream()
                .map(entry -> {
                    Double avgConfidence =
                            entry.getValue()
                                    .stream()
                                    .map(PromptExecution::getAnalysis)
                                    .map(TicketAnalysis::getConfidence)
                                    .filter(Objects::nonNull)
                                    .mapToDouble(BigDecimal::doubleValue)
                                    .average()
                                    .orElse(0);

                    return PromptMetricsResponse
                            .builder()
                            .promptVersion(entry.getKey())
                            .executions((long) entry.getValue().size())
                            .averageConfidence(avgConfidence)
                            .build();

                }).toList();
    }
}
