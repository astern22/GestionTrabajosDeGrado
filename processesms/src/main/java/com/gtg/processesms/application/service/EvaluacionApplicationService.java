package com.gtg.processesms.application.service;

import com.gtg.processesms.application.dto.EvaluacionResponseDTO;
import com.gtg.processesms.application.dto.EvaluacionSubmitDTO;
import com.gtg.processesms.application.dto.NotificacionEventDTO;
import com.gtg.processesms.application.validator.evaluacion.EstadoEvaluacionValidator;
import com.gtg.processesms.application.validator.evaluacion.EvaluacionValidator;
import com.gtg.processesms.application.validator.evaluacion.MaxAttemptsAfterEvaluationValidator;
import com.gtg.processesms.domain.exception.NotFoundException;
import com.gtg.processesms.domain.port.out.*;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EvaluacionApplicationService {
    private final EvaluacionRepositoryPort evaluacionRepositoryPort;
    private final FormatoRepositoryPort formatoRepositoryPort;
    private final FormatoVersionRepositoryPort formatoVersionRepositoryPort;
    private final UsuarioRepositoryPort usuarioRepositoryPort;
    private final NotificacionPort notificacionPort;

    @Transactional
    public EvaluacionResponseDTO evaluateFormato(EvaluacionSubmitDTO dto) {
//        EvaluacionValidator validator = new MaxAttemptsAfterEvaluationValidator(formatoRepositoryPort, formatoVersionRepositoryPort)
//                .linkWith(new EstadoEvaluacionValidator(formatoVersionRepositoryPort));
        EvaluacionValidator validator = new EstadoEvaluacionValidator(formatoVersionRepositoryPort)
                .linkWith(new MaxAttemptsAfterEvaluationValidator(formatoRepositoryPort, formatoVersionRepositoryPort));
        validator.validate(dto);

        var formatoAggOpt = formatoRepositoryPort.findById(dto.getFormatoId());
        if (formatoAggOpt.isEmpty()) {
            throw new NotFoundException("Formato no encontrado id=" + dto.getFormatoId());
        }

        var formatoAgg = formatoAggOpt.get();

        var coordinadorOpt = usuarioRepositoryPort.findById(dto.getCoordinadorId());
        if (coordinadorOpt.isEmpty()) {
            throw new NotFoundException("Coordinador no encontrado id=" + dto.getCoordinadorId());
        }
        Usuario coordinador = coordinadorOpt.get();

        var versionOpt = formatoVersionRepositoryPort.findTopByFormatoIdOrderByIdDesc(formatoAgg.getFormatoId());
        if (versionOpt.isEmpty()) {
            throw new NotFoundException("No se encontró ninguna versión para formato id=" + formatoAgg.getFormatoId());
        }
        var version = versionOpt.get();

        com.gtg.processesms.domain.model.EvaluacionAggregate evalDomain = com.gtg.processesms.domain.model.EvaluacionAggregate.builder()
                .formatoId(formatoAgg.getFormatoId())
                .formatoVersionId(version.getId())
                .coordinadorId(coordinador.getId())
                .decision(dto.getDecision())
                .comentarios(dto.getComentarios())
                .fechaEvaluacion(OffsetDateTime.now())
                .build();

        var savedEval = evaluacionRepositoryPort.save(evalDomain);

        formatoRepositoryPort.updateEstadoFormato(formatoAgg.getFormatoId(), dto.getDecision());
        formatoVersionRepositoryPort.updateEstadoVersion(version.getId(), dto.getDecision());

        List<String> estudiantesEmail = formatoRepositoryPort.findEstudiantesEmailsByFormatoId(formatoAgg.getFormatoId());
        String docenteEmail = usuarioRepositoryPort.findById(formatoAgg.getDocenteId())
                .map(Usuario::getCorreo).orElse(null);

        NotificacionEventDTO evento = NotificacionEventDTO.builder()
                .id(formatoAgg.getFormatoId())
                .tipoEvento("FORMATO_EVALUADO")
                .titulo(version.getTitulo())
                .docenteEmail(docenteEmail)
                .estudiantesEmail(estudiantesEmail)
                .build();
        notificacionPort.enviarEvento(evento);

        EvaluacionResponseDTO response = EvaluacionResponseDTO.builder()
                .id(savedEval.getId())
                .formatoId(formatoAgg.getFormatoId())
                .formatoVersionId(version.getId())
                .coordinadorId(coordinador.getId())
                .decision(savedEval.getDecision().name())
                .comentarios(savedEval.getComentarios())
                .fechaEvaluacion(savedEval.getFechaEvaluacion() != null ? savedEval.getFechaEvaluacion().toString() : null)
                .build();

        return response;
    }
}
