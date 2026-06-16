package com.ticket.administrator.services.metrics;

import com.ticket.administrator.dto.PromptMetricsResponse;

import java.util.List;

public interface IPromptMetricsService {
    public List<PromptMetricsResponse> getMetrics();
}
