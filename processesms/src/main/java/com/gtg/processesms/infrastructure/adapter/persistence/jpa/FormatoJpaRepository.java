package com.gtg.processesms.infrastructure.adapter.persistence.jpa;

import com.gtg.processesms.infrastructure.adapter.persistence.entity.Formato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface FormatoJpaRepository extends JpaRepository<Formato, UUID> {
    Optional<Formato> findById(UUID id);
}
