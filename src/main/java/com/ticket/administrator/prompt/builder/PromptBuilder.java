package com.ticket.administrator.prompt.builder;

import com.ticket.administrator.dto.PromptInfoBuilder;
import com.ticket.administrator.dto.TicketPromptRequest;
import com.ticket.administrator.prompt.Loader.PromptTemplateLoader;
import com.ticket.administrator.prompt.model.PromptResult;
import com.ticket.administrator.prompt.model.PromptTemplates;
import com.ticket.administrator.prompt.model.PromptVersions;
import com.ticket.administrator.prompt.rules.PromptRules;
import com.ticket.administrator.utilities.PromptMode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PromptBuilder implements IPromptBuilder{

    private final PromptTemplateLoader promptTemplateLoader;
    private final List<PromptRules> promptRulesList;

    @Override
    public PromptResult build(TicketPromptRequest ticketPromptRequest, PromptMode promptMode) {
        StringBuilder additionalContext= new StringBuilder();
        String templateName="";
        String version="";
        PromptInfoBuilder promptInfoBuilder= new PromptInfoBuilder();

        validateTemplateAndVersion(promptInfoBuilder,promptMode);
        String prompt = buildPromptTemplate(promptInfoBuilder,ticketPromptRequest);
        additionalContextPrompt(additionalContext,ticketPromptRequest);
        String finalPrompt= prompt + additionalContext;

        log.info("Builder => version={}, template={}", promptInfoBuilder.getVersion(), promptInfoBuilder.getTemplateName());

        return PromptResult.builder()
                .prompt(finalPrompt)
                .templateName(promptInfoBuilder.getTemplateName())
                .promptVersion(promptInfoBuilder.getVersion())
                .build();
    }

    private void validateTemplateAndVersion(PromptInfoBuilder promptInfoBuilder,PromptMode promptMode){
        if(promptMode.equals(PromptMode.FEW_SHOT)) {
            promptInfoBuilder.setVersion(PromptVersions.TICKET_ANALYSIS_FEWSHOT_V1);
            promptInfoBuilder.setTemplateName(PromptTemplates.TICKET_ANALYSIS_FEWSHOT_V1);
        }else{
            promptInfoBuilder.setVersion(PromptVersions.TICKET_ANALYSIS_V1);
            promptInfoBuilder.setTemplateName(PromptTemplates.TICKET_ANALYSIS_V1);
        }
    }

    private String buildPromptTemplate(PromptInfoBuilder promptInfoBuilder,TicketPromptRequest ticketPromptRequest){
        return promptTemplateLoader
                .loadTemplate(promptInfoBuilder.getTemplateName())
                .replace(
                        "{{title}}",
                        ticketPromptRequest.getTitle()
                )
                .replace(
                        "{{description}}",
                        ticketPromptRequest.getDescription()
                );
    }

    private void additionalContextPrompt(StringBuilder additionalContext,TicketPromptRequest ticketPromptRequest){
        for (PromptRules rule: promptRulesList){
            if(rule.applies(ticketPromptRequest)){
                additionalContext
                        .append("\n\n")
                        .append(rule.buildContext(ticketPromptRequest));
            }
        }
    }
}
