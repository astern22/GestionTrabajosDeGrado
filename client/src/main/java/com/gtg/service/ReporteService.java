package com.gtg.service;

import com.gtg.entities.FormatoResumen;
import com.gtg.entities.AnteproyectoResumen;
import com.gtg.entities.DocenteResumen;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ReporteService {

    // 🔹 Endpoints para los diferentes roles
    private static final String BASE_URL_USUARIO = "http://localhost:8081/reportes/formatos/";
    private static final String BASE_URL_COORDINADOR = "http://localhost:8084/reportes/formatos";

    private final HttpClient httpClient = HttpClient.newHttpClient();

    /**
     * 🔸 Mapea un JSONObject a un FormatoResumen (uso interno para evitar duplicar código)
     */
    private FormatoResumen mapearFormato(JSONObject obj) {
        FormatoResumen formato = new FormatoResumen();

        formato.setId(UUID.fromString(obj.optString("id")));
        formato.setTitulo(obj.optString("titulo"));
        formato.setEstado(obj.optString("estado"));
        formato.setFecha(obj.optString("fechaPresentacion"));
        formato.setDirector(obj.optString("docenteNombre"));
        formato.setObservaciones(obj.optString("observacionesEstudiante"));
        formato.setModalidad(obj.optString("modalidad"));

        formato.setCoDirector(obj.optString("coDirector"));
        formato.setObjetivosGenerales(obj.optString("objetivosGenerales"));
        formato.setObjetivosEspecificos(obj.optString("objetivosEspecificos"));
        formato.setArchivoFormatoPath(obj.optString("archivoFormatoPath"));
        formato.setCartaAceptacion(obj.optString("cartaAceptacion"));

        formato.setEstudiante1Nombre(obj.optString("estudiante1Nombre"));
        formato.setEstudiante1Correo(obj.optString("estudiante1Correo"));
        formato.setEstudiante2Nombre(obj.optString("estudiante2Nombre"));
        formato.setEstudiante2Correo(obj.optString("estudiante2Correo"));

        formato.setVersion(obj.optString("version"));
        return formato;
    }

    /**
     * Obtiene los formatos asociados a un usuario específico (docente/estudiante)
     */
    public List<FormatoResumen> obtenerReportesPorUsuario(UUID usuarioId) {
        List<FormatoResumen> lista = new ArrayList<>();

        try {
            String url = BASE_URL_USUARIO + usuarioId;
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("📡 [GET] " + url);
            System.out.println("📦 Código: " + response.statusCode());

            if (response.statusCode() != 200) return lista;

            JSONArray arr = new JSONArray(response.body());
            for (int i = 0; i < arr.length(); i++) {
                lista.add(mapearFormato(arr.getJSONObject(i)));
            }

            return lista;

        } catch (Exception e) {
            e.printStackTrace();
            return lista;
        }
    }


    /**
     * Obtiene todos los formatos (uso del coordinador)
     */
    public List<FormatoResumen> obtenerTodosLosFormatos() {
        List<FormatoResumen> lista = new ArrayList<>();

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL_COORDINADOR))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("📡 [GET] " + BASE_URL_COORDINADOR);
            System.out.println("📦 Código de respuesta: " + response.statusCode());
            System.out.println("📨 Cuerpo recibido:\n" + response.body());

            if (response.statusCode() != 200) {
                System.err.println("⚠️ Error al obtener formatos del coordinador. Código: " + response.statusCode());
                return lista;
            }

            JSONArray jsonArray = new JSONArray(response.body());
            for (int i = 0; i < jsonArray.length(); i++) {
                lista.add(mapearFormato(jsonArray.getJSONObject(i)));
            }

            System.out.println("✅ " + lista.size() + " formatos obtenidos del coordinador");
            return lista;

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            System.err.println("❌ Error al obtener todos los formatos: " + e.getMessage());
            return lista;
        }
    }

    /**
     * Obtiene los formatos en revisión
     */
    public List<FormatoResumen> obtenerFormatosEnRevision() {
        List<FormatoResumen> lista = new ArrayList<>();
        String url = "http://localhost:8084/reportes/formatos/revision";

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("📡 [GET] " + url);
            System.out.println("📦 Código de respuesta: " + response.statusCode());

            if (response.statusCode() != 200) {
                System.err.println("⚠️ Error al obtener formatos en revisión. Código: " + response.statusCode());
                return lista;
            }

            JSONArray jsonArray = new JSONArray(response.body());
            for (int i = 0; i < jsonArray.length(); i++) {
                lista.add(mapearFormato(jsonArray.getJSONObject(i)));
            }

            System.out.println("✅ " + lista.size() + " formatos en revisión obtenidos.");
            return lista;

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            System.err.println("❌ Error al obtener formatos en revisión: " + e.getMessage());
            return lista;
        }
    }

    /**
     * Envía la evaluación del coordinador (decisión y comentarios)
     */
    public boolean evaluarFormato(UUID formatoId, UUID coordinadorId, String decision, String comentarios) {
        String url = "http://localhost:8082/processes/formato/evaluar";

        try {
            JSONObject json = new JSONObject();
            json.put("formatoId", formatoId);
            json.put("coordinadorId", coordinadorId);
            json.put("decision", decision);
            json.put("comentarios", comentarios);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json.toString()))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("📤 POST " + url);
            System.out.println("➡️ Enviado: " + json);
            System.out.println("📦 Respuesta: " + response.statusCode());
            System.out.println("🧾 Cuerpo: " + response.body());

            return response.statusCode() == 200 || response.statusCode() == 201;

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("❌ Error al evaluar formato: " + e.getMessage());
            return false;
        }
    }
    /**
     * Envía una corrección de un formato existente (docente corrige y reenvía)
     */
    public boolean enviarCorreccionFormato(FormatoResumen formato, UUID docenteId, UUID enviadoPorId) {
        String url = "http://localhost:8081/processes/formato/submit";

        try {
            JSONObject json = new JSONObject();
            json.put("formatoId", formato.getId());
            json.put("docenteId", docenteId);
            json.put("enviadoPorId", enviadoPorId);
            json.put("estudianteCorreo1", formato.getEstudiante1Correo());
            // 🔥 Si no hay segundo estudiante, enviar null en vez de ""
            if (formato.getEstudiante2Correo() == null || formato.getEstudiante2Correo().isBlank()) {
                json.put("estudianteCorreo2", JSONObject.NULL);
            } else {
                json.put("estudianteCorreo2", formato.getEstudiante2Correo());
            }

            json.put("titulo", formato.getTitulo());
            json.put("modalidad", formato.getModalidad());
            json.put("director", formato.getDirector());
            json.put("coDirector", formato.getCoDirector());
            json.put("fechaPresentacion", formato.getFecha());
            json.put("objetivosGenerales", formato.getObjetivosGenerales());
            json.put("objetivosEspecificos", formato.getObjetivosEspecificos());
            json.put("archivoFormatoPath", formato.getArchivoFormatoPath());
            json.put("cartaAceptacionPath", formato.getCartaAceptacion());

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json.toString()))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            // ============================================================
            // 🔥 DEBUG COMPLETO DEL REQUEST & RESPONSE
            // ============================================================
            System.out.println("\n=============== DEBUG CORRECCIÓN FORMATO ===============");
            System.out.println("🔗 URL: " + url);

            System.out.println("\n➡️ JSON ENVIADO:");
            System.out.println(json.toString(4));

            System.out.println("\n📥 Código de respuesta: " + response.statusCode());

            System.out.println("\n📬 HEADERS DEL RESPONSE:");
            response.headers().map().forEach((key, value) ->
                    System.out.println("   " + key + ": " + value)
            );

            System.out.println("\n🧾 CUERPO DEL RESPONSE:");
            System.out.println(response.body());
            System.out.println("=======================================================\n");

            return response.statusCode() == 200 || response.statusCode() == 201;

        } catch (Exception e) {
            System.err.println("❌ ERROR ENVIANDO CORRECCIÓN");
            e.printStackTrace();
            return false;
        }
    }


    /**
     * Obtiene los formatos que están en corrección (docente puede editarlos)
     */
    public List<FormatoResumen> obtenerFormatosEnCorreccion() {
        List<FormatoResumen> lista = new ArrayList<>();
        String url = "http://localhost:8084/reportes/formatos/correcciones";

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("📡 [GET] " + url);
            System.out.println("📦 Código de respuesta: " + response.statusCode());

            if (response.statusCode() != 200) {
                System.err.println("⚠️ Error al obtener formatos en corrección. Código: " + response.statusCode());
                return lista;
            }

            JSONArray jsonArray = new JSONArray(response.body());

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);

                FormatoResumen formato = new FormatoResumen();
                formato.setId(UUID.fromString(obj.optString("id")));
                formato.setTitulo(obj.optString("titulo"));
                formato.setModalidad(obj.optString("modalidad"));
                formato.setEstado(obj.optString("estado"));
                formato.setDirector(obj.optString("docenteNombre"));
                formato.setFecha(obj.optString("fechaPresentacion"));
                formato.setEstudiante1Correo(obj.optString("estudiante1Correo"));
                formato.setEstudiante2Correo(obj.optString("estudiante2Correo"));
                formato.setObjetivosGenerales(obj.optString("objetivosGenerales"));
                formato.setObjetivosEspecificos(obj.optString("objetivosEspecificos"));
                formato.setArchivoFormatoPath(obj.optString("archivoFormatoPath"));
                formato.setCartaAceptacion(obj.optString("cartaAceptacionPath"));
                formato.setCoDirector(obj.optString("coDirector"));

                lista.add(formato);
            }

            System.out.println("✅ " + lista.size() + " formatos en corrección obtenidos.");
            return lista;

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            System.err.println("❌ Error al obtener formatos en corrección: " + e.getMessage());
            return lista;
        }
    }

    public List<FormatoResumen> obtenerFormatosAprobados() {
        List<FormatoResumen> lista = new ArrayList<>();
        String url = "http://localhost:8084/reportes/formatos/aprobados/sinanteproyecto";

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("📡 [GET] " + url);
            System.out.println("📦 Código de respuesta: " + response.statusCode());

            if (response.statusCode() != 200) {
                System.err.println("⚠️ Error al obtener formatos aprobados. Código: " + response.statusCode());
                return lista;
            }

            JSONArray jsonArray = new JSONArray(response.body());

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);

                FormatoResumen formato = new FormatoResumen();
                formato.setId(UUID.fromString(obj.optString("id")));
                formato.setTitulo(obj.optString("titulo"));
                formato.setModalidad(obj.optString("modalidad"));
                formato.setEstado(obj.optString("estado"));
                formato.setFecha(obj.optString("fechaPresentacion"));
                formato.setDirector(obj.optString("docenteNombre"));
                formato.setEstudiante1Nombre(obj.optString("estudiante1Nombre"));
                formato.setEstudiante1Correo(obj.optString("estudiante1Correo"));
                formato.setArchivoFormatoPath(obj.optString("archivoFormatoPath"));
                formato.setObjetivosGenerales(obj.optString("objetivosGenerales"));
                formato.setObjetivosEspecificos(obj.optString("objetivosEspecificos"));

                lista.add(formato);
            }

            System.out.println("✅ " + lista.size() + " formatos aprobados obtenidos.");
            return lista;

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            System.err.println("❌ Error al obtener formatos aprobados: " + e.getMessage());
            return lista;
        }
    }

    /**
     * Envía un nuevo anteproyecto asociado a un formato aprobado.
     */
    public boolean enviarAnteproyecto(UUID formatoId, UUID docenteId, String archivoPath) {
        String url = "http://localhost:8082/processes/anteproyecto/submit";

        try {
            JSONObject json = new JSONObject();
            json.put("formatoId", formatoId);
            json.put("docenteId", docenteId);
            json.put("archivoPath", archivoPath);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json.toString()))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("📤 POST " + url);
            System.out.println("➡️ Enviado: " + json);
            System.out.println("📦 Código: " + response.statusCode());
            System.out.println("🧾 Respuesta: " + response.body());

            return response.statusCode() == 200 || response.statusCode() == 201;

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("❌ Error al enviar anteproyecto: " + e.getMessage());
            return false;
        }
    }

    public List<AnteproyectoResumen> obtenerAnteproyectosRevision() {
        List<AnteproyectoResumen> lista = new ArrayList<>();
        String url = "http://localhost:8084/reportes/anteproyecto/revision";

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("📡 [GET] " + url);
            System.out.println("📦 Código de respuesta: " + response.statusCode());

            if (response.statusCode() != 200) {
                System.err.println("⚠️ Error al obtener los anteproyectos. Código: " + response.statusCode());
                return lista;
            }

            JSONArray jsonArray = new JSONArray(response.body());

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);

                AnteproyectoResumen ante = new AnteproyectoResumen();
                ante.setId(UUID.fromString(obj.optString("id")));
                ante.setIdFormato(UUID.fromString(obj.optString("idFormato")));
                ante.setFormatoTitulo(obj.optString("formatoTitulo"));
                ante.setArchivoPath(obj.optString("archivoPath"));
                ante.setFechaSubida(obj.optString("fechaSubida"));
                ante.setEstado(obj.optString("estado"));
                ante.setIdDocente(UUID.fromString(obj.optString("idDocente")));
                ante.setDocenteNombre(obj.optString("docenteNombre"));
                ante.setDocenteCorreo(obj.optString("docenteCorreo"));
                ante.setIdEstudiante1(UUID.fromString(obj.optString("idEstudiante1")));
                ante.setEstudiante1Nombre(obj.optString("estudiante1Nombre"));
                ante.setEstudiante1Correo(obj.optString("estudiante1Correo"));

                // 🔥 CORREGIDO AQUÍ
                ante.setIdEstudiante2(
                        obj.isNull("idEstudiante2")
                                ? null
                                : UUID.fromString(obj.optString("idEstudiante2"))
                );

                ante.setEstudiante2Nombre(obj.optString("estudiante2Nombre", null));
                ante.setEstudiante2Correo(obj.optString("estudiante2Correo", null));

                lista.add(ante);
            }

            System.out.println("✅ " + lista.size() + " anteproyectos obtenidos.");
            return lista;

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            System.err.println("❌ Error al obtener los anteproyectos: " + e.getMessage());
            return lista;
        }
    }

    public List<DocenteResumen> obtenerDocentesPorAnteproyecto(UUID anteproyectoId) {
        List<DocenteResumen> lista = new ArrayList<>();
        String url = "http://localhost:8084/reportes/docentes/por-anteproyecto/" + anteproyectoId;

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println("📡 [GET] " + url + " => " + response.statusCode());

            if (response.statusCode() != 200) {
                System.err.println("⚠️ Error al obtener docentes: " + response.statusCode());
                return lista;
            }

            JSONArray jsonArray = new JSONArray(response.body());
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                DocenteResumen d = new DocenteResumen();
                d.setId(UUID.fromString(obj.optString("id")));
                d.setNombre(obj.optString("nombres") + " " + obj.optString("apellidos"));
                d.setCorreo(obj.optString("correo"));
                lista.add(d);
            }

            System.out.println("✅ " + lista.size() + " docentes obtenidos.");
            return lista;
        } catch (Exception e) {
            e.printStackTrace();
            return lista;
        }
    }

    public boolean asignarEvaluadores(UUID anteproyectoId, UUID jefeDeptoId, UUID eval1, UUID eval2) {
        String url = "http://localhost:8082/processes/anteproyecto/asignar";

        try {
            // =======================
            // Construcción del JSON
            // =======================
            JSONArray evaluadores = new JSONArray();
            evaluadores.put(eval1);
            evaluadores.put(eval2);

            JSONObject json = new JSONObject();
            json.put("anteproyectoId", anteproyectoId);
            json.put("jefeDepartamentoId", jefeDeptoId);
            json.put("evaluadoresIds", evaluadores);

            // =======================
            // Construcción del request
            // =======================
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json.toString()))
                    .build();

            // =======================
            // DEBUG DEL REQUEST
            // =======================
            System.out.println("\n================ ASIGNAR EVALUADORES ================");
            System.out.println("📤 POST  -> " + url);
            System.out.println("➡️ JSON enviado:");
            System.out.println(json.toString(4)); // indentado bonito
            System.out.println("=====================================================\n");

            // =======================
            // Enviar request
            // =======================
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            // =======================
            // DEBUG DEL RESPONSE
            // =======================
            System.out.println("📦 Código de respuesta: " + response.statusCode());
            System.out.println("🧾 Respuesta del servidor:");
            System.out.println(response.body());
            System.out.println("=====================================================\n");

            // =======================
            // Validación final
            // =======================
            return response.statusCode() == 200 || response.statusCode() == 201;

        } catch (Exception e) {
            System.err.println("❌ Error al asignar evaluadores:");
            e.printStackTrace();
            return false;
        }
    }
}
