package com.ticket.administrator.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class PromptMetricsResponse {

    private String promptVersion;
    private Long executions;
    private Double averageConfidence;

}
