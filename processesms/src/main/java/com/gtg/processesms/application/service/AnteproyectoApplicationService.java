package com.gtg.processesms.application.service;

import com.gtg.processesms.application.dto.*;
import com.gtg.processesms.application.validator.anteproyecto.AnteproyectoExistenteValidator;
import com.gtg.processesms.application.validator.anteproyecto.AnteproyectoValidator;
import com.gtg.processesms.application.validator.anteproyecto.FormatoAceptadoValidator;
import com.gtg.processesms.application.validator.asignacioneval.AnteproyectoDisponibleValidator;
import com.gtg.processesms.application.validator.asignacioneval.AsignacionValidator;
import com.gtg.processesms.application.validator.asignacioneval.EvaluadoresProgramaValidator;
import com.gtg.processesms.application.validator.asignacioneval.JefeDepartamentoValidator;
import com.gtg.processesms.domain.exception.NotFoundException;
import com.gtg.processesms.domain.exception.ValidationException;
import com.gtg.processesms.domain.model.AnteproyectoAggregate;
import com.gtg.processesms.domain.port.out.AnteproyectoRepositoryPort;
import com.gtg.processesms.domain.port.out.FormatoRepositoryPort;
import com.gtg.processesms.domain.port.out.NotificacionPort;
import com.gtg.processesms.domain.port.out.UsuarioRepositoryPort;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnteproyectoApplicationService {
    private final AnteproyectoRepositoryPort anteproyectoRepository;
    private final FormatoRepositoryPort formatoRepository;
    private final UsuarioRepositoryPort usuarioRepository;
    private final NotificacionPort notificacionPort;

    @Transactional
    public AnteproyectoResponseDTO submitAnteproyecto(AnteproyectoSubmitDTO dto) {
        AnteproyectoValidator validator = new FormatoAceptadoValidator(formatoRepository);
        validator.linkWith(new AnteproyectoExistenteValidator(anteproyectoRepository));
        validator.validate(dto);

        var formatoOpt = formatoRepository.findById(dto.getFormatoId());
        if (formatoOpt.isEmpty()) throw new NotFoundException("Formato no encontrado id=" + dto.getFormatoId());
        var formatoAgg = formatoOpt.get();

        Usuario docente = usuarioRepository.findById(dto.getDocenteId())
                .orElseThrow(() -> new NotFoundException("Docente no encontrado id=" + dto.getDocenteId()));

        Usuario jefe = usuarioRepository.findAll().stream()
                .filter(u -> u.getRol().name().equalsIgnoreCase("JefeDepartamento"))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("No se encontró un jefe de departamento registrado"));

        AnteproyectoAggregate agg = AnteproyectoAggregate.builder()
                .formatoId(formatoAgg.getFormatoId())
                .docenteId(docente.getId())
                .archivoPath(dto.getArchivoPath())
                .estado(com.gtg.processesms.domain.model.enums.EstadoAnteproyecto.En_Revision)
                .fechaSubida(OffsetDateTime.now())
                .jefeDepartamentoId(jefe.getId())
                .build();

        AnteproyectoAggregate saved = anteproyectoRepository.save(agg);

        NotificacionEventDTO evento = NotificacionEventDTO.builder()
                .tipoEvento("ANTEPROYECTO_SUBIDO")
                .titulo(formatoAgg.getTitulo())
                .docenteEmail(docente.getCorreo())
                .jefeDepartamentoEmail(jefe.getCorreo())
                .build();

        notificacionPort.enviarEvento(evento);

        return AnteproyectoResponseDTO.builder()
                .id(saved.getId())
                .formatoId(saved.getFormatoId())
                .docenteId(saved.getDocenteId())
                .archivoPath(saved.getArchivoPath())
                .estado(saved.getEstado().name())
                .fechaSubida(saved.getFechaSubida() != null ? saved.getFechaSubida().toString() : null)
                .evaluadoresIds(saved.getEvaluadoresIds())
                .build();
    }

    @Transactional
    public AsignarEvaluadoresResponseDTO asignarEvaluadores(AsignarEvaluadoresSubmitDTO dto) {
        AsignacionValidator validator = new JefeDepartamentoValidator(usuarioRepository);

        validator
                .linkWith(new AnteproyectoDisponibleValidator(anteproyectoRepository))
                .linkWith(new EvaluadoresProgramaValidator(usuarioRepository));

        validator.validate(dto);

        var anteOpt = anteproyectoRepository.findById(dto.getAnteproyectoId());
        if (anteOpt.isEmpty()) throw new NotFoundException("Anteproyecto no encontrado id=" + dto.getAnteproyectoId());
        AnteproyectoAggregate ante = anteOpt.get();

        List<Usuario> evaluadores = usuarioRepository.findAllById(dto.getEvaluadoresIds());
        if (evaluadores == null || evaluadores.isEmpty())
            throw new ValidationException("No se encontraron evaluadores para los ids proporcionados");

        List<UUID> evalIds = evaluadores.stream().map(Usuario::getId).collect(Collectors.toList());
        ante.asignarEvaluadores(evalIds);

        AnteproyectoAggregate saved = anteproyectoRepository.save(ante);

        return AsignarEvaluadoresResponseDTO.builder()
                .anteproyectoId(saved.getId())
                .jefeDepartamentoId(saved.getJefeDepartamentoId())
                .evaluadoresIds(saved.getEvaluadoresIds())
                .build();
    }
}
