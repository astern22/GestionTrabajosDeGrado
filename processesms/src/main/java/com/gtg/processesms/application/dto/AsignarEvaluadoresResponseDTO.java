package com.gtg.processesms.application.dto;

import lombok.*;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AsignarEvaluadoresResponseDTO {
    private UUID anteproyectoId;
    private UUID jefeDepartamentoId;
    private List<UUID> evaluadoresIds;
}
