package com.gtg.service;

import com.gtg.entities.Usuario;
import com.gtg.repository.IUsuarioRepository;
import com.gtg.repository.UsuarioRepository;
import com.gtg.utilities.SessionManager;

import java.util.Optional;

public class UsuarioService {

    private final IUsuarioRepository usuarioRepository;

    public UsuarioService() {
        this.usuarioRepository = new UsuarioRepository();
    }

    public boolean login(String correo, String contrasenia) {
        Optional<Usuario> usuario = usuarioRepository.login(correo, contrasenia);

        usuario.ifPresent(u -> {
            SessionManager.getInstance().setUsuarioActual(u);
            SessionManager.getInstance().setTokenActual(u.getToken()); // OPCIONAL
        });

        return usuario.isPresent();
    }


    public boolean registrar(Usuario nuevoUsuario) {
        Optional<Usuario> usuario = usuarioRepository.registrar(nuevoUsuario);
        usuario.ifPresent(SessionManager.getInstance()::setUsuarioActual);
        return usuario.isPresent();
    }

    public void cerrarSesion() {
        SessionManager.getInstance().cerrarSesion();
    }

    public Usuario obtenerUsuarioActual() {
        return SessionManager.getInstance().getUsuarioActual();
    }
}
