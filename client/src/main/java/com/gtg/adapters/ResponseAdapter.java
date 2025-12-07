package com.gtg.adapters;

import com.gtg.entities.Usuario;
import org.json.JSONObject;

import java.util.UUID;

public class ResponseAdapter {

    // Convierte una respuesta JSON en un objeto Usuario
    public static Usuario parseUsuario(String responseBody) {

        if (responseBody == null || responseBody.isBlank() || !responseBody.trim().startsWith("{")) {
            System.out.println("⚠️ Respuesta no JSON: " + responseBody);
            return null;
        }

        try {
            JSONObject json = new JSONObject(responseBody);

            Usuario usuario = new Usuario();
            usuario.setId(UUID.fromString(json.optString("id")));                 // UUID
            usuario.setNombres(json.optString("nombres"));
            usuario.setApellidos(json.optString("apellidos"));
            usuario.setCorreo(json.optString("correo"));
            usuario.setRol(json.optString("rol"));
            usuario.setPrograma(json.optString("programa"));

            // Campos opcionales (podrían venir null)
            usuario.setCelular(json.optString("celular", null));
            usuario.setContrasenia(json.optString("contrasenia", null));

            return usuario;

        } catch (Exception e) {
            System.err.println("❌ Error al adaptar respuesta a Usuario: " + e.getMessage());
            return null;
        }
    }


    // Convierte texto plano o JSON simple en mensaje legible
    public static String parseMensaje(String responseBody) {
        if (responseBody == null || responseBody.isBlank()) return "Sin respuesta del servidor";

        if (responseBody.trim().startsWith("{")) {
            try {
                JSONObject json = new JSONObject(responseBody);
                return json.optString("message", responseBody);
            } catch (Exception e) {
                return responseBody;
            }
        }
        return responseBody;
    }


    // Método específico para login
    public static Usuario parseLoginResponse(String responseBody) {
        if (responseBody == null || responseBody.isBlank()) return null;

        if (responseBody.trim().startsWith("{")) {
            return parseUsuario(responseBody);
        } else {
            System.out.println("⚠️ Respuesta no JSON en login: " + responseBody);
            return null;
        }
    }
}
