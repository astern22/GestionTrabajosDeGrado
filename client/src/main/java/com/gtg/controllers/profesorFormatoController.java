package com.gtg.controllers;

import com.gtg.service.FormatoService;
import com.gtg.utilities.AlertUtil;
import com.gtg.utilities.FormatoDataManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;

public class profesorFormatoController {

    @FXML
    private Button btnCartaAceptacion;

    @FXML
    private Button btnExit;

    @FXML
    private Button btnFormatoA;

    @FXML
    private Button btnGuardar;

    @FXML
    private Button btnObjetivoEspecifico;

    @FXML
    private Button btnObjetivoGeneral;

    @FXML
    private ComboBox<String> cbxModalidad;

    @FXML
    private ImageView fadingImage;

    @FXML
    private Label lblCoodirectorProyecto;

    @FXML
    private Label lblDirectorProyecto;

    @FXML
    private Label lblEstudiante1;

    @FXML
    private Label lblEstudiante2;

    @FXML
    private Label lblFecha;

    @FXML
    private Label lblModalidad;

    @FXML
    private Label lblObjetivos;

    @FXML
    private Label lblObjetivos1;

    @FXML
    private Label lblTituloPrincipal;

    @FXML
    private Label lblTituloProyecto;

    @FXML
    private Pane pnDatos1;

    @FXML
    private TextField txtCoodirectorProyecto;

    @FXML
    private TextField txtCorreoEst1;

    @FXML
    private TextField txtCorreoEst2;

    @FXML
    private TextField txtDirectorProyecto;

    @FXML
    private TextField txtNombreEst1;

    @FXML
    private TextField txtNombreEst2;

    @FXML
    private TextField txtTituloProyecto;

    @FXML
    private DatePicker datePicker;

    private final FormatoService formatoService = new FormatoService();

