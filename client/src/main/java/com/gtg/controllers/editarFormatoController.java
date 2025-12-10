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
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.UUID;

public class editarFormatoController {

    @FXML private Button btnExit, btnFormatoA, btnCartaAceptacion, btnGuardar,
            btnObjetivoEspecifico, btnObjetivoGeneral;

    @FXML private ComboBox<String> cbxModalidad;
    @FXML private DatePicker datePicker;
    @FXML private ImageView fadingImage;

    @FXML private TextField txtTituloProyecto, txtDirectorProyecto, txtCoodirectorProyecto;
    @FXML private TextField txtNombreEst1, txtCorreoEst1, txtNombreEst2, txtCorreoEst2;
    @FXML private Pane pnDatos1;

    private FormatoResumen formatoSeleccionado;
    private final ReporteService reporteService = new ReporteService();

    @FXML
    public void initialize() {
        cbxModalidad.getItems().addAll("Trabajo de Investigación", "Práctica Profesional");
    }

    /** Recibe el formato desde la vista anterior y llena los campos */
    public void setFormatoSeleccionado(FormatoResumen formato) {
        this.formatoSeleccionado = formato;

        txtTituloProyecto.setText(formato.getTitulo());
        txtDirectorProyecto.setText(formato.getDirector());
        txtCoodirectorProyecto.setText(formato.getCoDirector()); ////////aqui
        txtNombreEst1.setText(formato.getEstudiante1Nombre());
        txtCorreoEst1.setText(formato.getEstudiante1Correo());

        if (formato.getEstudiante2Correo() == null || formato.getEstudiante2Correo().isBlank()) {
            // No hay estudiante 2 → limpiar visibles y forzar null internamente
            txtNombreEst2.setText("");
            txtCorreoEst2.setText("");
            formatoSeleccionado.setEstudiante2Correo(null);
            formatoSeleccionado.setEstudiante2Nombre(null);
        } else {
            // Estudiante 2 sí existe
            txtNombreEst2.setText(formato.getEstudiante2Nombre());
            txtCorreoEst2.setText(formato.getEstudiante2Correo());
        }

        if (formato.getModalidad() != null && !formato.getModalidad().isBlank()) {
            cbxModalidad.setValue(formato.getModalidad().replace("_", " "));
        } else {
            cbxModalidad.setValue("Trabajo de Investigación");
        }

        if (formato.getFecha() != null && !formato.getFecha().isBlank()) {
            try {
                datePicker.setValue(LocalDate.parse(formato.getFecha()));
            } catch (Exception ignored) {}
        }

        // Bloquear campos no editables
        txtDirectorProyecto.setEditable(false);
        txtCoodirectorProyecto.setEditable(false);
        txtNombreEst1.setEditable(false);
        txtCorreoEst1.setEditable(false);
        txtNombreEst2.setEditable(false);
        txtCorreoEst2.setEditable(false);
        cbxModalidad.setDisable(true);
        datePicker.setDisable(true);
    }

    // Guardar corrección de formato
    @FXML
    void guardarFormatoA(ActionEvent event) {
        String nuevoTitulo = txtTituloProyecto.getText().trim();
        var data = com.gtg.utilities.FormatoDataManager.getInstance();
        String objetivoGeneral = data.getObjetivoGeneral();
        String objetivosEspecificos = data.getObjetivosEspecificos();
        String archivoFormatoPath = data.getFormatoPath();

        if (nuevoTitulo.isEmpty()) {
            AlertUtil.mostrarAlerta("Advertencia", "Debe ingresar un título.", Alert.AlertType.WARNING);
            return;
        }

        if (archivoFormatoPath == null || archivoFormatoPath.isBlank()) {
            AlertUtil.mostrarAlerta("Advertencia", "Debe subir el nuevo archivo de formato PDF.", Alert.AlertType.WARNING);
            return;
        }

        try {
            // Actualizar objeto local con los nuevos valores editables
            formatoSeleccionado.setTitulo(nuevoTitulo);
            formatoSeleccionado.setObjetivosGenerales(objetivoGeneral);
            formatoSeleccionado.setObjetivosEspecificos(objetivosEspecificos);
            formatoSeleccionado.setArchivoFormatoPath(archivoFormatoPath);


            UUID docenteId = SessionManager.getInstance().getUsuarioActual().getId();
            UUID enviadoPorId = docenteId; // mismo usuario

            boolean exito = reporteService.enviarCorreccionFormato(
                    formatoSeleccionado,
                    docenteId,
                    enviadoPorId
            );

            if (exito) {
                AlertUtil.mostrarAlerta("Éxito", "Corrección enviada correctamente al coordinador.", Alert.AlertType.INFORMATION);
                volverAlMenu();
            } else {
                AlertUtil.mostrarAlerta("Error", "No se pudo enviar la corrección. Verifique el servidor.", Alert.AlertType.ERROR);
            }

        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "Error al enviar la corrección:\n" + e.getMessage(), Alert.AlertType.ERROR);
        }
    }


    /** Volver al menú principal */
    private void volverAlMenu() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/loggedDocente.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) btnExit.getScene().getWindow();
            stage.setScene(scene);
            stage.centerOnScreen();
        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "No se pudo volver al menú principal.", Alert.AlertType.ERROR);
        }
    }

    // Métodos de navegación
    @FXML
    void abrirObjetivoGeneral(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/objetivoGeneral.fxml"));
            Scene scene = new Scene(loader.load());
            Stage modalStage = new Stage();
            modalStage.setTitle("Objetivo General");
            modalStage.setScene(scene);
            modalStage.initModality(javafx.stage.Modality.APPLICATION_MODAL);
            modalStage.initOwner(btnObjetivoGeneral.getScene().getWindow());
            modalStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "No se pudo abrir la vista de Objetivo General.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    void abrirObjetivoEspecifico(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/objetivoEspecifico.fxml"));
            Scene scene = new Scene(loader.load());
            Stage modalStage = new Stage();
            modalStage.setTitle("Objetivos Específicos");
            modalStage.setScene(scene);
            modalStage.initModality(javafx.stage.Modality.APPLICATION_MODAL);
            modalStage.initOwner(btnObjetivoEspecifico.getScene().getWindow());
            modalStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "No se pudo abrir la vista de Objetivos Específicos.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    void abrirSubirPDF(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/subirPDF.fxml"));
            Scene scene = new Scene(loader.load());
            cargarPDFController controller = loader.getController();
            controller.setTipoCarga("Formato");
            Stage modalStage = new Stage();
            modalStage.setTitle("Subir Formato A");
            modalStage.setScene(scene);
            modalStage.initModality(javafx.stage.Modality.APPLICATION_MODAL);
            modalStage.initOwner(btnFormatoA.getScene().getWindow());
            modalStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "No se pudo abrir la vista para subir el Formato.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    void EventSalir(ActionEvent event) { volverAlMenu(); }

    @FXML
    void handleClickPane(MouseEvent event) { pnDatos1.requestFocus(); }
}
