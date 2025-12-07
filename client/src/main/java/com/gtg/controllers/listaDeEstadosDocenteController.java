package com.gtg.controllers;

import com.gtg.entities.FormatoResumen;
import com.gtg.service.ReporteService;
import com.gtg.utilities.AlertUtil;
import com.gtg.utilities.SessionManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

public class listaDeEstadosDocenteController {

    @FXML private Button btnExit;

    @FXML private TableColumn<FormatoResumen, Long> colId;
    @FXML private TableColumn<FormatoResumen, String> colTitulo;
    @FXML private TableColumn<FormatoResumen, String> colFecha;
    @FXML private TableColumn<FormatoResumen, String> colEstado;
    @FXML private TableColumn<FormatoResumen, String> colDirector;
    @FXML private TableColumn<FormatoResumen, Void> colObservaciones;


    @FXML private TableView<FormatoResumen> tbFormatos;
    @FXML private Pane pnDatos1;

    private final ReporteService reporteService = new ReporteService();

    @FXML
    public void initialize() {
        configurarColumnas();
        cargarReportes();
    }

    private void configurarColumnas() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colDirector.setCellValueFactory(new PropertyValueFactory<>("director"));

        // Crear columna de botones "Ver correcciones"
        colObservaciones.setCellFactory(param -> new TableCell<>() {
            private final Button btn = new Button("Ver");

            {
                btn.setOnAction(event -> {
                    FormatoResumen formato = getTableView().getItems().get(getIndex());
                    // 🔥 Aquí defines la acción del botón:
                    System.out.println("Ver correcciones del formato ID: " + formato.getId());
                    // Por ejemplo:
                    // abrirVentanaCorrecciones(formato);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(btn);
                }
            }
        });
    }

    private void cargarReportes() {
        try {
            UUID usuarioId = SessionManager.getInstance().getUsuarioActual().getId();

            List<FormatoResumen> formatos = reporteService.obtenerReportesPorUsuario(usuarioId);

            ObservableList<FormatoResumen> data = FXCollections.observableArrayList(formatos);
            tbFormatos.setItems(data);

            if (formatos.isEmpty()) {
                AlertUtil.mostrarAlerta(
                        "Sin resultados",
                        "No hay reportes registrados para este docente.",
                        Alert.AlertType.INFORMATION
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta(
                    "Error",
                    "No se pudieron cargar los reportes:\n" + e.getMessage(),
                    Alert.AlertType.ERROR
            );
        }
    }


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
            AlertUtil.mostrarAlerta(
                    "Error",
                    "No se pudo volver al panel del docente.",
                    Alert.AlertType.ERROR
            );
        }
    }
}