    // 🔹 Botón salir
    @FXML
    void EventSalir(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/loggedDocente.fxml"));
            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) btnExit.getScene().getWindow();
            stage.setScene(scene);
            stage.centerOnScreen();

        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "No se pudo volver al panel del docente.", Alert.AlertType.ERROR);
        }
    }

    // 🔹 Abrir objetivo general
    @FXML
    void abrirObjetivoGeneral(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/objetivoGeneral.fxml"));
            Scene scene = new Scene(loader.load());

            // ✅ Obtener controlador
            objetivoGeneralController controller = loader.getController();



            Stage modalStage = new Stage();
            modalStage.setTitle("Objetivo General");
            modalStage.setScene(scene);
            modalStage.initModality(javafx.stage.Modality.APPLICATION_MODAL);
            modalStage.initOwner(btnObjetivoGeneral.getScene().getWindow());
            modalStage.showAndWait();

        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "No se pudo abrir la vista de Objetivo General.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    void abrirObjetivoEspecifico(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/objetivoEspecifico.fxml"));
            Scene scene = new Scene(loader.load());

            // ✅ Obtener controlador
            objetivoEspecificoController controller = loader.getController();

            // Si ya había texto guardado, mostrarlo


            Stage modalStage = new Stage();
            modalStage.setTitle("Objetivos Específicos");
            modalStage.setScene(scene);
            modalStage.initModality(javafx.stage.Modality.APPLICATION_MODAL);
            modalStage.initOwner(btnObjetivoEspecifico.getScene().getWindow());
            modalStage.showAndWait();

        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "No se pudo abrir la vista de Objetivo Específico.", Alert.AlertType.ERROR);
        }
    }





    // 🔹 Subir formato A
    @FXML
    void abrirSubirPDF(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/subirPDF.fxml"));
            Scene scene = new Scene(loader.load());

            cargarPDFController controller = loader.getController();
            controller.setTipoCarga("Formato");

            Stage modalStage = new Stage();
            modalStage.setTitle("Subir Formato A");
            modalStage.setScene(scene);
            modalStage.initModality(javafx.stage.Modality.APPLICATION_MODAL);
            modalStage.initOwner(btnFormatoA.getScene().getWindow());
            modalStage.showAndWait();

        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "No se pudo abrir la vista para subir el Formato.", Alert.AlertType.ERROR);
        }
    }

    // 🔹 Subir carta de aceptación
    @FXML
    void abrirSubirCarta(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/subirPDF.fxml"));
            Scene scene = new Scene(loader.load());

            cargarPDFController controller = loader.getController();
            controller.setTipoCarga("Carta");

            Stage modalStage = new Stage();
            modalStage.setTitle("Subir Carta de Aceptación");
            modalStage.setScene(scene);
            modalStage.initModality(javafx.stage.Modality.APPLICATION_MODAL);
            modalStage.initOwner(btnCartaAceptacion.getScene().getWindow());
            modalStage.showAndWait();

        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "No se pudo abrir la vista para subir la carta.", Alert.AlertType.ERROR);
        }
    }

    // 🔹 Guardar formato A
    @FXML
    void guardarFormatoA(ActionEvent event) {

        StringBuilder faltantes = new StringBuilder();

        // 1️⃣ Validación de campos vacíos
        if (txtTituloProyecto.getText().trim().isEmpty()) faltantes.append("- Título\n");
        if (cbxModalidad.getValue() == null) faltantes.append("- Modalidad\n");
        if (txtDirectorProyecto.getText().trim().isEmpty()) faltantes.append("- Director\n");
        if (txtCorreoEst1.getText().trim().isEmpty()) faltantes.append("- Correo estudiante 1\n");
        if (datePicker.getValue() == null) faltantes.append("- Fecha presentación\n");
        //Esto se va a comentar ya que coordinador no debe ser obligatorio
        //if (txtCoodirectorProyecto.getText().trim().isEmpty()) faltantes.append("- Codirector\n");


        // 2️⃣ Obtener datos del singleton
        var data = com.gtg.utilities.FormatoDataManager.getInstance();
        String objetivoGeneral = data.getObjetivoGeneral();
        String objetivosEspecificos = data.getObjetivosEspecificos();

        // 3️⃣ Validar objetivos
        if (objetivoGeneral == null || objetivoGeneral.trim().isEmpty())
            faltantes.append("- Objetivo general\n");
        if (objetivosEspecificos == null || objetivosEspecificos.trim().isEmpty())
            faltantes.append("- Objetivos específicos\n");

        // 4️⃣ Validar PDF de formato
        if (data.getFormatoPath() == null || data.getFormatoPath().isBlank())
            faltantes.append("- Archivo de Formato A (PDF)\n");

        // 5️⃣ Si la modalidad es Práctica Profesional, también validar carta
        String modalidadSeleccionada = cbxModalidad.getValue();
        if ("Práctica Profesional".equals(modalidadSeleccionada)
                && (data.getCartaPath() == null || data.getCartaPath().isBlank())) {
            faltantes.append("- Carta de aceptación (PDF)\n");
        }

        // ⚠️ Mostrar alerta si hay campos faltantes
        if (faltantes.length() > 0) {
            System.err.println("⚠️ Campos faltantes:\n" + faltantes);
            AlertUtil.mostrarAlerta(
                    "Campos incompletos",
                    "Por favor complete los siguientes campos:\n\n" + faltantes,
                    Alert.AlertType.WARNING
            );
            return;
        }

        // 6️⃣ Convertir modalidad al formato esperado por el backend
        String modalidadFormateada = switch (modalidadSeleccionada) {
            case "Trabajo de Investigación" -> "Trabajo_De_Investigacion";
            case "Práctica Profesional" -> "Practica_Profesional";
            default -> null;
        };

        LocalDate fecha = datePicker.getValue();

        // 7️⃣ Copiar los PDFs dentro del proyecto al guardar
        try {
            Path projectDir = Path.of(System.getProperty("user.dir"));
            Path documentosDir = projectDir.resolve("Documentos");
            Files.createDirectories(documentosDir);

            // 📄 Formato A
            if (data.getFormatoPath() != null && !data.getFormatoPath().isBlank()) {
                Path formatoDestino = documentosDir.resolve("Formatos").resolve(data.getFormatoNombre());
                Files.createDirectories(formatoDestino.getParent());
                Files.copy(Path.of(data.getFormatoPath()), formatoDestino, StandardCopyOption.REPLACE_EXISTING);

                // ✅ Guardar ruta relativa para backend
                data.setFormatoPath("/Documentos/Formatos/" + data.getFormatoNombre());
            }

            // 📄 Carta de Aceptación (solo si aplica)
            if (modalidadFormateada.equals("Practica_Profesional")
                    && data.getCartaPath() != null && !data.getCartaPath().isBlank()) {
                Path cartaDestino = documentosDir.resolve("Cartas").resolve(data.getCartaNombre());
                Files.createDirectories(cartaDestino.getParent());
                Files.copy(Path.of(data.getCartaPath()), cartaDestino, StandardCopyOption.REPLACE_EXISTING);

                // ✅ Guardar ruta relativa
                data.setCartaPath("/Documentos/Cartas/" + data.getCartaNombre());
            } else if (modalidadFormateada.equals("Trabajo_De_Investigacion")) {
                data.setCartaPath(null);
            }

        } catch (IOException e) {
            System.err.println("❌ Error al copiar archivos locales: " + e.getMessage());
            AlertUtil.mostrarAlerta(
                    "Error al guardar archivos",
                    "No se pudo copiar los archivos PDF al proyecto:\n" + e.getMessage(),
                    Alert.AlertType.ERROR
            );
            return;
        }

        // 8️⃣ Envío al backend
        try {
            System.out.println("\n=========================");
            System.out.println("📤 Enviando Formato A:");
            System.out.println("Título: " + txtTituloProyecto.getText());
            System.out.println("Modalidad: " + modalidadFormateada);
            System.out.println("Director: " + txtDirectorProyecto.getText());
            System.out.println("Codirector: " + txtCoodirectorProyecto.getText());
            System.out.println("Fecha: " + fecha);
            System.out.println("Objetivo General: " + objetivoGeneral);
            System.out.println("Objetivos Específicos: " + objetivosEspecificos);
            System.out.println("Formato PDF: " + data.getFormatoPath());
            System.out.println("Carta PDF: " + data.getCartaPath());
            System.out.println("=========================\n");

            // ⚙️ Enviar datos al microservicio
            var resultado = formatoService.enviarFormato(
                    txtTituloProyecto.getText(),
                    modalidadFormateada,
                    txtDirectorProyecto.getText(),
                    txtCoodirectorProyecto.getText().trim().isEmpty() ? null : txtCoodirectorProyecto.getText().trim(),  // CODIRECTOR OPCIONAL
                    txtCorreoEst1.getText(),                      // estudianteCorreo1
                    txtCorreoEst2.getText().isEmpty() ? null : txtCorreoEst2.getText(), // estudianteCorreo2
                    fecha != null ? fecha.toString() : null,
                    data.getFormatoPath(),
                    data.getCartaPath(),
                    objetivoGeneral,
                    objetivosEspecificos
            );

            // 🔹 Mostrar mensaje y volver a la vista principal
            if (resultado.isPresent()) {
                System.out.println("✅ Respuesta del servidor:");
                System.out.println(resultado.get());

                AlertUtil.mostrarAlerta("Éxito", "Formato A enviado correctamente.", Alert.AlertType.INFORMATION);

                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/loggedDocente.fxml"));
                Scene scene = new Scene(loader.load());

                Stage stage = (Stage) btnGuardar.getScene().getWindow();
                stage.setScene(scene);
                stage.centerOnScreen();

            } else {
                System.err.println("⚠️ No se recibió respuesta del servidor o fue vacía.");
                AlertUtil.mostrarAlerta("Advertencia",
                        "No se recibió respuesta del servidor. Verifique la conexión.",
                        Alert.AlertType.WARNING);
            }

        } catch (Exception e) {
            System.err.println("❌ Error inesperado al enviar formato:");
            e.printStackTrace();
            AlertUtil.mostrarAlerta(
                    "Error",
                    "Ocurrió un error inesperado:\n" + e.getMessage(),
                    Alert.AlertType.ERROR
            );
        }
    }






    @FXML
    private void initialize() {
        cbxModalidad.getItems().addAll("Trabajo de Investigación", "Práctica Profesional");
        cbxModalidad.setPromptText("Seleccione una opción");

        btnCartaAceptacion.setDisable(true);

        cbxModalidad.valueProperty().addListener((obs, oldVal, newVal) -> {
            btnCartaAceptacion.setDisable(!"Práctica Profesional".equals(newVal));
        });
    }

    @FXML
    void handleClickPane(MouseEvent event) {
        pnDatos1.requestFocus();
    }
}
