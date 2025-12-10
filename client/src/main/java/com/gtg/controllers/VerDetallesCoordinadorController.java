package com.gtg.controllers;

import com.gtg.entities.FormatoResumen;
import com.gtg.utilities.AlertUtil;
import com.gtg.utilities.FormatoDataManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class VerDetallesCoordinadorController {

    private FormatoResumen formato;
    private FormatoDataManager formatoDataManager;

    @FXML private Button btnExit;
    @FXML private Button btnVerPDF;
    @FXML private TextFlow lblGeneral;
    @FXML private Label lblNombreDoc;
    @FXML private Label lblTituloProyecto211111111;
    @FXML private Pane pnDatos1;


    public void setFormato(FormatoResumen formato) {
        this.formato = formato;

        // Mostrar título y director en Labels
        lblTituloProyecto211111111.setText(formato.getTitulo());
        lblNombreDoc.setText(formato.getDirector());

        // Preparar TextFlow
        lblGeneral.getChildren().clear();

        // Helpers
        var bold = (java.util.function.Function<String, Text>) txt -> {
            Text t = new Text(txt);
            t.setStyle("-fx-font-weight: bold;");
            return t;
        };

        var normal = (java.util.function.Function<String, Text>) txt ->
                new Text(txt + "\n");

        // Agregar información del formato al TextFlow
        lblGeneral.getChildren().addAll(
                bold.apply("Estado del Formato:\n"),
                normal.apply(formato.getEstado()),

                bold.apply("Fecha:\n"),
                normal.apply(String.valueOf(formato.getFecha())),

                bold.apply("ID:\n"),
                normal.apply(String.valueOf(formato.getId()))
        );

        // Si tienes más campos en FormatoResumen, agrégalos aquí 👇
        // lblGeneral.getChildren().addAll(bold.apply("Otro Campo:"), normal.apply(formato.getCampo()));

        // Cargar PDF (si se usa FormatoDataManager)
        if (formato.getArchivoFormatoPath() != null) {
            formatoDataManager = new FormatoDataManager(formato.getArchivoFormatoPath());
            File f = new File(formato.getArchivoFormatoPath());
            lblNombreDoc.setText(f.getName());
        } else {
            lblNombreDoc.setText("Sin archivo adjunto");
        }
    }

    @FXML
    void EventSalir(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/gtg/main/listaDeEstadosCoordinador.fxml")
            );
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

    @FXML
    void abrirSubirPDF(ActionEvent event) {
        if (formatoDataManager != null && formatoDataManager.getFormatoPath() != null) {
            try {
                File file = new File(formatoDataManager.getFormatoPath());

                if (file.exists()) {
                    if (Desktop.isDesktopSupported()) {
                        Desktop.getDesktop().open(file);
                    } else {
                        System.out.println("El sistema no soporta apertura automática.");
                    }
                } else {
                    System.out.println("El archivo no existe: " + file.getAbsolutePath());
                }

            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Error al intentar abrir el archivo.");
            }
        }
    }

    @FXML
    void handleClickPane(MouseEvent event) {
        pnDatos1.requestFocus();
    }
}
