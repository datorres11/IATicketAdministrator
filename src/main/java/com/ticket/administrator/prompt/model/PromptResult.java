package com.ticket.administrator.prompt.model;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Builder
public record PromptResult (

    String prompt,

    String promptVersion,

    String templateName
){}
