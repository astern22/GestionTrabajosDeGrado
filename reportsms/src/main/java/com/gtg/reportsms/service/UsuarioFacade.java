package com.gtg.reportsms.service;

import com.gtg.reportsms.dto.UsuarioReporteDTO;
import com.gtg.reportsms.entity.Usuario;
import com.gtg.reportsms.entity.enums.Programa;
import com.gtg.reportsms.entity.enums.Rol;
import com.gtg.reportsms.repository.UsuarioRepository;
import com.gtg.reportsms.service.builder.UsuarioReporteBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioFacade {
    private final UsuarioRepository usuarioRepository;
    private final UsuarioReporteBuilder builder;

    @Transactional(readOnly = true)
    public List<UsuarioReporteDTO> obtenerDocentesIngenieriaDeSistemasDTO() {
        List<Usuario> docentes = usuarioRepository.findByRolAndPrograma(Rol.Docente, Programa.IngenieriaDeSistemas);
        return docentes.stream()
                .map(builder::build)
                .toList();
    }
}