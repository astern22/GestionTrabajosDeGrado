package com.gtg.reportsms.dto;

import com.gtg.reportsms.entity.enums.DecisionCoordinador;
import com.gtg.reportsms.entity.enums.Modalidad;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FormatoReporteDTO {
    private UUID id;
    private String titulo;
    private Modalidad modalidad;
    private DecisionCoordinador estado;
    private LocalDate fechaPresentacion;

    private UUID idDocente;
    private String docenteNombre;
    private String docenteCorreo;

    private UUID idEstudiante1;
    private String estudiante1Nombre;
    private String estudiante1Correo;
    private UUID idEstudiante2;
    private String estudiante2Nombre;
    private String estudiante2Correo;

    private Integer version;
    private String objetivosGenerales;
    private String objetivosEspecificos;
    private String observacionesEstudiante;
    private String archivoFormatoPath;
    private String cartaAceptacion;
    private OffsetDateTime fechaSubida;
}
