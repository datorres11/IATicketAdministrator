package com.ticket.administrator.prompt.rules;

import com.ticket.administrator.dto.TicketPromptRequest;
import org.springframework.stereotype.Component;

@Component
public class DataBasePromptRule implements PromptRules{
    @Override
    public boolean applies(TicketPromptRequest ticketPromptRequest) {
        String content = ticketPromptRequest.getDescription().toLowerCase();

        return content.contains("database")
               || content.contains("postgres")
               || content.contains("sql") ;
    }

    @Override
    public String buildContext(TicketPromptRequest ticketPromptRequest) {
        return """
                Additional Context:
                This issue appears related
                to database infrastructure.
                Consider DBA and Backend teams.
                """;
    }
}
