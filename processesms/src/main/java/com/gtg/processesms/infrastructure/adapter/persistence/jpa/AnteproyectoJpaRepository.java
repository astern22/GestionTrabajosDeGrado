package com.gtg.processesms.infrastructure.adapter.persistence.jpa;

import com.gtg.processesms.infrastructure.adapter.persistence.entity.Anteproyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AnteproyectoJpaRepository extends JpaRepository<Anteproyecto, UUID> {
    boolean existsByFormatoId(UUID formatoId);
}
