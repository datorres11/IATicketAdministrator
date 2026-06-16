package com.ticket.administrator.entity;

import com.ticket.administrator.utilities.Category;
import com.ticket.administrator.utilities.Priority;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "ticket_analysis")
public class TicketAnalysis  extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "category")
    private Category category;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority")
    private Priority priority;

    @Column(name = "summary")
    private String summary;

    @Column(name = "team")
    private String team;

    @Column(name = "suggested_response")
    private String suggestedResponse;

    @Column(name = "status")
    private String status;

    @Column(name = "model")
    private String model;

    @Column(name = "model_name")
    private String modelName;

    @Column(name = "model_version")
    private String modelVersion;

    @Column(
            name = "confidence",
            precision = 5,
            scale = 2)
    private BigDecimal confidence;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_id")
    private Ticket ticket;
}
