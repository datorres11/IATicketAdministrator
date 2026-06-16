package com.ticket.administrator.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class TicketResponse {

    @JsonProperty("category")
    private String category;
    @JsonProperty("priority")
    private String priority;
    @JsonProperty("summary")
    private String summary;
    @JsonProperty("team")
    private String team;
    @JsonProperty("suggestedResponse")
    private String suggestedResponse;
    @JsonProperty("confidence")
    private BigDecimal confidence;
}
