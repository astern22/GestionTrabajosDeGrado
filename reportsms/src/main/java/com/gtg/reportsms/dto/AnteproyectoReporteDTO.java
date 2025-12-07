package com.gtg.reportsms.dto;

import com.gtg.reportsms.entity.enums.EstadoAnteproyecto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnteproyectoReporteDTO {
    private UUID id;
    private UUID idFormato;
    private String formatoTitulo;
    private String archivoPath;
    private OffsetDateTime fechaSubida;
    private EstadoAnteproyecto estado;

    private UUID idDocente;
    private String docenteNombre;
    private String docenteCorreo;

    private UUID idEstudiante1;
    private String estudiante1Nombre;
    private String estudiante1Correo;
    private UUID idEstudiante2;
    private String estudiante2Nombre;
    private String estudiante2Correo;
}
