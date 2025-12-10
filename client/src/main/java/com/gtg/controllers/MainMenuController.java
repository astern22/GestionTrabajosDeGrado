package com.gtg.controllers;

import com.gtg.entities.Usuario;
import com.gtg.service.UsuarioService;
import com.gtg.utilities.AlertUtil;
import com.gtg.utilities.SessionManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class MainMenuController {

    @FXML
    private Button btnIngresar;

    @FXML
    private Hyperlink linkRegistrarse;

    @FXML
    private Pane pnDatos;

    @FXML
    private Pane pnImagen;

    @FXML
    private Pane pnMainMenu;

    @FXML
    private PasswordField txtContraseña;

    @FXML
    private TextField txtCorreo;

    private final UsuarioService usuarioService = new UsuarioService();


    @FXML
    void handleClickPane(MouseEvent event) {
        pnMainMenu.requestFocus();
    }

    // LOGIN
    @FXML
    void switchToLogged(ActionEvent event) {
        String correo = txtCorreo.getText().trim();
        String contrasenia = txtContraseña.getText().trim();

        if (correo.isEmpty() || contrasenia.isEmpty()) {
            AlertUtil.mostrarAlerta("Campos vacíos", "Por favor, complete ambos campos.", Alert.AlertType.WARNING);
            return;
        }

        boolean exito = usuarioService.login(correo, contrasenia);

        if (exito) {
            Usuario usuario = SessionManager.getInstance().getUsuarioActual();
            AlertUtil.mostrarAlerta("Bienvenido", "Hola, " + usuario.getNombres(), Alert.AlertType.INFORMATION);

            String rol = usuarioService.obtenerUsuarioActual().getRol();

            try {
                FXMLLoader loader;
                Scene scene;
                Stage stage = (Stage) txtCorreo.getScene().getWindow();

                switch (rol) {
                    case "Estudiante" -> {
                        loader = new FXMLLoader(getClass().getResource("/com/gtg/main/loggedEstudiante.fxml"));
                        scene = new Scene(loader.load());
                        stage.setScene(scene);
                        stage.centerOnScreen();
                    }
                    case "Docente" -> {
                        loader = new FXMLLoader(getClass().getResource("/com/gtg/main/loggedDocente.fxml"));
                        scene = new Scene(loader.load());
                        stage.setScene(scene);
                        stage.centerOnScreen();
                    }
                    case "Coordinador" -> {
                        loader = new FXMLLoader(getClass().getResource("/com/gtg/main/loggedCoordinador.fxml"));
                        scene = new Scene(loader.load());
                        stage.setScene(scene);
                        stage.centerOnScreen();
                    }
                    case "JefeDepartamento" -> { // 🔹 Nuevo rol agregado
                        loader = new FXMLLoader(getClass().getResource("/com/gtg/main/loggedJefeDeDpto.fxml"));
                        scene = new Scene(loader.load());
                        stage.setScene(scene);
                        stage.centerOnScreen();
                    }
                    default -> {
                        AlertUtil.mostrarAlerta("Rol desconocido",
                                "El rol del usuario no tiene una vista asignada: " + rol,
                                Alert.AlertType.WARNING);
                    }
                }

            } catch (IOException e) {
                e.printStackTrace();
                AlertUtil.mostrarAlerta("Error", "No se pudo cargar la vista de usuario logueado.", Alert.AlertType.ERROR);
            }

        } else {
            AlertUtil.mostrarAlerta("Error", "Credenciales incorrectas o usuario no encontrado.", Alert.AlertType.ERROR);
        }
    }


    // REGISTRO
    @FXML
    void switchToRegister(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/registerFrame.fxml"));
            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) txtCorreo.getScene().getWindow();
            stage.setScene(scene);
            stage.centerOnScreen();

        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "No se pudo cargar la vista de registro.", Alert.AlertType.ERROR);
        }
    }
}
