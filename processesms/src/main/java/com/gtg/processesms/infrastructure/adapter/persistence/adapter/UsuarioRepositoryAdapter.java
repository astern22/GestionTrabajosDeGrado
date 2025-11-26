package com.gtg.processesms.infrastructure.adapter.persistence.adapter;

import com.gtg.processesms.domain.model.enums.Rol;
import com.gtg.processesms.domain.port.out.UsuarioRepositoryPort;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.Usuario;
import com.gtg.processesms.infrastructure.adapter.persistence.jpa.UsuarioJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UsuarioRepositoryAdapter implements UsuarioRepositoryPort {
    private final UsuarioJpaRepository usuarioJpaRepository;

    @Override
    public Optional<Usuario> findById(UUID id) {
        return usuarioJpaRepository.findById(id);
    }

    @Override
    public Optional<Usuario> findByCorreo(String correo) {
        return usuarioJpaRepository.findByCorreo(correo);
    }

    @Override
    public List<String> findCorreosByRol(Rol rol) {
        return usuarioJpaRepository.findCorreosByRol(rol);
    }

    @Override
    public List<Usuario> findAll() {return usuarioJpaRepository.findAll();}

    @Override
    public List<Usuario> findAllById(List<UUID> ids){return usuarioJpaRepository.findAllById(ids);}
}
