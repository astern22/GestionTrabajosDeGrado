package com.gtg.processesms.infrastructure.adapter.persistence.adapter;

import com.gtg.processesms.domain.model.AnteproyectoAggregate;
import com.gtg.processesms.domain.port.out.AnteproyectoRepositoryPort;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.Anteproyecto;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.Formato;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.Usuario;
import com.gtg.processesms.infrastructure.adapter.persistence.jpa.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class AnteproyectoRepositoryAdapter implements AnteproyectoRepositoryPort {

    private final AnteproyectoJpaRepository anteproyectoJpaRepository;
    private final FormatoJpaRepository formatoJpaRepository;
    private final UsuarioJpaRepository usuarioJpaRepository;

    @Override
    @Transactional
    public AnteproyectoAggregate save(AnteproyectoAggregate agg) {
        // Crear o actualizar entidad
        Anteproyecto entity;
        if (agg.getId() == null) {
            entity = new Anteproyecto();
            // formato
            Formato formato = formatoJpaRepository.findById(agg.getFormatoId())
                    .orElseThrow(() -> new IllegalArgumentException("Formato no encontrado id=" + agg.getFormatoId()));
            entity.setFormato(formato);
            Usuario docente = usuarioJpaRepository.findById(agg.getDocenteId())
                    .orElseThrow(() -> new IllegalArgumentException("Docente no encontrado id=" + agg.getDocenteId()));
            entity.setDocente(docente);
            entity.setArchivoPath(agg.getArchivoPath());
            entity.setFechaSubida(agg.getFechaSubida() != null ? agg.getFechaSubida() : OffsetDateTime.now());
            entity.setEstado(agg.getEstado());
            if (agg.getJefeDepartamentoId() != null) {
                Usuario jefe = usuarioJpaRepository.findById(agg.getJefeDepartamentoId()).orElse(null);
                entity.setJefeDepartamento(jefe);
            }
            // evaluadores si vienen
            if (agg.getEvaluadoresIds() != null && !agg.getEvaluadoresIds().isEmpty()) {
                List<Usuario> evals = usuarioJpaRepository.findAllById(agg.getEvaluadoresIds());
                entity.setEvaluadores(evals);
            }
            Anteproyecto saved = anteproyectoJpaRepository.save(entity);
            return mapToAggregate(saved);
        } else {
            // update
            entity = anteproyectoJpaRepository.findById(agg.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Anteproyecto no encontrado id=" + agg.getId()));
            entity.setArchivoPath(agg.getArchivoPath());
            entity.setEstado(agg.getEstado());
            entity.setFechaSubida(agg.getFechaSubida() != null ? agg.getFechaSubida() : entity.getFechaSubida());
            if (agg.getEvaluadoresIds() != null) {
                List<Usuario> evals = usuarioJpaRepository.findAllById(agg.getEvaluadoresIds());
                entity.setEvaluadores(evals);
            }
            Anteproyecto saved = anteproyectoJpaRepository.save(entity);
            return mapToAggregate(saved);
        }
    }

    @Override
    public Optional<AnteproyectoAggregate> findById(UUID id) {
        return anteproyectoJpaRepository.findById(id).map(this::mapToAggregate);
    }

    @Override
    public boolean existsByFormatoId(UUID formatoId) {
        return anteproyectoJpaRepository.existsByFormatoId(formatoId);
    }

    private AnteproyectoAggregate mapToAggregate(Anteproyecto e) {
        List<UUID> evalIds = e.getEvaluadores() != null ? e.getEvaluadores().stream().map(Usuario::getId).collect(Collectors.toList()) : null;
        UUID jefeId = e.getJefeDepartamento() != null ? e.getJefeDepartamento().getId() : null;
        return AnteproyectoAggregate.builder()
                .id(e.getId())
                .formatoId(e.getFormato() != null ? e.getFormato().getId() : null)
                .docenteId(e.getDocente() != null ? e.getDocente().getId() : null)
                .archivoPath(e.getArchivoPath())
                .fechaSubida(e.getFechaSubida())
                .estado(e.getEstado())
                .evaluadoresIds(evalIds)
                .jefeDepartamentoId(jefeId)
                .build();
    }
}
