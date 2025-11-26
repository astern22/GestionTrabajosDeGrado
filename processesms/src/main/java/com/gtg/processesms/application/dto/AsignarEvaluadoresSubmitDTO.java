package com.gtg.processesms.application.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AsignarEvaluadoresSubmitDTO {
    @NotNull(message = "anteproyectoId es obligatorio")
    private UUID anteproyectoId;

    @NotEmpty(message = "Se deben proporcionar los ids de los evaluadores")
    private List<UUID> evaluadoresIds;

    @NotNull(message = "jefeDepartamentoId es obligatorio")
    private UUID jefeDepartamentoId;
}
