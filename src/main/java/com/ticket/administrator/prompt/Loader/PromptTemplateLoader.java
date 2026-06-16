package com.ticket.administrator.prompt.Loader;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Service
public class PromptTemplateLoader implements IPromptTemplateLoader{


    @Override
    public String loadTemplate(String templateName) {
        try {
            ClassPathResource resource =
                    new ClassPathResource(
                            "prompts/" + templateName
                    );

            return new String(
                    resource.getInputStream()
                            .readAllBytes(),
                    StandardCharsets.UTF_8
            );
        }catch(IOException e){
            throw  new RuntimeException("Error loading prompt tamplate",e);
        }
    }
}
