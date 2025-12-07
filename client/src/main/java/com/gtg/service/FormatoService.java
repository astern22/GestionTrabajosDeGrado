package com.gtg.service;

import com.gtg.repository.FormatoRepository;
import com.gtg.repository.IFormatoRepository;
import com.gtg.utilities.SessionManager;
import org.json.JSONObject;
import com.gtg.entities.FormatoResumen;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Optional;

public class FormatoService {
    SessionManager user = SessionManager.getInstance();
    private final IFormatoRepository formatoRepository;

    public FormatoService() {
        this.formatoRepository = new FormatoRepository(); //
    }

    public Optional<String> enviarFormato(
            String titulo,
            String modalidad,
            String director,
            String coDirector,
            String estudianteCorreo1,
            String estudianteCorreo2,
            String fecha,
            String archivoFormatoPath,
            String cartaAceptacionPath,
            String objetivoGeneral,
            String objetivosEspecificos
    ) {

        try {
            JSONObject json = new JSONObject();
            json.put("formatoId", JSONObject.NULL);
            json.put("estudianteCorreo1", estudianteCorreo1);
            json.put("estudianteCorreo2", estudianteCorreo2);
            json.put("docenteId", user.getUsuarioActual().getId());
            json.put("enviadoPorId", user.getUsuarioActual().getId());

            json.put("titulo", titulo);
            json.put("modalidad", modalidad.replace(" ", "_"));
            json.put("director", director);
            json.put("coDirector", coDirector);
            json.put("fechaPresentacion", fecha);

            // Enviar los valores reales
            json.put("objetivosGenerales",
                    (objetivoGeneral != null && !objetivoGeneral.isBlank())
                            ? objetivoGeneral
                            : "Por definir");

            json.put("objetivosEspecificos",
                    (objetivosEspecificos != null && !objetivosEspecificos.isBlank())
                            ? objetivosEspecificos
                            : "Por definir");

            json.put("archivoFormatoPath", archivoFormatoPath);
            json.put("cartaAceptacionPath", cartaAceptacionPath);

            // DEPURACIÓN — Mostrar JSON enviado
            System.out.println("\n=========================");
            System.out.println("JSON que se enviará al backend:");
            System.out.println(json.toString(4));
            System.out.println("=========================\n");

            // Enviar solicitud HTTP
            var resultado = formatoRepository.enviarFormato(json);

            // Depurar respuesta
            resultado.ifPresent(r -> {
                System.out.println("Respuesta recibida del backend:");
                System.out.println(r);
            });

            return resultado;

        } catch (Exception e) {
            e.printStackTrace();
            return Optional.of("Error al construir el formato: " + e.getMessage());
        }
    }
    public Optional<String> actualizarFormato(FormatoResumen formato) {
        try {
            JSONObject json = new JSONObject();
            json.put("id", formato.getId());
            json.put("titulo", formato.getTitulo());
            json.put("objetivosGenerales", formato.getObjetivosGenerales());
            json.put("objetivosEspecificos", formato.getObjetivosEspecificos());
            json.put("archivoFormatoPath", formato.getArchivoFormatoPath());

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8081/formatos/" + formato.getId()))
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(json.toString()))
                    .build();

            HttpResponse<String> response = HttpClient.newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                return Optional.of("Formato actualizado correctamente");
            } else {
                return Optional.of("Error al actualizar formato. Código: " + response.statusCode());
            }

        } catch (Exception e) {
            e.printStackTrace();
            return Optional.of("Error al enviar la actualización: " + e.getMessage());
        }
    }


}
