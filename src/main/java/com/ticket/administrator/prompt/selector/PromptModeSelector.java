package com.ticket.administrator.prompt.selector;

import com.ticket.administrator.dto.TicketPromptRequest;
import com.ticket.administrator.utilities.PromptMode;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PromptModeSelector implements IPromptModeSelector{

    private static final List<String> COMPLEX_KEYWORDS =
            List.of(
                    "database",
                    "postgres",
                    "oracle",
                    "sql",
                    "aws",
                    "docker",
                    "kubernetes",
                    "microservice",
                    "backend");


    @Override
    public PromptMode determinePromptMode(TicketPromptRequest request) {
        String content =
                request.getDescription().toLowerCase();

        boolean complexTicket =
                COMPLEX_KEYWORDS.stream()
                        .anyMatch(content::contains);

        if(complexTicket
                || request.getDescription().length() > 500){

            return PromptMode.FEW_SHOT;
        }

        return PromptMode.STANDARD;
    }
}
