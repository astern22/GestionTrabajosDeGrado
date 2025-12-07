package com.gtg.adapters;

import com.gtg.entities.FormatoResumen;
import com.gtg.entities.Usuario;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class ResponseAdapter {

    // Convierte una respuesta JSON en un objeto Usuario
    public static Usuario parseUsuario(String responseBody) {
        if (responseBody == null || responseBody.isBlank() || !responseBody.trim().startsWith("{")) {
            System.out.println(" Respuesta no JSON: " + responseBody);
            return null;
        }

        try {
            JSONObject json = new JSONObject(responseBody);
            Usuario usuario = new Usuario();
            usuario.setId(json.optLong("id"));
            usuario.setNombres(json.optString("nombres"));
            usuario.setApellidos(json.optString("apellidos"));
            usuario.setCelular(json.optString("celular"));
            usuario.setPrograma(json.optString("programa"));
            usuario.setRol(json.optString("rol"));
            usuario.setCorreo(json.optString("correo"));
            usuario.setContrasenia(json.optString("contrasenia"));
            return usuario;
        } catch (Exception e) {
            System.err.println(" Error al adaptar respuesta a Usuario: " + e.getMessage());
            return null;
        }
    }

    //  Convierte texto plano o JSON simple en mensaje legible
    public static String parseMensaje(String responseBody) {
        if (responseBody == null || responseBody.isBlank()) return "Sin respuesta del servidor";

        if (responseBody.trim().startsWith("{")) {
            try {
                JSONObject json = new JSONObject(responseBody);
                return json.optString("message", responseBody);
            } catch (Exception e) {
                return responseBody;
            }
        } else {
            return responseBody;
        }
    }

    //  Método específico para login
    public static Usuario parseLoginResponse(String responseBody) {
        if (responseBody == null || responseBody.isBlank()) return null;

        if (responseBody.trim().startsWith("{")) {
            return parseUsuario(responseBody);
        } else {
            System.out.println("⚠️ Respuesta no JSON en login: " + responseBody);
            return null;
        }
    }
    /**
     * Convierte la respuesta del endpoint /reportes/formatos a una lista de FormatoResumen
     */
//    public static List<FormatoResumen> parseFormatos(String responseBody) {
//
//    }
}
