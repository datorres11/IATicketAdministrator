package com.ticket.administrator.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.ticket.administrator.dto.PromptMetricsResponse;
import com.ticket.administrator.dto.TicketPromptRequest;
import com.ticket.administrator.dto.TicketResponse;
import com.ticket.administrator.services.ITicketAdministratorServices;
import com.ticket.administrator.services.metrics.IPromptMetricsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/ticket/administrator/")
public class TicketAdministratorController {

    @Autowired
    private ITicketAdministratorServices iTicketAdministratorService;

    @Autowired
    private IPromptMetricsService iPromptMetricsService;

    @PostMapping("analyze")
    public ResponseEntity<TicketResponse> ticketAnalyzing(@RequestBody TicketPromptRequest ticketRequest) {
        return ResponseEntity.ok(iTicketAdministratorService.ticketAnalyzing(ticketRequest));
    }

    @GetMapping("metrics/prompts")
    public ResponseEntity<List<PromptMetricsResponse>> metricsPrompts(){
        return ResponseEntity.ok(iPromptMetricsService.getMetrics());
    }
}
