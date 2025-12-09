package com.gtg.processesms.domain.port.out;

import com.gtg.processesms.domain.model.FormatoAggregate;
import com.gtg.processesms.domain.model.enums.DecisionCoordinador;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.Usuario;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FormatoRepositoryPort {
    FormatoAggregate save(FormatoAggregate formato);
    Optional<FormatoAggregate> findById(UUID id);
    boolean existsFormatoEnRevisionByEstudianteCorreo(String correo);
    boolean existsFormatoAprobadoByEstudianteCorreo(String correo);
    boolean existsFormatoCorreccionesByEstudianteCorreo(String correo);
    List<String> findEstudiantesEmailsByFormatoId(UUID formatoId);
    void updateEstadoFormato(UUID formatoId, DecisionCoordinador nuevoEstado);
}
