package com.gtg.service;

import com.gtg.repository.FormatoRepository;
import com.gtg.repository.IFormatoRepository;
import com.gtg.utilities.SessionManager;
import org.json.JSONObject;
import com.gtg.entities.FormatoResumen;

import java.util.Optional;
import java.util.UUID;

public class FormatoService {

    SessionManager user = SessionManager.getInstance();
    private final IFormatoRepository formatoRepository;

    public FormatoService() {
        this.formatoRepository = new FormatoRepository();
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

            // VALIDACIÓN UUID
            UUID docenteUUID = UUID.fromString(String.valueOf(user.getUsuarioActual().getId()));
            UUID enviadoUUID = UUID.fromString(String.valueOf(user.getUsuarioActual().getId()));

            // Construcción correcta del JSON
            JSONObject json = new JSONObject();

            json.put("formatoId", JSONObject.NULL);
            json.put("estudianteCorreo1", estudianteCorreo1);
            json.put("estudianteCorreo2", estudianteCorreo2);

            json.put("docenteId", docenteUUID.toString());
            json.put("enviadoPorId", enviadoUUID.toString());

            json.put("titulo", titulo);
            json.put("modalidad", modalidad); // ya debe venir en formato enum exacto
            json.put("director", director);
            json.put("coDirector", coDirector);

            json.put("fechaPresentacion", fecha != null && !fecha.isBlank() ? fecha : JSONObject.NULL);

            json.put("objetivosGenerales",
                    (objetivoGeneral == null || objetivoGeneral.isBlank())
                            ? "Por definir"
                            : objetivoGeneral
            );

            json.put("objetivosEspecificos",
                    (objetivosEspecificos == null || objetivosEspecificos.isBlank())
                            ? "Por definir"
                            : objetivosEspecificos
            );

            json.put("archivoFormatoPath", archivoFormatoPath);
            json.put("cartaAceptacionPath", cartaAceptacionPath);

            // DEPURACIÓN
            System.out.println("\n=========================");
            System.out.println("JSON FINAL ENVIADO:");
            System.out.println(json.toString(4));
            System.out.println("=========================\n");

            // ENVIAR AL REPOSITORY
            return formatoRepository.enviarFormato(json);

        } catch (Exception e) {
            e.printStackTrace();
            return Optional.of("Error al construir o enviar el formato: " + e.getMessage());
        }
    }
}
