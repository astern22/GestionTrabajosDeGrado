package com.gtg.processesms.infrastructure.adapter.persistence.adapter;

import com.gtg.processesms.domain.model.FormatoAggregate;
import com.gtg.processesms.domain.model.enums.DecisionCoordinador;
import com.gtg.processesms.domain.port.out.FormatoRepositoryPort;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.Formato;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.FormatoVersion;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.Usuario;
import com.gtg.processesms.infrastructure.adapter.persistence.jpa.FormatoJpaRepository;
import com.gtg.processesms.infrastructure.adapter.persistence.jpa.FormatoVersionJpaRepository;
import com.gtg.processesms.infrastructure.adapter.persistence.jpa.UsuarioJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class FormatoRepositoryAdapter implements FormatoRepositoryPort {
    private final FormatoJpaRepository formatoJpaRepository;
    private final FormatoVersionJpaRepository formatoVersionJpaRepository;
    private final UsuarioJpaRepository usuarioJpaRepository;

    @Override
    @Transactional
    public FormatoAggregate save(FormatoAggregate formatoAgg) {
        if (formatoAgg.getFormatoId() == null) {
            Formato formatoEntity = new Formato();
            Usuario estudiante1 = usuarioJpaRepository.findById(formatoAgg.getEstudiante1Id()).orElse(null);
            Usuario estudiante2 = formatoAgg.getEstudiante2Id() != null ? usuarioJpaRepository.findById(formatoAgg.getEstudiante2Id()).orElse(null) : null;
            Usuario docente = usuarioJpaRepository.findById(formatoAgg.getDocenteId()).orElse(null);

            formatoEntity.setEstudiante1(estudiante1);
            formatoEntity.setEstudiante2(estudiante2);
            formatoEntity.setDocente(docente);
            formatoEntity.setTitulo(formatoAgg.getTitulo());
            formatoEntity.setModalidad(formatoAgg.getModalidad());
            formatoEntity.setDirector(formatoAgg.getDirector());
            formatoEntity.setCoDirector(formatoAgg.getCoDirector());
            formatoEntity.setFechaPresentacion(formatoAgg.getFechaPresentacion());
            formatoEntity.setEstado(formatoAgg.getEstado());
            formatoEntity.setIntentos(formatoAgg.getIntentos());
            formatoEntity.setMaxIntentos(formatoAgg.getMaxIntentos());
            formatoEntity.setCreatedAt(OffsetDateTime.now());
            formatoEntity.setUpdatedAt(OffsetDateTime.now());

            Formato savedFormato = formatoJpaRepository.save(formatoEntity);

            // Crear versión (primera)
            FormatoVersion version = new FormatoVersion();
            version.setFormato(savedFormato);
            version.setVersion(1);
            version.setTitulo(formatoAgg.getTitulo());
            version.setModalidad(formatoAgg.getModalidad());
            version.setDirector(formatoAgg.getDirector());
            version.setCoDirector(formatoAgg.getCoDirector());
            version.setFechaPresentacion(formatoAgg.getFechaPresentacion());
            version.setObjetivosEspecificos(formatoAgg.getObjetivosEspecificos());
            version.setObjetivosGenerales(formatoAgg.getObjetivosGenerales());
            version.setArchivoFormatoPath(formatoAgg.getArchivoFormatoPath());
            version.setEnviadoPor(docente);
            version.setFechaSubida(OffsetDateTime.now());
            FormatoVersion savedVersion = formatoVersionJpaRepository.save(version);

            // devolver aggregate con id = id de version para compatibilidad con el uso anterior (puedes ajustar)
            return FormatoAggregate.builder()
                    .formatoId(savedFormato.getId())
                    .formatoVersionId(savedVersion.getId())
                    .estudiante1Id(savedFormato.getEstudiante1() != null ? savedFormato.getEstudiante1().getId() : null)
                    .estudiante2Id(savedFormato.getEstudiante2() != null ? savedFormato.getEstudiante2().getId() : null)
                    .docenteId(savedFormato.getDocente() != null ? savedFormato.getDocente().getId() : null)
                    .titulo(savedVersion.getTitulo())
                    .modalidad(savedVersion.getModalidad())
                    .director(savedVersion.getDirector())
                    .coDirector(savedVersion.getCoDirector())
                    .fechaPresentacion(savedVersion.getFechaPresentacion())
                    .estado(savedVersion.getEstadoLocal())
                    .intentos(savedFormato.getIntentos())
                    .maxIntentos(savedFormato.getMaxIntentos())
                    .objetivosEspecificos(savedVersion.getObjetivosEspecificos())
                    .objetivosGenerales(savedVersion.getObjetivosGenerales())
                    .archivoFormatoPath(savedVersion.getArchivoFormatoPath())
                    .createdAt(savedFormato.getCreatedAt())
                    .updatedAt(savedFormato.getUpdatedAt())
                    .build();
        } else {
            // Reenvío: buscar Formato original por id de Formato (aquí asumimos que formatoAgg.id es el id de Formato)
            Optional<Formato> formatoOpt = formatoJpaRepository.findById(formatoAgg.getFormatoId());
            if (formatoOpt.isEmpty()) throw new IllegalArgumentException("Formato no encontrado con ID: " + formatoAgg.getFormatoId());
            Formato formato = formatoOpt.get();
            formato.setIntentos(formatoAgg.getIntentos());
            formato.setEstado(formatoAgg.getEstado());
            formato.setTitulo(formatoAgg.getTitulo());
            formato.setModalidad(formatoAgg.getModalidad());
            formato.setDirector(formatoAgg.getDirector());
            formato.setCoDirector(formatoAgg.getCoDirector());
            formato.setFechaPresentacion(formatoAgg.getFechaPresentacion());
            formato.setUpdatedAt(OffsetDateTime.now());
            Formato saved = formatoJpaRepository.save(formato);

            // crear nueva version
            FormatoVersion version = new FormatoVersion();
            version.setFormato(saved);
            int nuevaVersion = formatoVersionJpaRepository.countByFormatoId(saved.getId()) + 1;
            version.setVersion(nuevaVersion);
            version.setTitulo(formatoAgg.getTitulo());
            version.setModalidad(formatoAgg.getModalidad());
            version.setDirector(formatoAgg.getDirector());
            version.setCoDirector(formatoAgg.getCoDirector());
            version.setFechaPresentacion(formatoAgg.getFechaPresentacion());
            version.setObjetivosEspecificos(formatoAgg.getObjetivosEspecificos());
            version.setObjetivosGenerales(formatoAgg.getObjetivosGenerales());
            version.setArchivoFormatoPath(formatoAgg.getArchivoFormatoPath());
            version.setEnviadoPor(saved.getDocente());
            version.setFechaSubida(OffsetDateTime.now());
            FormatoVersion savedVersion = formatoVersionJpaRepository.save(version);

            return FormatoAggregate.builder()
                    .formatoId(saved.getId())
                    .formatoVersionId(savedVersion.getId())
                    .estudiante1Id(saved.getEstudiante1() != null ? saved.getEstudiante1().getId() : null)
                    .estudiante2Id(saved.getEstudiante2() != null ? saved.getEstudiante2().getId() : null)
                    .docenteId(saved.getDocente() != null ? saved.getDocente().getId() : null)
                    .titulo(savedVersion.getTitulo())
                    .modalidad(savedVersion.getModalidad())
                    .director(savedVersion.getDirector())
                    .coDirector(savedVersion.getCoDirector())
                    .fechaPresentacion(savedVersion.getFechaPresentacion())
                    .estado(savedVersion.getEstadoLocal())
                    .intentos(saved.getIntentos())
                    .maxIntentos(saved.getMaxIntentos())
                    .objetivosEspecificos(savedVersion.getObjetivosEspecificos())
                    .objetivosGenerales(savedVersion.getObjetivosGenerales())
                    .archivoFormatoPath(savedVersion.getArchivoFormatoPath())
                    .createdAt(saved.getCreatedAt())
                    .updatedAt(saved.getUpdatedAt())
                    .build();
        }
    }

    @Override
    public Optional<FormatoAggregate> findById(UUID id) {
        return formatoJpaRepository.findById(id).map(f -> {
            FormatoVersion ultimaVersion = formatoVersionJpaRepository
                    .findTopByFormatoIdOrderByVersionDesc(f.getId())
                    .orElse(null);

            return FormatoAggregate.builder()
                    .formatoId(f.getId())
                    .formatoVersionId(ultimaVersion.getId())
                    .estudiante1Id(f.getEstudiante1() != null ? f.getEstudiante1().getId() : null)
                    .estudiante2Id(f.getEstudiante2() != null ? f.getEstudiante2().getId() : null)
                    .docenteId(f.getDocente() != null ? f.getDocente().getId() : null)
                    .titulo(f.getTitulo())
                    .modalidad(f.getModalidad())
                    .director(f.getDirector())
                    .coDirector(f.getCoDirector())
                    .fechaPresentacion(f.getFechaPresentacion())
                    .estado(f.getEstado())
                    .intentos(f.getIntentos())
                    .maxIntentos(f.getMaxIntentos())
                    .objetivosGenerales(ultimaVersion != null ? ultimaVersion.getObjetivosGenerales() : null)
                    .objetivosEspecificos(ultimaVersion != null ? ultimaVersion.getObjetivosEspecificos() : null)
                    .archivoFormatoPath(ultimaVersion.getArchivoFormatoPath())
                    .createdAt(f.getCreatedAt())
                    .updatedAt(f.getUpdatedAt())
                    .build();
        });
    }

    @Override
    public int countVersionsByFormatoId(UUID formatoId) {
        return formatoVersionJpaRepository.countByFormatoId(formatoId);
    }

    @Override
    public boolean existsFormatoEnRevisionByEstudianteCorreo(String correo) {
        return formatoJpaRepository.existsFormatoEstadoByEstudianteCorreo(correo, DecisionCoordinador.En_Revision);
    }

    @Override
    public boolean existsFormatoCorreccionesByEstudianteCorreo(String correo) {
        return formatoJpaRepository.existsFormatoEstadoByEstudianteCorreo(correo, DecisionCoordinador.Correcciones);
    }
}
