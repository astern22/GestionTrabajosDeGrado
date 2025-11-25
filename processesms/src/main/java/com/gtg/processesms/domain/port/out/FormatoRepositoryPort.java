package com.gtg.processesms.domain.port.out;

import com.gtg.processesms.domain.model.FormatoAggregate;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.Usuario;

import java.util.Optional;
import java.util.UUID;

public interface FormatoRepositoryPort {
    FormatoAggregate save(FormatoAggregate formato);
    Optional<FormatoAggregate> findById(UUID id);
    int countVersionsByFormatoId(UUID formatoId);
    boolean existsFormatoEnRevisionByEstudianteCorreo(String correo);
    boolean existsFormatoCorreccionesByEstudianteCorreo(String correo);
}
