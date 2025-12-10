package com.gtg.repository;

import com.gtg.adapters.ResponseAdapter;
import com.gtg.entities.Usuario;
import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Optional;
import java.util.UUID;

public class UsuarioRepository implements IUsuarioRepository {

    private static final String BASE_URL = "http://localhost:8081/api/access";
    private final HttpClient httpClient = HttpClient.newHttpClient();

    @Override
    public Optional<Usuario> login(String correo, String contrasenia) {
        try {
            System.out.println("Hilo actual: " + Thread.currentThread().getName());

            // ============================================================
            // 1. Solicitar token
            // ============================================================
            JSONObject jsonLogin = new JSONObject();
            jsonLogin.put("correo", correo);
            jsonLogin.put("contrasenia", contrasenia);

            HttpRequest requestToken = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/token"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonLogin.toString()))
                    .build();

            HttpResponse<String> responseToken = httpClient.send(requestToken, HttpResponse.BodyHandlers.ofString());

            if (responseToken.statusCode() != 200) {
                System.err.println("Error al obtener token: " + responseToken.body());
                return Optional.empty();
            }

            JSONObject tokenJson = new JSONObject(responseToken.body());
            String token = tokenJson.getString("access_token");

            System.out.println("TOKEN DE SESIÓN = " + token);


            // ============================================================
            // 2. Obtener información del usuario DESDE ACCESS
            // ============================================================

            // ⚠️ Ya NO enviamos JSON — solo el token.
            HttpRequest requestInfo = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/user_info"))
                    .header("Authorization", "Bearer " + token)
                    .POST(HttpRequest.BodyPublishers.noBody())     // <--- CAMBIO IMPORTANTE
                    .build();

            // -------- LOG COMPLETO DEL REQUEST --------
            System.out.println("\n🔍 DEBUG REQUEST /user_info");
            System.out.println("URL: " + requestInfo.uri());
            System.out.println("Método: POST");
            System.out.println("Headers enviados:");
            requestInfo.headers().map().forEach((k, v) -> System.out.println("  " + k + ": " + v));
            System.out.println("Body enviado: (sin body)");
            System.out.println("=========================================\n");


            HttpResponse<String> responseInfo = httpClient.send(requestInfo, HttpResponse.BodyHandlers.ofString());

            // -------- DEBUG COMPLETO DEL RESPONSE --------
            System.out.println("⚠️ Respuesta completa de /user_info:");
            System.out.println("Código HTTP: " + responseInfo.statusCode());
            System.out.println("Body: " + responseInfo.body());
            System.out.println("----------------------------------------\n");


            if (responseInfo.statusCode() != 200) {
                System.err.println("❌ Error al obtener información del usuario: " + responseInfo.body());
                return Optional.empty();
            }

            // ============================================================
            // 3. Construir objeto Usuario con el UUID REAL
            // ============================================================
            JSONObject userJson = new JSONObject(responseInfo.body());

            Usuario usuario = new Usuario();
            usuario.setId(UUID.fromString(userJson.getString("id")));
            usuario.setNombres(userJson.getString("nombres"));
            usuario.setApellidos(userJson.getString("apellidos"));
            usuario.setCorreo(userJson.getString("correo"));
            usuario.setRol(userJson.getString("rol"));
            usuario.setPrograma(userJson.getString("programa"));
            usuario.setToken(token);  // opcionalmente guardar token

            return Optional.of(usuario);

        } catch (Exception e) {
            System.err.println("Error en login: " + e.getMessage());
            return Optional.empty();
        }
    }


    @Override
    public Optional<Usuario> registrar(Usuario usuario) {
        try {
            JSONObject json = new JSONObject();
            json.put("nombres", usuario.getNombres());
            json.put("apellidos", usuario.getApellidos());
            json.put("celular", usuario.getCelular());
            json.put("programa", usuario.getPrograma());
            json.put("rol", usuario.getRol());
            json.put("correo", usuario.getCorreo());
            json.put("contrasenia", usuario.getContrasenia());

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/register"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json.toString()))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            String body = response.body();

            if (response.statusCode() == 200 || response.statusCode() == 201) {
                Usuario nuevo = ResponseAdapter.parseUsuario(body);

                if (nuevo != null) {
                    return Optional.of(nuevo);
                } else {
                    System.out.println("Servidor respondió: " + ResponseAdapter.parseMensaje(body));
                    return Optional.of(usuario);
                }
            } else {
                System.err.println("Error al registrar: código " + response.statusCode());
                System.err.println("Respuesta: " + ResponseAdapter.parseMensaje(body));
                return Optional.empty();
            }

        } catch (IOException | InterruptedException e) {
            System.err.println("Error al registrar usuario: " + e.getMessage());
            return Optional.empty();
        }
    }
}
