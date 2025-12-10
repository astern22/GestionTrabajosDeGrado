package com.gtg.accessms.access.repository;

import com.gtg.accessms.access.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IAccessRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByCorreo(String email);

    boolean existsByCorreo(String email);
}
