package com.gtg.controllers;

import com.gtg.entities.AnteproyectoResumen;
import com.gtg.entities.DocenteResumen;
import com.gtg.entities.Usuario;
import com.gtg.service.ReporteService;
import com.gtg.utilities.AlertUtil;
import com.gtg.utilities.SessionManager;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.util.List;

public class asignarEvaluadoresController {

    @FXML private Button btnGuardar;
    @FXML private ComboBox<DocenteResumen> eval1;
    @FXML private ComboBox<DocenteResumen> eval2;
    @FXML private Label lblTitulo;
    @FXML private Pane pnDatos1;

    private final ReporteService reporteService = new ReporteService();
    private AnteproyectoResumen anteproyectoSeleccionado;

    @FXML
    public void initialize() {
        cargarDocentes();
    }

    public void setAnteproyectoSeleccionado(AnteproyectoResumen anteproyecto) {
        this.anteproyectoSeleccionado = anteproyecto;
        lblTitulo.setText("Asignar evaluadores a: " + anteproyecto.getFormatoTitulo());

        cargarDocentes();
    }

    private void cargarDocentes() {
        if (anteproyectoSeleccionado == null) return;

        List<DocenteResumen> docentes = reporteService.obtenerDocentesPorAnteproyecto(anteproyectoSeleccionado.getId());
        eval1.setItems(FXCollections.observableArrayList(docentes));
        eval2.setItems(FXCollections.observableArrayList(docentes));
    }

    @FXML
    void btnGuardarClick(ActionEvent event) {
        DocenteResumen d1 = eval1.getValue();
        DocenteResumen d2 = eval2.getValue();

        if (d1 == null || d2 == null) {
            AlertUtil.mostrarAlerta("Campos vacíos", "Debe seleccionar ambos evaluadores.", Alert.AlertType.WARNING);
            return;
        }

        if (d1.getId().equals(d2.getId())) {
            AlertUtil.mostrarAlerta("Error", "Los evaluadores deben ser diferentes.", Alert.AlertType.ERROR);
            return;
        }

        Usuario jefe = SessionManager.getInstance().getUsuarioActual();
        if (jefe == null) {
            AlertUtil.mostrarAlerta("Error", "No se pudo obtener el usuario actual.", Alert.AlertType.ERROR);
            return;
        }

        boolean exito = reporteService.asignarEvaluadores(
                anteproyectoSeleccionado.getId(),
                jefe.getId(),
                d1.getId(),
                d2.getId()
        );

        if (exito) {
            AlertUtil.mostrarAlerta("Éxito", "Evaluadores asignados correctamente.", Alert.AlertType.INFORMATION);
            Stage stage = (Stage) btnGuardar.getScene().getWindow();
            stage.close();
        } else {
            AlertUtil.mostrarAlerta("Error", "No se pudo asignar los evaluadores.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    void handleClickPane(MouseEvent event) {
        pnDatos1.requestFocus();
    }
}
