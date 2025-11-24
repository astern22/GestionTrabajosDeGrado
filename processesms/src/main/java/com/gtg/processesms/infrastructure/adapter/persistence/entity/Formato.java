package com.gtg.processesms.infrastructure.adapter.persistence.entity;

import com.gtg.processesms.domain.model.enums.DecisionCoordinador;
import com.gtg.processesms.domain.model.enums.Modalidad;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "formato", schema = "gtg")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Formato {
    @Id
    @GeneratedValue
    @JdbcTypeCode(SqlTypes.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    // Relación con estudiantes
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estudiante_id1", nullable = false,
            foreignKey = @ForeignKey(name = "fk_formato_estudiante1"))
    private Usuario estudiante1;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estudiante_id2",
            foreignKey = @ForeignKey(name = "fk_formato_estudiante2"))
    private Usuario estudiante2;

    // Relación con docente
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "docente_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_formato_docente"))
    private Usuario docente;

    // Datos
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

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DecisionCoordinador estado = DecisionCoordinador.En_Revision;

    @Column(nullable = false)
    private int intentos;

    @Column(name = "max_intentos", nullable = false)
    private int maxIntentos = 3;

    @Column(name = "created_at", columnDefinition = "TIMESTAMPTZ DEFAULT now()")
    private OffsetDateTime createdAt = OffsetDateTime.now();

    @Column(name = "updated_at", columnDefinition = "TIMESTAMPTZ DEFAULT now()")
    private OffsetDateTime updatedAt = OffsetDateTime.now();

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = OffsetDateTime.now();
    }

    @Transient
    public List<String> getEstudiantesEmails() {
        List<String> emails = new ArrayList<>();
        if (this.getEstudiante1() != null && this.getEstudiante1().getCorreo() != null)
            emails.add(this.getEstudiante1().getCorreo());
        if (this.getEstudiante2() != null && this.getEstudiante2().getCorreo() != null)
            emails.add(this.getEstudiante2().getCorreo());
        return emails;
    }
}
