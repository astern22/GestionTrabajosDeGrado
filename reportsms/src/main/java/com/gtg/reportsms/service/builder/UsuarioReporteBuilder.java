package com.gtg.reportsms.service.builder;

import com.gtg.reportsms.dto.UsuarioReporteDTO;
import com.gtg.reportsms.entity.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UsuarioReporteBuilder {
    public UsuarioReporteDTO build(Usuario usuario) {
        if (usuario == null) return null;

        return UsuarioReporteDTO.builder()
                .id(usuario.getId())
                .nombres(usuario.getNombres())
                .apellidos(usuario.getApellidos())
                .celular(usuario.getCelular())
                .programa(usuario.getPrograma())
                .rol(usuario.getRol())
                .correo(usuario.getCorreo())
                .build();
    }
}
