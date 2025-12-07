package com.gtg.controllers;

import com.gtg.entities.FormatoResumen;
import com.gtg.service.ReporteService;
import com.gtg.utilities.AlertUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class listaDeFormatosCoordinadorController {

    @FXML private Button btnExit;
    @FXML private TableColumn<FormatoResumen, String> colTitulo;
    @FXML private TableColumn<FormatoResumen, String> colEstado;
    @FXML private TableView<FormatoResumen> tbFormatos;
    @FXML private Pane pnDatos1;

    private final ReporteService reporteService = new ReporteService();

    @FXML
    public void initialize() {
        configurarColumnas();
        cargarFormatosEnRevision();

        // Doble clic en una fila para abrir la vista de corrección
        tbFormatos.setOnMouseClicked(this::abrirCorreccion);
    }

    private void configurarColumnas() {
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
    }

    private void cargarFormatosEnRevision() {
        try {
            List<FormatoResumen> formatos = reporteService.obtenerFormatosEnRevision();
            ObservableList<FormatoResumen> data = FXCollections.observableArrayList(formatos);
            tbFormatos.setItems(data);

            if (formatos.isEmpty()) {
                AlertUtil.mostrarAlerta("Sin resultados", "No hay formatos en revisión.", Alert.AlertType.INFORMATION);
            }

        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "No se pudieron cargar los formatos:\n" + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    private void abrirCorreccion(MouseEvent event) {
        if (event.getClickCount() == 2 && tbFormatos.getSelectionModel().getSelectedItem() != null) {
            FormatoResumen formatoSeleccionado = tbFormatos.getSelectionModel().getSelectedItem();

            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/corregirFormato.fxml"));
                Scene scene = new Scene(loader.load());

                // Obtener el controlador destino
                corregirFormatoController controller = loader.getController();
                controller.setFormatoSeleccionado(formatoSeleccionado);

                Stage stage = (Stage) tbFormatos.getScene().getWindow();
                stage.setScene(scene);
                stage.centerOnScreen();

            } catch (IOException e) {
                e.printStackTrace();
                AlertUtil.mostrarAlerta("Error", "No se pudo cargar la vista de corrección.", Alert.AlertType.ERROR);
            }
        }
    }

    @FXML
    void EventSalir(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/loggedCoordinador.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) btnExit.getScene().getWindow();
            stage.setScene(scene);
            stage.centerOnScreen();
        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "No se pudo volver al panel del coordinador.", Alert.AlertType.ERROR);
        }
    }
}
