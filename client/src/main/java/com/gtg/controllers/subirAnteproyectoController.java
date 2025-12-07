package com.gtg.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;

public class subirAnteproyectoController {

    @FXML
    private Button btnAnteproyecto;

    @FXML
    private ComboBox<?> cbxEvaluador1;

    @FXML
    private ComboBox<?> cbxEvaluador2;

    @FXML
    private Pane pnDatos1;

    @FXML
    void abrirSubirPDF(ActionEvent event) {

    }

    @FXML
    void handleClickPane(MouseEvent event) {
        pnDatos1.requestFocus();
    }
}
