package com.gtg.processesms.application.dto;

import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EvaluacionResponseDTO {
    private UUID id;
    private UUID formatoId;
    private UUID formatoVersionId;
    private UUID coordinadorId;
    private String decision;
    private String comentarios;
    private String fechaEvaluacion;
}
