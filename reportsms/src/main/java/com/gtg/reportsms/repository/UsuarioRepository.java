package com.gtg.reportsms.repository;

import com.gtg.reportsms.entity.Usuario;
import com.gtg.reportsms.entity.enums.Programa;
import com.gtg.reportsms.entity.enums.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, UUID> {
    List<Usuario> findByRolAndPrograma(Rol rol, Programa programa);
}
