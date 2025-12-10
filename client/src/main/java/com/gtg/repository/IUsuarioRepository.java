package com.gtg.repository;

import com.gtg.entities.Usuario;
import java.util.Optional;

public interface IUsuarioRepository {
    Optional<Usuario> login(String correo, String contrasenia);
    Optional<Usuario> registrar(Usuario usuario);
}
