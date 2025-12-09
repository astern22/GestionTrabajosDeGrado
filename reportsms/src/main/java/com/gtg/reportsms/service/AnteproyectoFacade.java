package com.gtg.reportsms.service;

import com.gtg.reportsms.dto.AnteproyectoReporteDTO;
import com.gtg.reportsms.entity.Anteproyecto;
import com.gtg.reportsms.entity.Usuario;
import com.gtg.reportsms.entity.enums.EstadoAnteproyecto;
import com.gtg.reportsms.entity.enums.Programa;
import com.gtg.reportsms.repository.AnteproyectoRepository;
import com.gtg.reportsms.repository.UsuarioRepository;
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
    private final UsuarioRepository usuarioRepository;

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
    public List<AnteproyectoReporteDTO> obtenerEnRevisionPorJefe(UUID jefeId) {
        Usuario jefe = usuarioRepository.findById(jefeId)
                .orElseThrow(() -> new RuntimeException("Jefe no encontrado"));

        System.out.println("Jefe programa = " + jefe.getPrograma());

        // TEMPORAL: mostrar anteproyectos en revision
        repository.findByEstado(EstadoAnteproyecto.En_Revision)
                .forEach(a -> {
                    System.out.println("AP EN REVISION -> " +
                            a.getId() + " estudiante1: " + a.getFormato().getEstudiante1().getPrograma());
                });

        List<Anteproyecto> lista = repository.findEnRevisionPorPrograma(
                EstadoAnteproyecto.En_Revision,
                jefe.getPrograma()
        );

        System.out.println("Encontrados filtrados: " + lista.size());

        return lista.stream()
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

    @Transactional(readOnly = true)
    public List<AnteproyectoReporteDTO> obtenerPorProgramaDeJefe(UUID jefeId) {
        Usuario jefe = usuarioRepository.findById(jefeId)
                .orElseThrow(() -> new RuntimeException("Jefe no encontrado"));

        Programa programa = jefe.getPrograma();
        List<Anteproyecto> lista = repository.findByProgramaJefe(programa);

        return lista.stream()
                .map(builder::build)
                .toList();
    }
}
