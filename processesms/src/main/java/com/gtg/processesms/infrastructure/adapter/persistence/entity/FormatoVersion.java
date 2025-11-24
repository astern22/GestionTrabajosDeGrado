package com.gtg.processesms.infrastructure.adapter.persistence.entity;

import com.gtg.processesms.domain.model.enums.DecisionCoordinador;
import com.gtg.processesms.domain.model.enums.Modalidad;
import jakarta.persistence.*;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "formato_version", schema = "gtg")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FormatoVersion {
    @Id
    @GeneratedValue
    @JdbcTypeCode(SqlTypes.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "formato_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_formato_version_formato"))
    private Formato formato;

    @Column(nullable = false)
    private int version;

    @Column(nullable = false)
    private String titulo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Modalidad modalidad;

    @Column(nullable = false)
    private String director;

    @Column(name = "co_director")
    private String coDirector;

    @Column(name = "fecha_presentacion")
    private LocalDate fechaPresentacion;

    @Column(name = "objetivos_generales", nullable = false, columnDefinition = "TEXT")
    private String objetivosGenerales;

    @Column(name = "objetivos_especificos", nullable = false, columnDefinition = "TEXT")
    private String objetivosEspecificos;

    @Column(name = "archivo_formato_path", nullable = false)
    private String archivoFormatoPath;

    @Column(name = "carta_aceptacion")
    private String cartaAceptacion;

    @Column(name = "observaciones_estudiante", columnDefinition = "TEXT")
    private String observacionesEstudiante;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_local", nullable = false)
    private DecisionCoordinador estadoLocal = DecisionCoordinador.En_Revision;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "enviado_por", nullable = false)
    private Usuario enviadoPor;

    @Column(name = "fecha_subida")
    private OffsetDateTime fechaSubida = OffsetDateTime.now();
}
