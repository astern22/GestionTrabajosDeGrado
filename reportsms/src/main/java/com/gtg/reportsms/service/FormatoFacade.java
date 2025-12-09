package com.gtg.reportsms.service;

import com.gtg.reportsms.dto.FormatoReporteDTO;
import com.gtg.reportsms.entity.Formato;
import com.gtg.reportsms.entity.enums.DecisionCoordinador;
import com.gtg.reportsms.entity.enums.EstadoAnteproyecto;
import com.gtg.reportsms.repository.FormatoRepository;
import com.gtg.reportsms.service.builder.FormatoReporteBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FormatoFacade {
    private final FormatoRepository formatoRepository;
    private final FormatoReporteBuilder builder;

    @Transactional(readOnly = true)
    public List<FormatoReporteDTO> obtenerFormatosPorUsuario(UUID usuarioId) {
        List<Formato> formatos = formatoRepository.findByEstudiante1Id(usuarioId);
        formatos.addAll(formatoRepository.findByEstudiante2Id(usuarioId));
        formatos.addAll(formatoRepository.findByDocenteId(usuarioId));

        return formatos.stream()
                .map(builder::build)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<FormatoReporteDTO> obtenerTodosFormatos() {
        return formatoRepository.findAll()
                .stream()
                .map(builder::build)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<FormatoReporteDTO> obtenerFormatosEnCorrecciones() {
        return formatoRepository.findFormatosEnCorrecciones()
                .stream()
                .map(builder::build)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<FormatoReporteDTO> obtenerFormatosEnRevision() {
        return formatoRepository.findFormatosEnRevision()
                .stream()
                .map(builder::build)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<FormatoReporteDTO> obtenerFormatosAprobados() {
        return formatoRepository.findFormatosAprobados()
                .stream()
                .map(builder::build)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<FormatoReporteDTO> obtenerFormatosAprobadosSinEvaluadores() {
        return formatoRepository.findFormatosAprobadosConAnteproyectoEnRevision()
                .stream()
                .map(builder::build)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<FormatoReporteDTO> obtenerFormatosAprobadosSinAnteproyecto() {
        return formatoRepository.findFormatosAprobadosSinAnteproyecto()
                .stream()
                .map(builder::build)
                .toList();
    }
}