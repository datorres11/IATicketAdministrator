package com.ticket.administrator.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "prompt_execution")
public class PromptExecution extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "system_prompt")
    private String systemPrompt;

    @Column(name = "user_prompt")
    private String userPrompt;

    @Column(name = "raw_response")
    private String rawResponse;

    @Column(name = "tokens_used")
    private Integer tokensUsed;

    @Column(name = "temperature")
    private Double temperature;

    @Column(name = "executions_times_ms")
    private Long executionsTimesMs;

    @Column(name = "prompt_version")
    private String promptVersion;

    @Column(name = "template_name")
    private String templateName;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_analysis_id")
    private TicketAnalysis analysis;
}
