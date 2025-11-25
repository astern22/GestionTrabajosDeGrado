package com.gtg.reportsms.repository;

import com.gtg.reportsms.entity.Formato;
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

    // Borrar
    @Query("SELECT f FROM Formato f " +
            "WHERE f.estado = 'Correcciones' " +
            "AND (f.estudiante1.id = :usuarioId OR f.estudiante2.id = :usuarioId OR f.docente.id = :usuarioId)")
    List<Formato> findFormatosEnCorreccionesPorUsuario(@Param("usuarioId") UUID usuarioId);

    @Query("SELECT f FROM Formato f " +
            "WHERE f.estado = 'En_Revision' " +
            "AND (f.estudiante1.id = :usuarioId OR f.estudiante2.id = :usuarioId OR f.docente.id = :usuarioId)")
    List<Formato> findFormatosEnRevisionPorUsuario(@Param("usuarioId") UUID usuarioId);
}
