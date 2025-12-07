package com.gtg.reportsms.service;

import com.gtg.reportsms.dto.AnteproyectoReporteDTO;
import com.gtg.reportsms.repository.AnteproyectoRepository;
import com.gtg.reportsms.service.builder.AnteproyectoReporteBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AnteproyectoFacade {
    private final AnteproyectoRepository repository;
    private final AnteproyectoReporteBuilder builder;

    @Transactional(readOnly = true)
    public List<AnteproyectoReporteDTO> obtenerTodos() {
        return repository.findAll().stream()
                .map(builder::build)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<AnteproyectoReporteDTO> obtenerPorUsuario(UUID usuarioId) {
        return repository.findByUsuarioId(usuarioId).stream()
                .map(builder::build)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<AnteproyectoReporteDTO> obtenerEnRevision() {
        return repository.findByEstado(com.gtg.reportsms.entity.enums.EstadoAnteproyecto.En_Revision)
                .stream()
                .map(builder::build)
                .toList();
    }
}
