package com.gtg.processesms.infrastructure.adapter.persistence.entity;

import com.gtg.processesms.domain.model.enums.EstadoAnteproyecto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "anteproyecto", schema = "gtg")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Anteproyecto {
    @Id
    @GeneratedValue
    @JdbcTypeCode(SqlTypes.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "formato_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_anteproyecto_formato"))
    private Formato formato;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "docente_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_anteproyecto_docente"))
    private Usuario docente;

    @Column(name = "archivo_path", nullable = false)
    private String archivoPath;

    @Column(name = "fecha_subida", columnDefinition = "TIMESTAMPTZ DEFAULT now()")
    private OffsetDateTime fechaSubida = OffsetDateTime.now();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoAnteproyecto estado = EstadoAnteproyecto.En_Revision;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "anteproyecto_evaluadores",
            schema = "gtg",
            joinColumns = @JoinColumn(name = "anteproyecto_id", foreignKey = @ForeignKey(name = "fk_anteproyecto_eval_anteproyecto")),
            inverseJoinColumns = @JoinColumn(name = "evaluador_id", foreignKey = @ForeignKey(name = "fk_anteproyecto_eval_usuario"))
    )
    private List<Usuario> evaluadores = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "jefe_departamento_id",
            foreignKey = @ForeignKey(name = "fk_anteproyecto_jefe_departamento"))
    private Usuario jefeDepartamento;

    @PrePersist
    protected void onCreate() {
        if (this.fechaSubida == null) {
            this.fechaSubida = OffsetDateTime.now();
        }
    }
}
