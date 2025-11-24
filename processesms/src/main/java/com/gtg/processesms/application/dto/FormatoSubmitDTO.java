package com.gtg.processesms.application.dto;

import com.gtg.processesms.domain.model.enums.Modalidad;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FormatoSubmitDTO {
    private UUID formatoId; // null si es primera vez

    @NotBlank(message = "Correo estudiante 1 obligatorio")
    private String estudianteCorreo1;

    private String estudianteCorreo2;

    @NotNull(message = "ID del docente obligatorio")
    private UUID docenteId;

    @NotNull(message = "ID del usuario que envía obligatorio")
    private UUID enviadoPorId;

    @NotBlank(message = "Título obligatorio")
    @Size(max = 500)
    private String titulo;

    @NotNull(message = "Modalidad obligatoria")
    private Modalidad modalidad;

    @NotBlank(message = "Director obligatorio")
    @Size(max = 200)
    private String director;

    @Size(max = 200)
    private String coDirector;

    private LocalDate fechaPresentacion;

    @NotBlank(message = "Objetivos generales obligatorios")
    private String objetivosGenerales;

    @NotBlank(message = "Objetivos específicos obligatorios")
    private String objetivosEspecificos;

    @NotBlank(message = "Archivo formato obligatorio")
    private String archivoFormatoPath;

    private String cartaAceptacionPath;
}
