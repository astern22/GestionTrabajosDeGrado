package com.gtg.reportsms.repository;

import com.gtg.reportsms.entity.Anteproyecto;
import com.gtg.reportsms.entity.enums.EstadoAnteproyecto;
import com.gtg.reportsms.entity.enums.Programa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface AnteproyectoRepository extends JpaRepository<Anteproyecto, UUID> {
    @Query("SELECT a FROM Anteproyecto a " +
            "WHERE a.docente.id = :usuarioId " +
            "OR a.formato.estudiante1.id = :usuarioId " +
            "OR a.formato.estudiante2.id = :usuarioId")
    List<Anteproyecto> findByUsuarioId(@Param("usuarioId") UUID usuarioId);

    List<Anteproyecto> findByEstado(EstadoAnteproyecto estado);

    @Query("""
                SELECT a
                FROM Anteproyecto a
                WHERE a.estado = :estado
                AND (
                    a.formato.estudiante1.programa = :programa
                )
            """)
    List<Anteproyecto> findEnRevisionPorPrograma(
            @Param("estado") EstadoAnteproyecto estado,
            @Param("programa") Programa programa
    );

    @Query("""
                SELECT a
                FROM Anteproyecto a
                WHERE 
                    a.formato.estudiante1.programa = :programa
            """)
    List<Anteproyecto> findByProgramaJefe(@Param("programa") Programa programa);
}
