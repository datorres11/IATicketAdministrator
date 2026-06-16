package com.ticket.administrator.prompt.selector;

import com.ticket.administrator.dto.TicketPromptRequest;
import com.ticket.administrator.utilities.PromptMode;

public interface IPromptModeSelector {

    PromptMode determinePromptMode(TicketPromptRequest request);
}
