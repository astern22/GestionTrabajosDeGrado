package com.gtg.controllers;

import com.gtg.entities.Usuario;
import com.gtg.service.UsuarioService;
import com.gtg.utilities.AlertUtil;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class registerFrameController {

    @FXML
    private Button btnExit;

    @FXML
    private Button btnRegistrar;

    @FXML
    private ComboBox<String> cbxPrograma;

    @FXML
    private CheckBox chkbDocente;

    @FXML
    private CheckBox chkbEstudiante;

    @FXML
    private Pane pnDatos;

    @FXML
    private Pane pnMainMenu;

    @FXML
    private TextField txtApellidos;

    @FXML
    private TextField txtCelular;

    @FXML
    private PasswordField txtContrasenia;

    @FXML
    private TextField txtCorreo;

    @FXML
    private TextField txtNombres;

    private final UsuarioService usuarioService = new UsuarioService();

    //  Mapeo legible → enum
    private static final Map<String, String> MAPA_PROGRAMAS = new LinkedHashMap<>() {{
        put("Ingeniería de Sistemas", "IngenieriaDeSistemas");
        put("Ingeniería Electrónica y Telecomunicaciones", "IngenieriaElectronicaYTelecomunicaciones");
        put("Automática Industrial", "AutomaticaIndustrial");
        put("Tecnología Industrial", "TecnologiaIndustrial");
    }};

    //  REGISTRAR USUARIO
    @FXML
    private void EventRegistrar(ActionEvent event) throws IOException {
        // Validar campos vacíos y mostrar una alerta con los que faltan
        List<String> camposFaltantes = new ArrayList<>();

        if (txtNombres.getText().trim().isEmpty()) camposFaltantes.add("Nombres");
        if (txtApellidos.getText().trim().isEmpty()) camposFaltantes.add("Apellidos");
        if (txtCorreo.getText().trim().isEmpty()) camposFaltantes.add("Correo");
        if (txtContrasenia.getText().trim().isEmpty()) camposFaltantes.add("Contraseña");
        if (cbxPrograma.getValue() == null) camposFaltantes.add("Programa");
        if (!chkbDocente.isSelected() && !chkbEstudiante.isSelected()) camposFaltantes.add("Rol (Docente o Estudiante)");

        if (!camposFaltantes.isEmpty()) {
            String mensaje = "Por favor complete los siguientes campos:\n\n" +
                    String.join("\n", camposFaltantes);
            AlertUtil.mostrarAlerta("Campos incompletos", mensaje, Alert.AlertType.WARNING);
            return;
        }

        //  Construir el objeto Usuario con mapeo a Enum
        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setNombres(txtNombres.getText().trim());
        nuevoUsuario.setApellidos(txtApellidos.getText().trim());
        nuevoUsuario.setCelular(txtCelular.getText().trim());
        nuevoUsuario.setCorreo(txtCorreo.getText().trim());
        nuevoUsuario.setContrasenia(txtContrasenia.getText().trim());
        nuevoUsuario.setPrograma(MAPA_PROGRAMAS.get(cbxPrograma.getValue()));
        nuevoUsuario.setRol(chkbDocente.isSelected() ? "Docente" : "Estudiante");

        //  Llamar al servicio para registrar
        boolean exito = usuarioService.registrar(nuevoUsuario);

        if (exito) {
            AlertUtil.mostrarAlerta("Registro exitoso", "Usuario registrado correctamente.", Alert.AlertType.INFORMATION);

            // Redirigir al menú principal (login)
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/mainMenu.fxml"));
                Scene scene = new Scene(loader.load());

                Stage stage = (Stage) txtCorreo.getScene().getWindow();
                stage.setScene(scene);
                stage.centerOnScreen();

            } catch (IOException e) {
                e.printStackTrace();
                AlertUtil.mostrarAlerta("Error", "No se pudo cargar el menú principal.", Alert.AlertType.ERROR);
            }

        } else {
            AlertUtil.mostrarAlerta("Error en registro", "No se pudo registrar el usuario. Verifique los datos.", Alert.AlertType.ERROR);
        }
    }

    // SALIR
    @FXML
    void EventSalir(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/mainMenu.fxml"));
            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) txtCorreo.getScene().getWindow();
            stage.setScene(scene);
            stage.centerOnScreen();

        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "No se pudo regresar al menú principal.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    void handleClickPane(MouseEvent event) {
        pnDatos.requestFocus();
    }

    @FXML
    private void initialize() {
        // 🧩 Cargar los programas legibles en el ComboBox
        cbxPrograma.getItems().addAll(MAPA_PROGRAMAS.keySet());
        cbxPrograma.setPromptText("Seleccione una opción");

        // 🔁 Alternancia de roles
        chkbDocente.selectedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) chkbEstudiante.setSelected(false);
        });

        chkbEstudiante.selectedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) chkbDocente.setSelected(false);
        });
    }
}
