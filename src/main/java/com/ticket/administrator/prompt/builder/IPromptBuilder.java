package com.ticket.administrator.prompt.builder;

import com.ticket.administrator.dto.TicketPromptRequest;
import com.ticket.administrator.prompt.model.PromptResult;
import com.ticket.administrator.utilities.PromptMode;

public interface IPromptBuilder {
    PromptResult build(TicketPromptRequest ticketPromptRequest, PromptMode promptMode);
}
