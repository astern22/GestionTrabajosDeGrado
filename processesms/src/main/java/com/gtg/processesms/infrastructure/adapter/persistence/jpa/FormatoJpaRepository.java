package com.gtg.processesms.infrastructure.adapter.persistence.jpa;

import com.gtg.processesms.domain.model.enums.DecisionCoordinador;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.Formato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.util.Optional;
import java.util.UUID;

@Repository
public interface FormatoJpaRepository extends JpaRepository<Formato, UUID> {
    Optional<Formato> findById(UUID id);
    @Query("SELECT CASE WHEN COUNT(f) > 0 THEN true ELSE false END " +
            "FROM Formato f " +
            "LEFT JOIN f.estudiante1 e1 " +
            "LEFT JOIN f.estudiante2 e2 " +
            "WHERE (e1.correo = :correo OR e2.correo = :correo) " +
            "AND f.estado = :estado")
    boolean existsFormatoEnRevisionByEstudianteCorreo(@Param("correo") String correo,
                                                      @Param("estado") DecisionCoordinador estado);
}
