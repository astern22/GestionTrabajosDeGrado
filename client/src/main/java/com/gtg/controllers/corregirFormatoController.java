package com.gtg.controllers;

import com.gtg.entities.FormatoResumen;
import com.gtg.service.ReporteService;
import com.gtg.utilities.AlertUtil;
import com.gtg.utilities.SessionManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.util.UUID;

public class corregirFormatoController {

    @FXML private Button btnCorregir;
    @FXML private Button btnExit;
    @FXML private ComboBox<String> cbxEstado;
    @FXML private Label lblTitulo;
    @FXML private Label lblNombre;
    @FXML private TextArea txtCorrecciones;
    @FXML private Pane pnDatos1;

    private FormatoResumen formatoSeleccionado;
    private final ReporteService reporteService = new ReporteService();

    @FXML
    public void initialize() {
        // Cargar las decisiones válidas del coordinador
        cbxEstado.getItems().addAll("En_Revision", "Aprobado", "Rechazado", "Correcciones");
    }

    public void setFormatoSeleccionado(FormatoResumen formato) {
        this.formatoSeleccionado = formato;
        lblTitulo.setText(formato.getTitulo());
        lblNombre.setText(formato.getDirector());
        cbxEstado.setValue(formato.getEstado());
        txtCorrecciones.setText(formato.getObservaciones() != null ? formato.getObservaciones() : "");
    }

    @FXML
    void Guardar(ActionEvent event) {
        if (formatoSeleccionado == null) {
            AlertUtil.mostrarAlerta("Error", "No hay un formato seleccionado.", Alert.AlertType.ERROR);
            return;
        }

        String decision = cbxEstado.getValue();
        String comentarios = txtCorrecciones.getText();

        if (decision == null || decision.isBlank()) {
            AlertUtil.mostrarAlerta("Advertencia", "Debe seleccionar una decisión.", Alert.AlertType.WARNING);
            return;
        }

        UUID formatoId = formatoSeleccionado.getId();
        UUID coordinadorId = SessionManager.getInstance().getUsuarioActual().getId();

        boolean exito = reporteService.evaluarFormato(formatoId, coordinadorId, decision, comentarios);

        if (exito) {
            AlertUtil.mostrarAlerta("Éxito", "La evaluación fue enviada correctamente.", Alert.AlertType.INFORMATION);
            volverALista();
        } else {
            AlertUtil.mostrarAlerta("Error", "No se pudo enviar la evaluación.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    void EventSalir(ActionEvent event) {
        volverALista();
    }

    private void volverALista() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/listaDeFormatosCoordinador.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) btnExit.getScene().getWindow();
            stage.setScene(scene);
            stage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "No se pudo regresar a la lista.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    void handleClickPane(MouseEvent event) {
        pnDatos1.requestFocus();
    }
}
