package com.gtg.processesms.domain.model;

import com.gtg.processesms.domain.model.enums.EstadoAnteproyecto;
import lombok.*;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AnteproyectoAggregate {
    private UUID id;
    private UUID formatoId;
    private UUID docenteId;
    private String archivoPath;
    private OffsetDateTime fechaSubida;
    private EstadoAnteproyecto estado;
    private List<UUID> evaluadoresIds;
    private UUID jefeDepartamentoId;

    public void asignarEvaluadores(List<UUID> evaluadores) {
        this.evaluadoresIds = evaluadores;
        this.estado = EstadoAnteproyecto.Asignado_Evaluadores;
        this.fechaSubida = OffsetDateTime.now();
    }
}
