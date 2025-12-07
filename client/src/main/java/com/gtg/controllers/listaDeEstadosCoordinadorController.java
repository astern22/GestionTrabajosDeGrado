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
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class listaDeEstadosCoordinadorController {

    @FXML private Button btnExit;
    @FXML private TableColumn<FormatoResumen, Long> colId;
    @FXML private TableColumn<FormatoResumen, String> colTitulo;
    @FXML private TableColumn<FormatoResumen, String> colDirector;
    @FXML private TableColumn<FormatoResumen, String> colEstado;
    @FXML private TableColumn<FormatoResumen, String> colFecha;
    @FXML private TableColumn<FormatoResumen, Void> colObservaciones;
    @FXML private TableView<FormatoResumen> tbFormatos;
    @FXML private Pane pnDatos1;

    private final ReporteService reporteService = new ReporteService();

    @FXML
    public void initialize() {
        configurarColumnas();
        cargarFormatos();
    }

    private void configurarColumnas() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colDirector.setCellValueFactory(new PropertyValueFactory<>("director"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));

        // 🔹 Botón "Ver correcciones"
        colObservaciones.setCellFactory(param -> new TableCell<>() {
            private final Button btn = new Button("Ver");

            {
                btn.setOnAction(event -> {
                    FormatoResumen formato = getTableView().getItems().get(getIndex());
                    System.out.println("📋 Ver correcciones del formato ID: " + formato.getId());
                    // TODO: aquí puedes abrir una nueva ventana o mostrar observaciones
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btn);
            }
        });
    }

    private void cargarFormatos() {
        try {
            List<FormatoResumen> formatos = reporteService.obtenerTodosLosFormatos();
            ObservableList<FormatoResumen> data = FXCollections.observableArrayList(formatos);
            tbFormatos.setItems(data);

            if (formatos.isEmpty()) {
                AlertUtil.mostrarAlerta("Sin resultados", "No hay formatos registrados.", Alert.AlertType.INFORMATION);
            }

        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "No se pudieron cargar los formatos:\n" + e.getMessage(), Alert.AlertType.ERROR);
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
            AlertUtil.mostrarAlerta(
                    "Error",
                    "No se pudo volver al panel del coordinador.",
                    Alert.AlertType.ERROR
            );
        }
    }
}
