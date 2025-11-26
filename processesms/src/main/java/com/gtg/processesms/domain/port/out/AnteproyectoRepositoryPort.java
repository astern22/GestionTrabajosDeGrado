package com.gtg.processesms.domain.port.out;

import com.gtg.processesms.domain.model.AnteproyectoAggregate;

import java.util.Optional;
import java.util.UUID;

public interface AnteproyectoRepositoryPort {
    AnteproyectoAggregate save(AnteproyectoAggregate anteproyecto);
    Optional<AnteproyectoAggregate> findById(UUID id);
    boolean existsByFormatoId(UUID formatoId);
}
