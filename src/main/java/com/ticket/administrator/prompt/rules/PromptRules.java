package com.ticket.administrator.prompt.rules;

import com.ticket.administrator.dto.TicketPromptRequest;

public interface PromptRules {

    boolean applies(TicketPromptRequest ticketPromptRequest);

    String buildContext(TicketPromptRequest ticketPromptRequest);
}
