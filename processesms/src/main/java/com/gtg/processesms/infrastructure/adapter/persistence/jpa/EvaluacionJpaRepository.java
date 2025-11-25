package com.gtg.processesms.infrastructure.adapter.persistence.jpa;

import com.gtg.processesms.infrastructure.adapter.persistence.entity.EvaluacionCoordinador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EvaluacionJpaRepository extends JpaRepository<EvaluacionCoordinador, UUID> {
}
