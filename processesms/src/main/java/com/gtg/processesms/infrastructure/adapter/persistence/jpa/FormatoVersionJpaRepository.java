package com.gtg.processesms.infrastructure.adapter.persistence.jpa;

import com.gtg.processesms.infrastructure.adapter.persistence.entity.FormatoVersion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface FormatoVersionJpaRepository extends JpaRepository<FormatoVersion, UUID> {
    int countByFormatoId(UUID formatoId);
    Optional<FormatoVersion> findTopByFormatoIdOrderByVersionDesc(UUID formatoId);
}
