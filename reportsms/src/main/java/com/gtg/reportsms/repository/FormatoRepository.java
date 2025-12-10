package com.gtg.reportsms.repository;

import com.gtg.reportsms.entity.Formato;
import com.gtg.reportsms.entity.enums.DecisionCoordinador;
import com.gtg.reportsms.entity.enums.EstadoAnteproyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface FormatoRepository extends JpaRepository<Formato, UUID> {

    List<Formato> findByEstudiante1Id(UUID estudianteId);

    List<Formato> findByEstudiante2Id(UUID estudianteId);

    List<Formato> findByDocenteId(UUID docenteId);

    @Query("SELECT f FROM Formato f " +
            "WHERE f.estado = 'Correcciones' ")
    List<Formato> findFormatosEnCorrecciones();

    @Query("SELECT f FROM Formato f " +
            "WHERE f.estado = 'En_Revision' ")
    List<Formato> findFormatosEnRevision();

    @Query("SELECT f FROM Formato f " +
            "WHERE f.estado = 'Aprobado' ")
    List<Formato> findFormatosAprobados();

    @Query("""
                SELECT f FROM Formato f
                JOIN Anteproyecto a ON a.formato = f
                WHERE f.estado = 'Aprobado'
                AND a.estado = "En_Revision"
            """)
    List<Formato> findFormatosAprobadosConAnteproyectoEnRevision();

    @Query("""
                SELECT f FROM Formato f
                LEFT JOIN Anteproyecto a ON a.formato = f
                WHERE a IS NULL AND f.estado = 'Aprobado'
            """)
    List<Formato> findFormatosAprobadosSinAnteproyecto();
}
