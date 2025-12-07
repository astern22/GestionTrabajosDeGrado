package com.gtg.controllers;

import com.gtg.entities.Usuario;
import com.gtg.utilities.AlertUtil;
import com.gtg.utilities.SessionManager;
import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;

public class loggedEstudianteController {

    @FXML
    private Button btnGestionTrabajoDeGrado1;

    @FXML
    private ImageView fadingImage;

    @FXML
    private Label carreraChange;

    @FXML
    private Label lblCarrera;

    @FXML
    private Label lblName;
    @FXML
    private Label lblCelular;

    @FXML
    private Label lblCorreo;

    @FXML
    private Label lblNombre;

    @FXML
    private Label lblRol;

    @FXML
    private Hyperlink linkCambiarDatos;

    @FXML
    private Hyperlink linkExit;

    @FXML
    private Pane pnDatos;

    @FXML
    private Pane pnDatos1;

    // ✅ Método que se ejecuta automáticamente al cargar el FXML
    @FXML
    public void initialize() {
        FadeTransition fade = new FadeTransition(Duration.seconds(1), fadingImage);
        fade.setFromValue(1.0);
        fade.setToValue(0.0);

        fade.setOnFinished(event -> {
            // Cuando termine la animación, mandar el ImageView al fondo
            fadingImage.toBack();
        });

        fade.play();
        Usuario usuario = SessionManager.getInstance().getUsuarioActual();

        if (usuario != null) {
            lblName.setText(usuario.getNombres() + " " + usuario.getApellidos());
            lblCorreo.setText(usuario.getCorreo());

            switch (usuario.getPrograma()) {
                case  "IngenieriaDeSistemas" -> lblCarrera.setText("Ingeniería de Sistemas");
                case  "IngenieriaElectronicaYTelecomunicaciones" -> lblCarrera.setText("Ingeniería Electrónica y Telecomunicaciones");
                case  "AutomaticaIndustrial" -> lblCarrera.setText("Automática Industrial");
                case  "TecnologiaIndustrial" -> lblCarrera.setText("Tecnología Industrial");
                default -> lblCarrera.setText(usuario.getPrograma());
            }
        } else {
            lblNombre.setText("Usuario no identificado");
            lblCarrera.setText("-");
            lblCorreo.setText("-");
        }
    }

    // Los siguientes métodos se mantienen sin implementación para que no haya errores de FXML
    @FXML
    void handleClickPane(MouseEvent event) {
        pnDatos.requestFocus();
    }

    @FXML
    void handlePress(MouseEvent event) {
        Button btn = (Button) event.getSource(); // Obtiene el botón que lanzó el evento
        btn.setCursor(Cursor.HAND);
        btn.setStyle(
                "-fx-background-color: #dcdcdc;"
                        + "-fx-translate-y: 1px;"
                        + "-fx-border-color: black;"
                        + "-fx-border-width: 1;"
                        + "-fx-border-radius: 10;"
                        + "-fx-background-radius: 10;"
        );
    }

    @FXML
    void handleRelease(MouseEvent event) {
        Button btn = (Button) event.getSource();
        btn.setCursor(Cursor.HAND);
        btn.setStyle(
                "-fx-background-color: transparent;"
                        + "-fx-translate-y: 0;"
                        + "-fx-border-color: black;"
                        + "-fx-border-width: 1;"
                        + "-fx-border-radius: 10;"
                        + "-fx-background-radius: 10;"
        );
    }


    @FXML
    void switchToMainMenu(ActionEvent event) {
        try {
            //  Limpiar sesión
            SessionManager.getInstance().clearSession();

            //  Mostrar alerta
            AlertUtil.mostrarAlerta("Sesión cerrada", "Has cerrado sesión correctamente.", javafx.scene.control.Alert.AlertType.INFORMATION);

            //  Cargar vista del menú principal
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/mainMenu.fxml"));
            Scene scene = new Scene(loader.load());

            // Obtener el stage actual y reemplazar la escena
            Stage stage = (Stage) linkExit.getScene().getWindow();
            stage.setScene(scene);
            stage.centerOnScreen();

        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "No se pudo volver al menú principal.", javafx.scene.control.Alert.AlertType.ERROR);
        }
    }

    @FXML
    void switchToVerEstadosDeFormatos(ActionEvent event) {
        try {

            //  Cargar vista del menu de estados
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/listaDeEstadosEstudiante.fxml"));
            Scene scene = new Scene(loader.load());

            // Obtener el stage actual y reemplazar la escena
            Stage stage = (Stage) btnGestionTrabajoDeGrado1.getScene().getWindow();
            stage.setScene(scene);
            stage.centerOnScreen();

        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "No se pudo acceder a la lista de estados.", javafx.scene.control.Alert.AlertType.ERROR);
        }
    }


}
