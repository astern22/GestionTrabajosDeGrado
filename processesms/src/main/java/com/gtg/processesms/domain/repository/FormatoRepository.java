package com.gtg.processesms.domain.repository;

import com.gtg.processesms.infrastructure.adapter.persistence.entity.Formato;

import java.util.Optional;
import java.util.UUID;

public interface FormatoRepository {
    Formato save(Formato formato);
    Optional<Formato> findById(UUID id);
}
