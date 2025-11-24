package com.gtg.processesms.infrastructure.adapter.persistence.jpa;

import com.gtg.processesms.domain.model.enums.Rol;
import com.gtg.processesms.infrastructure.adapter.persistence.entity.Usuario;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UsuarioJpaRepository extends JpaRepository<Usuario, UUID> {
    Optional<Usuario> findByCorreo(String correo);

    @Query("SELECT u.correo FROM Usuario u WHERE u.rol = :rol")
    List<String> findCorreosByRol(@Param("rol") Rol rol);
}
