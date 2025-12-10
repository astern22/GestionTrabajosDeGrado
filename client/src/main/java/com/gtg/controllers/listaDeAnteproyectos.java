package com.gtg.controllers;

import com.gtg.entities.AnteproyectoResumen;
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

public class listaDeAnteproyectos {

    @FXML private Button btnExit;
    @FXML private TableColumn<AnteproyectoResumen, String> colTitulo;
    @FXML private TableView<AnteproyectoResumen> tbAnteproyectos;
    @FXML private Pane pnDatos1;

    private final SessionManager sesion = SessionManager.getInstance();
    private final ReporteService reporteService = new ReporteService();

    @FXML
    public void initialize() {
        configurarColumnas();
        cargarAnteproyectos();
        configurarClickEnFilas();
    }

    private void configurarColumnas() {
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("formatoTitulo"));
    }

    private void cargarAnteproyectos() {
        try {
            List<AnteproyectoResumen> anteproyectos = reporteService.obtenerAnteproyectosRevision(sesion.getUsuarioActual().getId());
            ObservableList<AnteproyectoResumen> data = FXCollections.observableArrayList(anteproyectos);
            tbAnteproyectos.setItems(data);

            if (anteproyectos.isEmpty()) {
                AlertUtil.mostrarAlerta(
                        "Sin resultados",
                        "No hay anteproyectos registrados para mostrar.",
                        Alert.AlertType.INFORMATION
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta(
                    "Error",
                    "No se pudieron cargar los anteproyectos:\n" + e.getMessage(),
                    Alert.AlertType.ERROR
            );
        }
    }

    /** ✅ Abre la ventana de Asignar Evaluadores al hacer doble clic */
    private void configurarClickEnFilas() {
        tbAnteproyectos.setRowFactory(tv -> {
            TableRow<AnteproyectoResumen> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2 && !row.isEmpty()) {
                    AnteproyectoResumen seleccionado = row.getItem();
                    abrirAsignarEvaluadores(seleccionado);
                }
            });
            return row;
        });
    }

    /** 🔹 Abre la vista para asignar evaluadores */
    private void abrirAsignarEvaluadores(AnteproyectoResumen anteproyecto) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/asignarEvaluadores.fxml"));
            Scene scene = new Scene(loader.load());

            // Obtener el controlador de la nueva vista
            asignarEvaluadoresController controller = loader.getController();
            controller.setAnteproyectoSeleccionado(anteproyecto);

            // Crear ventana modal
            Stage modalStage = new Stage();
            modalStage.setTitle("Asignar Evaluadores - " + anteproyecto.getFormatoTitulo());
            modalStage.setScene(scene);
            modalStage.initModality(javafx.stage.Modality.APPLICATION_MODAL);
            modalStage.initOwner(tbAnteproyectos.getScene().getWindow());
            modalStage.showAndWait();

            // 🔄 Refrescar la tabla luego de cerrar la ventana
            cargarAnteproyectos();

        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta(
                    "Error",
                    "No se pudo abrir la ventana para asignar evaluadores.",
                    Alert.AlertType.ERROR
            );
        }
    }

    @FXML
    void EventSalir(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/loggedJefeDeDpto.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) btnExit.getScene().getWindow();
            stage.setScene(scene);
            stage.centerOnScreen();
        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "No se pudo volver al panel del jefe de departamento.",
                    Alert.AlertType.ERROR);
        }
    }
}
