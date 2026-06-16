package com.ticket.administrator.repository;

import com.ticket.administrator.entity.TicketAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TicketAnalysisRepository extends JpaRepository<TicketAnalysis, Long> {
}
