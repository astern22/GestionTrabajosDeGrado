package com.gtg.processesms.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@ AllArgsConstructor
@Builder
public class AnteproyectoSubmitDTO {
    @NotNull(message = "formatoId es obligatorio")
    private UUID formatoId;

    @NotNull(message = "docenteId es obligatorio")
    private UUID docenteId;

    @NotBlank(message = "archivoPath es obligatorio")
    private String archivoPath;
}
