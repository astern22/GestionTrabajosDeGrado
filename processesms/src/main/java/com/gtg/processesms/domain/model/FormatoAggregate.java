package com.gtg.processesms.domain.model;

import com.gtg.processesms.domain.model.enums.DecisionCoordinador;
import com.gtg.processesms.domain.model.enums.Modalidad;
import lombok.*;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FormatoAggregate {
    private UUID formatoId;
    private UUID formatoVersionId;
    private UUID estudiante1Id;
    private UUID estudiante2Id;
    private UUID docenteId;
    private String titulo;
    private Modalidad modalidad;
    private String director;
    private String coDirector;
    private LocalDate fechaPresentacion;
    private DecisionCoordinador estado;
    private int intentos;
    private int maxIntentos;
    private String objetivosGenerales;
    private String objetivosEspecificos;
    private String archivoFormatoPath;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    public void marcarReenvio() {
        this.intentos = (this.intentos <= 0) ? 1 : this.intentos + 1;
        this.estado = DecisionCoordinador.En_Revision;
        this.updatedAt = OffsetDateTime.now();
    }
}
