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

public class objetivoEspecificoController {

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
        // 🔹 Cargar texto si ya se había guardado antes
        txtObjetivos.setText(FormatoDataManager.getInstance().getObjetivosEspecificos());
    }

    @FXML
    void btnGuardarClick(ActionEvent event) {
        String texto = txtObjetivos.getText().trim();

        if (texto.isEmpty()) {
            AlertUtil.mostrarAlerta(
                    "Campo vacío",
                    "Por favor, ingrese al menos un objetivo específico antes de guardar.",
                    javafx.scene.control.Alert.AlertType.WARNING
            );
            return;
        }

        // 🔹 Guardar texto en el Singleton
        FormatoDataManager.getInstance().setObjetivosEspecificos(texto);

        AlertUtil.mostrarAlerta(
                "Guardado",
                "Los objetivos específicos han sido guardados correctamente.",
                javafx.scene.control.Alert.AlertType.INFORMATION
        );

        // 🔹 Cerrar la ventana
        Stage stage = (Stage) btnGuardar.getScene().getWindow();
        stage.close();
    }

    @FXML
    void handleClickPane(MouseEvent event) {
        pnDatos1.requestFocus();
    }
}
