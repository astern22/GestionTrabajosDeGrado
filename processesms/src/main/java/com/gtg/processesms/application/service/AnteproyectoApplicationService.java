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
        // 1) Validaciones (chain)
        AnteproyectoValidator validator = new FormatoAceptadoValidator(formatoRepository)
                .linkWith(new AnteproyectoExistenteValidator(anteproyectoRepository));
        validator.validate(dto);

        // 2) Cargar formato y docente
        var formatoOpt = formatoRepository.findById(dto.getFormatoId());
        if (formatoOpt.isEmpty()) throw new NotFoundException("Formato no encontrado id=" + dto.getFormatoId());
        var formatoAgg = formatoOpt.get();

        Usuario docente = usuarioRepository.findById(dto.getDocenteId())
                .orElseThrow(() -> new NotFoundException("Docente no encontrado id=" + dto.getDocenteId()));

        // 3) buscar jefe de departamento (primer usuario con rol JefeDepartamento)
        Usuario jefe = usuarioRepository.findAll().stream()
                .filter(u -> u.getRol().name().equalsIgnoreCase("JefeDepartamento"))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("No se encontró un jefe de departamento registrado"));

        // 4) construir aggregate y persistir via puerto
        AnteproyectoAggregate agg = AnteproyectoAggregate.builder()
                .formatoId(formatoAgg.getFormatoId())
                .docenteId(docente.getId())
                .archivoPath(dto.getArchivoPath())
                .estado(com.gtg.processesms.domain.model.enums.EstadoAnteproyecto.En_Revision)
                .fechaSubida(OffsetDateTime.now())
                .jefeDepartamentoId(jefe.getId())
                .build();

        AnteproyectoAggregate saved = anteproyectoRepository.save(agg);

        // 5) notificación (docente + jefe)
        NotificacionEventDTO evento = NotificacionEventDTO.builder()
                .tipoEvento("ANTEPROYECTO_SUBIDO")
                .titulo(formatoAgg.getTitulo())
                .docenteEmail(docente.getCorreo())
                .jefeDepartamentoEmail(jefe.getCorreo())
                .build();

        notificacionPort.enviarEvento(evento);

        // 6) respuesta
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
        // Validadores: (1) jefe existe y es jefe, (2) anteproyecto existe y esté En_Revision, (3) evaluadores sean docentes
        AsignacionValidator validator = new JefeDepartamentoValidator(usuarioRepository)
                .linkWith(new AnteproyectoDisponibleValidator(anteproyectoRepository))
                .linkWith(new EvaluadoresProgramaValidator(usuarioRepository));
        validator.validate(dto);

        // obtener anteproyecto
        var anteOpt = anteproyectoRepository.findById(dto.getAnteproyectoId());
        if (anteOpt.isEmpty()) throw new NotFoundException("Anteproyecto no encontrado id=" + dto.getAnteproyectoId());
        AnteproyectoAggregate ante = anteOpt.get();

        // obtener evaluadores
        List<Usuario> evaluadores = usuarioRepository.findAllById(dto.getEvaluadoresIds());
        if (evaluadores == null || evaluadores.isEmpty())
            throw new ValidationException("No se encontraron evaluadores para los ids proporcionados");

        List<UUID> evalIds = evaluadores.stream().map(Usuario::getId).collect(Collectors.toList());
        // aplicar asignación en el aggregate
        ante.asignarEvaluadores(evalIds);

        AnteproyectoAggregate saved = anteproyectoRepository.save(ante);

        // No se envía notificación aquí (podemos hacerlo opcionalmente)
        // Crear respuesta
        return AsignarEvaluadoresResponseDTO.builder()
                .anteproyectoId(saved.getId())
                .jefeDepartamentoId(saved.getJefeDepartamentoId())
                .evaluadoresIds(saved.getEvaluadoresIds())
                .build();
    }
}
