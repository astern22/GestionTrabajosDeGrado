package com.gtg.utilities;

import com.gtg.entities.Usuario;
// Clase singleton para gestionar la sesión del usuario actual
public class SessionManager {
    private static SessionManager instance;
    private Usuario usuarioActual;
    private String tokenActual;



    private SessionManager() {}

    public static SessionManager getInstance() {
        if (instance == null) {
            instance = new SessionManager();
        }
        return instance;
    }
    public void setTokenActual(String token) {
        this.tokenActual = token;
    }

    public String getTokenActual() {
        return tokenActual;
    }
    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    public void setUsuarioActual(Usuario usuario) {
        this.usuarioActual = usuario;
    }

    public void cerrarSesion() {
        usuarioActual = null;
    }

    public boolean haySesionActiva() {
        return usuarioActual != null;
    }

    public void clearSession() {
        usuarioActual = null;
    }
}
