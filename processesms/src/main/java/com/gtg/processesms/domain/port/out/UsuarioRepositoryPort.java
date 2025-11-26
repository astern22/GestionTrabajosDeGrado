package com.gtg.processesms.domain.port.out;

import com.gtg.processesms.domain.model.enums.Rol;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.Usuario;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UsuarioRepositoryPort {
    Optional<Usuario> findById(UUID id);
    Optional<Usuario> findByCorreo(String correo);
    List<String> findCorreosByRol(Rol rol);
    List<Usuario> findAll();
    List<Usuario> findAllById(List<UUID> ids);
}
