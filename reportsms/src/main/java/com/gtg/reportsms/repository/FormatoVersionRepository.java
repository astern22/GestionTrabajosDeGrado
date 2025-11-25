package com.gtg.reportsms.repository;

import com.gtg.reportsms.entity.FormatoVersion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface FormatoVersionRepository extends JpaRepository<FormatoVersion, UUID> {
    Optional<FormatoVersion> findTopByFormatoIdOrderByIdDesc(UUID formatoId);
}
