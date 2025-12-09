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
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class FormatoRepositoryAdapter implements FormatoRepositoryPort {
    private final FormatoJpaRepository formatoRepo;
    private final FormatoVersionJpaRepository versionRepo;
    private final UsuarioJpaRepository usuarioRepo;

    @Override
    @Transactional
    public FormatoAggregate save(FormatoAggregate agg) {

        Formato formato = (agg.getFormatoId() == null)
                ? crearFormatoNuevo(agg)
                : actualizarFormatoExistente(agg);

        FormatoVersion version = crearVersion(formato, agg);

        return mapToAggregate(formato, version);
    }

    @Override
    public Optional<FormatoAggregate> findById(UUID id) {
        return formatoRepo.findById(id)
                .map(f -> {
                    FormatoVersion v = versionRepo.findTopByFormatoIdOrderByVersionDesc(f.getId()).orElse(null);
                    return mapToAggregate(f, v);
                });
    }

    @Override
    public boolean existsFormatoEnRevisionByEstudianteCorreo(String correo) {
        return formatoRepo.existsFormatoEstadoByEstudianteCorreo(correo, DecisionCoordinador.En_Revision);
    }

    @Override
    public boolean existsFormatoAprobadoByEstudianteCorreo(String correo) {
        return formatoRepo.existsFormatoEstadoByEstudianteCorreo(correo, DecisionCoordinador.Aprobado);
    }

    @Override
    public boolean existsFormatoCorreccionesByEstudianteCorreo(String correo) {
        return formatoRepo.existsFormatoEstadoByEstudianteCorreo(correo, DecisionCoordinador.Correcciones);
    }

    private Formato crearFormatoNuevo(FormatoAggregate agg) {
        Formato f = new Formato();

        f.setEstudiante1(usuarioRepo.findById(agg.getEstudiante1Id()).orElse(null));
        f.setEstudiante2(agg.getEstudiante2Id() != null ?
                usuarioRepo.findById(agg.getEstudiante2Id()).orElse(null) : null);

        f.setDocente(usuarioRepo.findById(agg.getDocenteId()).orElse(null));

        copiarCamposPrincipales(f, agg);
        f.setIntentos(agg.getIntentos());
        f.setMaxIntentos(agg.getMaxIntentos());

        f.setCreatedAt(OffsetDateTime.now());
        f.setUpdatedAt(OffsetDateTime.now());

        return formatoRepo.save(f);
    }

    private Formato actualizarFormatoExistente(FormatoAggregate agg) {
        Formato f = formatoRepo.findById(agg.getFormatoId())
                .orElseThrow(() -> new IllegalArgumentException("Formato no encontrado"));

        copiarCamposPrincipales(f, agg);
        f.setIntentos(agg.getIntentos());
        f.setUpdatedAt(OffsetDateTime.now());

        return formatoRepo.save(f);
    }

    private void copiarCamposPrincipales(Formato f, FormatoAggregate agg) {
        f.setTitulo(agg.getTitulo());
        f.setModalidad(agg.getModalidad());
        f.setDirector(agg.getDirector());
        f.setCoDirector(agg.getCoDirector());
        f.setFechaPresentacion(agg.getFechaPresentacion());
        f.setEstado(agg.getEstado());
    }

    private FormatoVersion crearVersion(Formato formato, FormatoAggregate agg) {
        FormatoVersion v = new FormatoVersion();

        v.setFormato(formato);
        v.setVersion(versionRepo.countByFormatoId(formato.getId()) + 1);

        v.setTitulo(agg.getTitulo());
        v.setModalidad(agg.getModalidad());
        v.setDirector(agg.getDirector());
        v.setCoDirector(agg.getCoDirector());
        v.setFechaPresentacion(agg.getFechaPresentacion());
        v.setObjetivosEspecificos(agg.getObjetivosEspecificos());
        v.setObjetivosGenerales(agg.getObjetivosGenerales());
        v.setArchivoFormatoPath(agg.getArchivoFormatoPath());

        v.setEnviadoPor(formato.getDocente());
        v.setFechaSubida(OffsetDateTime.now());

        return versionRepo.save(v);
    }

    private FormatoAggregate mapToAggregate(Formato f, FormatoVersion v) {
        return FormatoAggregate.builder()
                .formatoId(f.getId())
                .formatoVersionId(v != null ? v.getId() : null)
                .estudiante1Id(f.getEstudiante1() != null ? f.getEstudiante1().getId() : null)
                .estudiante2Id(f.getEstudiante2() != null ? f.getEstudiante2().getId() : null)
                .docenteId(f.getDocente() != null ? f.getDocente().getId() : null)
                .titulo(v != null ? v.getTitulo() : f.getTitulo())
                .modalidad(v != null ? v.getModalidad() : f.getModalidad())
                .director(v != null ? v.getDirector() : f.getDirector())
                .coDirector(v != null ? v.getCoDirector() : f.getCoDirector())
                .fechaPresentacion(v != null ? v.getFechaPresentacion() : f.getFechaPresentacion())
                .estado(f.getEstado())
                .intentos(f.getIntentos())
                .maxIntentos(f.getMaxIntentos())
                .objetivosEspecificos(v != null ? v.getObjetivosEspecificos() : null)
                .objetivosGenerales(v != null ? v.getObjetivosGenerales() : null)
                .archivoFormatoPath(v != null ? v.getArchivoFormatoPath() : null)
                .createdAt(f.getCreatedAt())
                .updatedAt(f.getUpdatedAt())
                .build();
    }

    @Override
    public List<String> findEstudiantesEmailsByFormatoId(UUID formatoId) {
        return formatoRepo.findById(formatoId)
                .map(f -> f.getEstudiantesEmails())
                .orElse(List.of());
    }

    @Override
    @Transactional
    public void updateEstadoFormato(UUID formatoId, DecisionCoordinador nuevoEstado) {

        Formato formato = formatoRepo.findById(formatoId)
                .orElseThrow(() -> new IllegalArgumentException("Formato no encontrado"));

        formato.setEstado(nuevoEstado);
        formato.setUpdatedAt(OffsetDateTime.now());

        formatoRepo.save(formato);
    }
}
