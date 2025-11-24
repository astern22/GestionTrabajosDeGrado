package com.gtg.processesms.application.dto;

import com.gtg.processesms.domain.model.enums.DecisionCoordinador;
import com.gtg.processesms.domain.model.enums.Modalidad;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FormatoResponseDTO {
    private UUID id;
    private UUID formatoId;
    private int version;
    private String titulo;
    private Modalidad modalidad;
    private String director;
    private String coDirector;
    private String fechaPresentacion;
    private String archivoFormatoPath;
    private String cartaAceptacion;
    private DecisionCoordinador estadoLocal;
    private UUID enviadoPorId;
    private String fechaSubida;
}
