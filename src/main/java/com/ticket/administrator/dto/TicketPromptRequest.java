package com.ticket.administrator.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@Builder
@RequiredArgsConstructor
public class TicketPromptRequest {
    public TicketPromptRequest(String title, String description, String user){
        this.description=description;
        this.title=title;
        this.user=user;
    }
    @JsonProperty("title")
    private String title;
    @JsonProperty("description")
    private String description;
    @JsonProperty("user")
    private String user;
}
