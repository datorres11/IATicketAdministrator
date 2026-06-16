package com.ticket.administrator.repository;

import com.ticket.administrator.entity.PromptExecution;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PromptExcutionRepository extends JpaRepository<PromptExecution,Long> {
}
