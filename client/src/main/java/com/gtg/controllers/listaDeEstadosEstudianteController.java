package com.gtg.controllers;

import com.gtg.utilities.AlertUtil;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class listaDeEstadosEstudianteController {

    @FXML
    private Button btnExit;

    @FXML
    private TableColumn<?, ?> colDirector;

    @FXML
    private TableColumn<?, ?> colEstado;

    @FXML
    private TableColumn<?, ?> colFecha;

    @FXML
    private TableColumn<?, ?> colId;

    @FXML
    private TableColumn<?, ?> colObservaciones;

    @FXML
    private TableColumn<?, ?> colTitulo;

    @FXML
    private Pane pnDatos1;

    @FXML
    private TableView<?> tbFormatos;

    @FXML
    void EventSalir(ActionEvent event) {
        try {
            // Limpiar sesión si fuera necesario (opcional)
            // SessionManager.getInstance().clearSession();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/loggedEstudiante.fxml"));
            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) btnExit.getScene().getWindow();
            stage.setScene(scene);
            stage.centerOnScreen();

        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta(
                    "Error",
                    "No se pudo volver al panel del docente.",
                    javafx.scene.control.Alert.AlertType.ERROR
            );
        }
    }

}
