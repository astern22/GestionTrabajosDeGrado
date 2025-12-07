package com.gtg.controllers;

import com.gtg.utilities.AlertUtil;
import com.gtg.utilities.FormatoDataManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class objetivoGeneralController {

    @FXML
    private Button btnGuardar;

    @FXML
    private Label lblTitulo;

    @FXML
    private Pane pnDatos1;

    @FXML
    private TextArea txtObjetivos;

    @FXML
    private void initialize() {
        // 🔹 Mostrar el texto previamente guardado (si lo había)
        txtObjetivos.setText(FormatoDataManager.getInstance().getObjetivoGeneral());
    }

    @FXML
    void btnGuardarClick(ActionEvent event) {
        String texto = txtObjetivos.getText().trim();

        if (texto.isEmpty()) {
            AlertUtil.mostrarAlerta(
                    "Campo vacío",
                    "Por favor, ingrese el objetivo general antes de guardar.",
                    javafx.scene.control.Alert.AlertType.WARNING
            );
            return;
        }

        // Guardar el texto en el Singleton
        FormatoDataManager.getInstance().setObjetivoGeneral(texto);

        AlertUtil.mostrarAlerta(
                "Guardado",
                "El objetivo general ha sido guardado correctamente.",
                javafx.scene.control.Alert.AlertType.INFORMATION
        );

        //  Cerrar la ventana
        Stage stage = (Stage) btnGuardar.getScene().getWindow();
        stage.close();
    }

    @FXML
    void handleClickPane(MouseEvent event) {
        pnDatos1.requestFocus();
    }
}
