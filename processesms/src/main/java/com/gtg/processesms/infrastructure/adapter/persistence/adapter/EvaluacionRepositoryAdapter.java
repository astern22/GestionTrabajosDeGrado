package com.gtg.processesms.infrastructure.adapter.persistence.adapter;

import com.gtg.processesms.domain.model.EvaluacionAggregate;
import com.gtg.processesms.domain.port.out.EvaluacionRepositoryPort;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.EvaluacionCoordinador;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.Formato;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.FormatoVersion;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.Usuario;
import com.gtg.processesms.infrastructure.adapter.persistence.jpa.EvaluacionJpaRepository;
import com.gtg.processesms.infrastructure.adapter.persistence.jpa.FormatoJpaRepository;
import com.gtg.processesms.infrastructure.adapter.persistence.jpa.FormatoVersionJpaRepository;
import com.gtg.processesms.infrastructure.adapter.persistence.jpa.UsuarioJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Component
@RequiredArgsConstructor
public class EvaluacionRepositoryAdapter implements EvaluacionRepositoryPort {
    private final EvaluacionJpaRepository evaluacionJpaRepository;
    private final FormatoJpaRepository formatoJpaRepository;
    private final FormatoVersionJpaRepository formatoVersionJpaRepository;
    private final UsuarioJpaRepository usuarioJpaRepository;

    @Override
    @Transactional
    public EvaluacionAggregate save(EvaluacionAggregate evaluacion) {
        Formato formato = formatoJpaRepository.findById(evaluacion.getFormatoId()).orElseThrow(() -> new IllegalArgumentException("Formato no encontrado id=" + evaluacion.getFormatoId()));

        FormatoVersion version = null;
        if (evaluacion.getFormatoVersionId() != null) {
            version = formatoVersionJpaRepository.findById(evaluacion.getFormatoVersionId()).orElse(null);
        } else {
            version = formatoVersionJpaRepository.findTopByFormatoIdOrderByVersionDesc(formato.getId()).orElse(null);
        }

        Usuario coordinador = usuarioJpaRepository.findById(evaluacion.getCoordinadorId()).orElseThrow(() -> new IllegalArgumentException("Coordinador no encontrado id=" + evaluacion.getCoordinadorId()));

        EvaluacionCoordinador entity = EvaluacionCoordinador.builder().formato(formato).formatoVersion(version).coordinador(coordinador).decision(evaluacion.getDecision()).comentarios(evaluacion.getComentarios()).fechaEvaluacion(evaluacion.getFechaEvaluacion() != null ? evaluacion.getFechaEvaluacion() : OffsetDateTime.now()).build();

        EvaluacionCoordinador saved = evaluacionJpaRepository.save(entity);

        return EvaluacionAggregate.builder().id(saved.getId()).formatoId(saved.getFormato().getId()).formatoVersionId(saved.getFormatoVersion() != null ? saved.getFormatoVersion().getId() : null).coordinadorId(saved.getCoordinador().getId()).decision(saved.getDecision()).comentarios(saved.getComentarios()).fechaEvaluacion(saved.getFechaEvaluacion()).build();
    }
}
