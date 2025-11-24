package com.gtg.processesms.infrastructure.adapter.persistence.repository;

import com.gtg.processesms.infrastructure.adapter.persistence.entity.Formato;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataFormatoRepository extends JpaRepository<Formato, UUID> {
}
