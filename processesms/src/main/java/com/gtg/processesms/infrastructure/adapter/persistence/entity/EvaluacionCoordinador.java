package com.gtg.processesms.infrastructure.adapter.persistence.entity;

import com.gtg.processesms.domain.model.enums.DecisionCoordinador;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "evaluacion_coordinador", schema = "gtg")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EvaluacionCoordinador {
    @Id
    @GeneratedValue
    @JdbcTypeCode(SqlTypes.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    // Relación con el Formato principal
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "formato_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_evaluacion_formato"))
    private Formato formato;

    // Relación con la versión del formato (puede ser nula)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "formato_version_id",
            foreignKey = @ForeignKey(name = "fk_evaluacion_formato_version"))
    private FormatoVersion formatoVersion;

    // Coordinador que hace la evaluación
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "coordinador_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_evaluacion_coordinador_usuario"))
    private Usuario coordinador;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DecisionCoordinador decision;

    @Column(columnDefinition = "TEXT")
    private String comentarios;

    @Column(name = "fecha_evaluacion", columnDefinition = "TIMESTAMPTZ DEFAULT now()")
    private OffsetDateTime fechaEvaluacion = OffsetDateTime.now();
}
