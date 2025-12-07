package com.gtg.repository;

import org.json.JSONObject;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Optional;

public class FormatoRepository implements IFormatoRepository {

    private static final String BASE_URL = "http://localhost:8081/processes/formato";
    private final HttpClient httpClient;

    public FormatoRepository() {
        this.httpClient = HttpClient.newHttpClient();
    }

    @Override
    public Optional<String> enviarFormato(JSONObject formatoJson) {
        try {
            // 🧩 DEPURACIÓN — Mostrar objetivos actuales guardados en el Singleton
            System.out.println("\n=========================");
            System.out.println("🧠 ESTADO ACTUAL DE FormatoDataManager:");
            System.out.println("Objetivo general: " + com.gtg.utilities.FormatoDataManager.getInstance().getObjetivoGeneral());
            System.out.println("Objetivos específicos: " + com.gtg.utilities.FormatoDataManager.getInstance().getObjetivosEspecificos());
            System.out.println("=========================\n");

            // 🧩 DEPURACIÓN — Ver JSON que se enviará
            System.out.println("📦 JSON que se enviará al backend:");
            System.out.println(formatoJson.toString(4)); // Muestra el JSON con formato legible
            System.out.println("=========================\n");

            // 🚀 Enviar solicitud HTTP
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/submit"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(formatoJson.toString()))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            // 🧠 DEPURACIÓN — Mostrar respuesta del servidor
            System.out.println("📩 Código de respuesta: " + response.statusCode());
            System.out.println("📩 Cuerpo de respuesta:");
            System.out.println(response.body());
            System.out.println("=========================\n");

            // ✅ Resultado del envío
            if (response.statusCode() == 200 || response.statusCode() == 201) {
                // 🧹 Limpieza automática del Singleton tras envío exitoso
                com.gtg.utilities.FormatoDataManager.getInstance().limpiar();
                System.out.println("🧼 FormatoDataManager limpiado tras envío exitoso.");
                return Optional.of("✅ Formato enviado correctamente.");
            } else {
                return Optional.of("⚠️ Error " + response.statusCode() + ": " + response.body());
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return Optional.of("❌ Error de conexión: " + e.getMessage());
        }
    }
}
