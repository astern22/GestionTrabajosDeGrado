package com.gtg.reportsms.service.builder;

import com.gtg.reportsms.dto.FormatoReporteDTO;
import com.gtg.reportsms.entity.Formato;
import com.gtg.reportsms.entity.FormatoVersion;
import com.gtg.reportsms.repository.FormatoVersionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class FormatoReporteBuilder {

    private final FormatoVersionRepository formatoVersionRepository;

    public FormatoReporteDTO build(Formato formato) {

        // Buscar la última versión asociada al formato por ID
        Optional<FormatoVersion> ultimaVersionOpt =
                formatoVersionRepository.findTopByFormatoIdOrderByIdDesc(formato.getId());

        FormatoVersion ultimaVersion = ultimaVersionOpt.orElse(null);

        return FormatoReporteDTO.builder()
                .id(formato.getId())
                .titulo(formato.getTitulo())
                .modalidad(formato.getModalidad())
                .estado(formato.getEstado())
                .fechaPresentacion(formato.getFechaPresentacion())
                // --- Datos del docente ---
                .idDocente(formato.getDocente().getId())
                .docenteNombre(formato.getDocente().getNombres() + " " + formato.getDocente().getApellidos())
                .docenteCorreo(formato.getDocente().getCorreo())
                // --- Datos de los estudiantes ---
                .idEstudiante1(formato.getEstudiante1().getId())
                .estudiante1Nombre(formato.getEstudiante1().getNombres() + " " + formato.getEstudiante1().getApellidos())
                .estudiante1Correo(formato.getEstudiante1().getCorreo())
                .idEstudiante2(formato.getEstudiante2() != null
                        ? formato.getEstudiante2().getId()
                        : null)
                .estudiante2Nombre(formato.getEstudiante2() != null
                        ? formato.getEstudiante2().getNombres() + " " + formato.getEstudiante2().getApellidos()
                        : null)
                .estudiante2Correo(formato.getEstudiante2() != null
                        ? formato.getEstudiante2().getCorreo()
                        : null)
                // --- Datos de la última versión ---
                .version(ultimaVersion != null ? ultimaVersion.getVersion() : null)
                .objetivosGenerales(ultimaVersion != null ? ultimaVersion.getObjetivosGenerales() : null)
                .objetivosEspecificos(ultimaVersion != null ? ultimaVersion.getObjetivosEspecificos() : null)
                .observacionesEstudiante(ultimaVersion != null ? ultimaVersion.getObservacionesEstudiante() : null)
                .archivoFormatoPath(ultimaVersion != null ? ultimaVersion.getArchivoFormatoPath() : null)
                .cartaAceptacion(ultimaVersion != null ? ultimaVersion.getCartaAceptacion() : null)
                .fechaSubida(ultimaVersion != null ? ultimaVersion.getFechaSubida() : null)
                .build();
    }
}
