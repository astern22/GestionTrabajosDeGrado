package com.gtg.processesms.application.dto;

import lombok.*;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnteproyectoResponseDTO {
    private UUID id;
    private UUID formatoId;
    private UUID docenteId;
    private String archivoPath;
    private String estado;
    private String fechaSubida;
    private List<UUID> evaluadoresIds;
}
