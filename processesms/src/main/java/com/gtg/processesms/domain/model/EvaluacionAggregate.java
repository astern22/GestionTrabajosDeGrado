package com.gtg.processesms.domain.model;

import com.gtg.processesms.domain.model.enums.DecisionCoordinador;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EvaluacionAggregate {
    private UUID id;
    private UUID formatoId;
    private UUID formatoVersionId;
    private UUID coordinadorId;
    private DecisionCoordinador decision;
    private String comentarios;
    private OffsetDateTime fechaEvaluacion;
}
