package com.ticket.administrator.parser;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ticket.administrator.dto.TicketResponse;
import org.springframework.stereotype.Service;

@Service
public class ResponseParserService {

    private final ObjectMapper mapper=
            new ObjectMapper();

    public TicketResponse parse(
            String response){

        try{

            return mapper.readValue(
                    response,
                    TicketResponse.class
            );

        }catch(Exception e){

            throw new RuntimeException(
                    "Error parsing AI response",
                    e
            );

        }

    }

}
