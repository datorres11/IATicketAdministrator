package com.ticket.administrator.ai;

import org.springframework.stereotype.Service;

@Service
public class AIResponseSanitizer {

    public String sanitize(
            String response){

        return response
                .replace("```json","")
                .replace("```","")
                .trim();

    }

}