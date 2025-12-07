package com.gtg.controllers;

import com.gtg.utilities.AlertUtil;
import com.gtg.utilities.FormatoDataManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.function.Consumer;

public class cargarPDFController {

    @FXML private Button btnGuardar;
    @FXML private ImageView imagenPDF;
    @FXML private Label lblNombrePDF;
    @FXML private Label lblTitulo;
    @FXML private Pane pnCargarPDF;

    private File archivoSeleccionado;
    private String tipoCarga = "Formato";
    private Consumer<String> onGuardar; // 🔹 callback

    public void setTipoCarga(String tipo) {
        this.tipoCarga = tipo;
        if (tipo.equalsIgnoreCase("Carta"))
            lblTitulo.setText("Subir Carta de Aceptación");
        else if (tipo.equalsIgnoreCase("Anteproyecto"))
            lblTitulo.setText("Subir Anteproyecto PDF");
        else
            lblTitulo.setText("Subir Formato A");
    }

    public void setOnGuardar(Consumer<String> callback) {
        this.onGuardar = callback;
    }

    @FXML
    private void initialize() {
        lblNombrePDF.setText("Arrastra o selecciona un archivo PDF");
    }

    @FXML
    void handleClickPane(MouseEvent event) {
        FileChooser chooser = new FileChooser();
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Archivos PDF", "*.pdf"));
        File file = chooser.showOpenDialog(pnCargarPDF.getScene().getWindow());
        if (file != null) {
            archivoSeleccionado = file;
            lblNombrePDF.setText("📄 " + file.getName());
        }
    }

    @FXML
    void btnGuardarClick(ActionEvent event) {
        if (archivoSeleccionado == null) {
            AlertUtil.mostrarAlerta("Sin archivo", "Seleccione un archivo PDF antes de guardar.",
                    Alert.AlertType.WARNING);
            return;
        }

        String rutaRelativa = "/uploads/anteproyectos/" + archivoSeleccionado.getName();

        // 🔹 Si es anteproyecto, se usa callback para enviar al backend
        if (tipoCarga.equalsIgnoreCase("Anteproyecto") && onGuardar != null) {
            onGuardar.accept(rutaRelativa);
        } else {
            // Guardar datos normales en FormatoDataManager
            var data = FormatoDataManager.getInstance();
            if (tipoCarga.equalsIgnoreCase("Carta")) {
                data.setCartaPath(archivoSeleccionado.getAbsolutePath());
                data.setCartaNombre(archivoSeleccionado.getName());
            } else {
                data.setFormatoPath(archivoSeleccionado.getAbsolutePath());
                data.setFormatoNombre(archivoSeleccionado.getName());
            }
        }

        AlertUtil.mostrarAlerta("Archivo seleccionado",
                "Archivo preparado: " + archivoSeleccionado.getName(),
                Alert.AlertType.INFORMATION);

        Stage stage = (Stage) btnGuardar.getScene().getWindow();
        stage.close();
    }
}
