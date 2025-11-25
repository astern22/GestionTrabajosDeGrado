package com.gtg.processesms.domain.port.out;

import com.gtg.processesms.domain.model.enums.DecisionCoordinador;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.FormatoVersion;

import java.util.Optional;
import java.util.UUID;

public interface FormatoVersionRepositoryPort {
    Optional<FormatoVersion> findTopByFormatoIdOrderByIdDesc(UUID formatoId);
    FormatoVersion save(FormatoVersion version);
    int countByFormatoId(UUID formatoId);
    void updateEstadoVersion(UUID versionId, DecisionCoordinador nuevoEstado);
}
