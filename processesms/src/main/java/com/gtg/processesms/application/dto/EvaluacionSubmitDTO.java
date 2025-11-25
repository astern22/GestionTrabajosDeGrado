package com.gtg.processesms.application.dto;

import com.gtg.processesms.domain.model.enums.DecisionCoordinador;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EvaluacionSubmitDTO {
    @NotNull(message = "formatoId es obligatorio")
    private UUID formatoId;

    @NotNull(message = "coordinadorId es obligatorio")
    private UUID coordinadorId;

    @NotNull(message = "decision es obligatoria")
    private DecisionCoordinador decision;

    private String comentarios;
}
