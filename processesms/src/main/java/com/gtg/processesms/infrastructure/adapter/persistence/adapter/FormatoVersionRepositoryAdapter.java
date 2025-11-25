package com.gtg.processesms.infrastructure.adapter.persistence.adapter;

import com.gtg.processesms.domain.model.enums.DecisionCoordinador;
import com.gtg.processesms.domain.port.out.FormatoVersionRepositoryPort;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.FormatoVersion;
import com.gtg.processesms.infrastructure.adapter.persistence.jpa.FormatoVersionJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class FormatoVersionRepositoryAdapter implements FormatoVersionRepositoryPort {
    private final FormatoVersionJpaRepository formatoVersionJpaRepository;

    @Override
    public Optional<FormatoVersion> findTopByFormatoIdOrderByIdDesc(UUID formatoId) {
        return formatoVersionJpaRepository.findTopByFormatoIdOrderByVersionDesc(formatoId);
    }

    @Override
    public FormatoVersion save(FormatoVersion version) {
        return formatoVersionJpaRepository.save(version);
    }

    @Override
    public int countByFormatoId(UUID formatoId) {
        return formatoVersionJpaRepository.countByFormatoId(formatoId);
    }

    @Override
    @Transactional
    public void updateEstadoVersion(UUID versionId, DecisionCoordinador nuevoEstado) {

        FormatoVersion version = formatoVersionJpaRepository.findById(versionId)
                .orElseThrow(() -> new IllegalArgumentException("Versión no encontrada"));

        version.setEstadoLocal(nuevoEstado);
        version.setFechaSubida(OffsetDateTime.now());

        formatoVersionJpaRepository.save(version);
    }
}
