package com.gtg.reportsms.service;

import com.gtg.reportsms.dto.UsuarioReporteDTO;
import com.gtg.reportsms.entity.Anteproyecto;
import com.gtg.reportsms.entity.Usuario;
import com.gtg.reportsms.entity.enums.Programa;
import com.gtg.reportsms.entity.enums.Rol;
import com.gtg.reportsms.repository.AnteproyectoRepository;
import com.gtg.reportsms.repository.UsuarioRepository;
import com.gtg.reportsms.service.builder.UsuarioReporteBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UsuarioFacade {
    private final UsuarioRepository usuarioRepository;
    private final UsuarioReporteBuilder builder;
    private final AnteproyectoRepository anteproyectoRepository;

    @Transactional(readOnly = true)
    public List<UsuarioReporteDTO> obtenerDocentesIngenieriaDeSistemasDTO() {
        List<Usuario> docentes = usuarioRepository.findByRolAndPrograma(Rol.Docente, Programa.IngenieriaDeSistemas);
        return docentes.stream()
                .map(builder::build)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<UsuarioReporteDTO> obtenerDocentesPorAnteproyecto(UUID anteproyectoId) {
        Anteproyecto a = anteproyectoRepository.findById(anteproyectoId)
                .orElseThrow(() -> new RuntimeException("Anteproyecto no encontrado"));

        Programa programa = a.getFormato().getEstudiante1().getPrograma();

        List<Usuario> docentes = usuarioRepository.findByRolAndPrograma(Rol.Docente, programa);

        return docentes.stream()
                .map(builder::build)
                .toList();
    }
}