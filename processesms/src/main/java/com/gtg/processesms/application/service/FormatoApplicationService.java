package com.gtg.processesms.application.service;

import com.gtg.processesms.application.dto.FormatoResponseDTO;
import com.gtg.processesms.application.dto.FormatoSubmitDTO;
import com.gtg.processesms.application.dto.NotificacionEventDTO;
import com.gtg.processesms.application.validator.*;
import com.gtg.processesms.domain.exception.NotFoundException;
import com.gtg.processesms.domain.model.FormatoAggregate;
import com.gtg.processesms.domain.model.enums.DecisionCoordinador;
import com.gtg.processesms.domain.model.enums.Rol;
import com.gtg.processesms.domain.port.out.FormatoRepositoryPort;
import com.gtg.processesms.domain.port.out.NotificacionPort;
import com.gtg.processesms.domain.port.out.UsuarioRepositoryPort;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FormatoApplicationService {
    private final FormatoRepositoryPort formatoRepository;
    private final UsuarioRepositoryPort usuarioRepository;
//    private final NotificacionPort notificacionPort;

    @Transactional
    public FormatoResponseDTO submitFormato(FormatoSubmitDTO dto) {

        FormatoValidator validator = new EstudiantesSinFormatosEnRevisionValidator(formatoRepository, usuarioRepository)
                .linkWith(new ModalidadValidator())
                .linkWith(new CartaAceptacionValidator())
                .linkWith(new ReenvioStateValidator(formatoRepository));
        validator.validate(dto);

        FormatoAggregate aggregate;
        boolean esReenvio = dto.getFormatoId() != null;
        if (!esReenvio) {
            // crear aggregate (solo valores esenciales; persistencia adapter mapeará)
            Usuario estudiante1 = usuarioRepository.findByCorreo(dto.getEstudianteCorreo1())
                    .orElseThrow(() -> new NotFoundException("Estudiante no encontrado con correo: " + dto.getEstudianteCorreo1()));
            Usuario docente = usuarioRepository.findById(dto.getDocenteId())
                    .orElseThrow(() -> new NotFoundException("Docente no encontrado con ID: " + dto.getDocenteId()));
            aggregate = FormatoAggregate.builder()
                    .estudiante1Id(estudiante1.getId())
                    .estudiante2Id(dto.getEstudianteCorreo2() != null ? usuarioRepository.findByCorreo(dto.getEstudianteCorreo2()).map(Usuario::getId).orElse(null) : null)
                    .docenteId(docente.getId())
                    .titulo(dto.getTitulo())
                    .modalidad(dto.getModalidad())
                    .director(dto.getDirector())
                    .coDirector(dto.getCoDirector())
                    .fechaPresentacion(dto.getFechaPresentacion())
                    .estado(DecisionCoordinador.En_Revision)
                    .objetivosEspecificos(dto.getObjetivosEspecificos())
                    .objetivosGenerales(dto.getObjetivosGenerales())
                    .intentos(1)
                    .maxIntentos(3)
                    .build();
        } else {
            // reenvio -> obtener aggregate actual
            FormatoAggregate existing = formatoRepository.findById(dto.getFormatoId())
                    .orElseThrow(() -> new NotFoundException("Formato no encontrado con ID: " + dto.getFormatoId()));
            existing.marcarReenvio();
            // actualizar campos relevantes
            existing = FormatoAggregate.builder()
                    .id(existing.getId())
                    .estudiante1Id(existing.getEstudiante1Id())
                    .estudiante2Id(existing.getEstudiante2Id())
                    .docenteId(existing.getDocenteId())
                    .titulo(dto.getTitulo())
                    .modalidad(dto.getModalidad())
                    .director(dto.getDirector())
                    .coDirector(dto.getCoDirector())
                    .fechaPresentacion(dto.getFechaPresentacion())
                    .estado(existing.getEstado())
                    .intentos(existing.getIntentos())
                    .maxIntentos(existing.getMaxIntentos())
                    .objetivosEspecificos(dto.getObjetivosEspecificos())
                    .objetivosGenerales(dto.getObjetivosGenerales())
                    .createdAt(existing.getCreatedAt())
                    .updatedAt(existing.getUpdatedAt())
                    .build();
            aggregate = existing;
        }

        // 3) Persistir usando puerto (adapter hará mapeo a entidades JPA y creará FormatoVersion)
        FormatoAggregate saved = formatoRepository.save(aggregate);

        // 4) Preparar evento de notificación y enviarlo (asimulado por Rabbit/Logger)
        // Obtener emails: docente y coordinadores
        Usuario docente = usuarioRepository.findById(saved.getDocenteId())
                .orElseThrow(() -> new NotFoundException("Docente no encontrado con ID: " + saved.getDocenteId()));
        List<String> coordinadoresEmail = usuarioRepository.findCorreosByRol(Rol.Coordinador);

        NotificacionEventDTO evento = NotificacionEventDTO.builder()
                .id(saved.getId())
                .tipoEvento("FORMATO_SUBIDO")
                .titulo(saved.getTitulo())
                .docenteEmail(docente.getCorreo())
                .coordinadoresEmail(coordinadoresEmail)
                .build();

//        notificacionPort.enviarEvento(evento);

        // 5) Construir response DTO (versión mínima; adapter persiste versión y asigna ids)
        // Para tener version/id del fichero, el adapter debe retornar aggregate con id y version -> en nuestro adapter devolveremos id del FormatoVersion guardado como id
        FormatoResponseDTO response = FormatoResponseDTO.builder()
                .id(saved.getId())
                .formatoId(saved.getId()) // si quieres distinguir formatoId vs version, ajustar adapter para retornar dos ids
                .version(1) // adapter podría proveer real version, por simplicidad 1 o calcular
                .titulo(saved.getTitulo())
                .modalidad(saved.getModalidad())
                .director(saved.getDirector())
                .coDirector(saved.getCoDirector())
                .archivoFormatoPath(dto.getArchivoFormatoPath())
                .cartaAceptacion(dto.getCartaAceptacionPath())
                .estadoLocal(DecisionCoordinador.En_Revision)
                .enviadoPorId(dto.getEnviadoPorId())
                .fechaSubida(null)
                .build();

        return response;
    }
}
