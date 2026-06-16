package com.ticket.administrator.dto;

import lombok.Builder;

@Builder
public class PromptExecutionRequest {

    private String systemPrompt;

    private String userPrompt;

    private String rawPrompt;

    private String promptVersion;

    private String templateName;
}
