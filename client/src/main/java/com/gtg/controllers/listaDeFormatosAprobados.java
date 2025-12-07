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
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

public class listaDeFormatosAprobados {

    @FXML private Button btnExit;
    @FXML private TableColumn<FormatoResumen, String> colTitulo;
    @FXML private TableView<FormatoResumen> tbFormatosAprobados;
    @FXML private Pane pnDatos1;

    private final ReporteService reporteService = new ReporteService();

    @FXML
    public void initialize() {
        configurarColumnas();
        cargarFormatosAprobados();
        configurarClickEnFilas();
    }

    private void configurarColumnas() {
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
    }

    private void cargarFormatosAprobados() {
        try {
            List<FormatoResumen> formatos = reporteService.obtenerFormatosAprobados();
            ObservableList<FormatoResumen> data = FXCollections.observableArrayList(formatos);
            tbFormatosAprobados.setItems(data);

            if (formatos.isEmpty()) {
                AlertUtil.mostrarAlerta("Sin resultados", "No hay formatos aprobados disponibles.",
                        Alert.AlertType.INFORMATION);
            }

        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "No se pudieron cargar los formatos aprobados:\n" + e.getMessage(),
                    Alert.AlertType.ERROR);
        }
    }

    private void configurarClickEnFilas() {
        tbFormatosAprobados.setRowFactory(tv -> {
            TableRow<FormatoResumen> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2 && !row.isEmpty()) {
                    FormatoResumen seleccionado = row.getItem();
                    abrirVentanaCargarAnteproyecto(seleccionado);
                }
            });
            return row;
        });
    }

    /** 🔹 Abre el frame para subir el anteproyecto */
    private void abrirVentanaCargarAnteproyecto(FormatoResumen formato) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/subirPDF.fxml"));
            Scene scene = new Scene(loader.load());

            cargarPDFController controller = loader.getController();
            controller.setTipoCarga("Anteproyecto");

            controller.setOnGuardar(filePath -> {

                UUID docenteId = SessionManager.getInstance()
                        .getUsuarioActual()
                        .getId(); // 🟢 UUID REAL DEL USUARIO

                boolean exito = reporteService.enviarAnteproyecto(
                        formato.getId(),   // 🟢 UUID
                        docenteId,         // 🟢 UUID
                        filePath
                );

                if (exito) {
                    AlertUtil.mostrarAlerta(
                            "Éxito",
                            "Anteproyecto enviado correctamente.",
                            Alert.AlertType.INFORMATION
                    );
                } else {
                    AlertUtil.mostrarAlerta(
                            "Error",
                            "No se pudo enviar el anteproyecto.",
                            Alert.AlertType.ERROR
                    );
                }
            });

            Stage modalStage = new Stage();
            modalStage.setTitle("Subir Anteproyecto PDF");
            modalStage.setScene(scene);
            modalStage.initModality(Modality.APPLICATION_MODAL);
            modalStage.initOwner(tbFormatosAprobados.getScene().getWindow());
            modalStage.showAndWait();

        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta(
                    "Error",
                    "No se pudo abrir la vista para subir el Anteproyecto.",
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
            AlertUtil.mostrarAlerta("Error", "No se pudo volver al panel del docente.",
                    Alert.AlertType.ERROR);
        }
    }
}
