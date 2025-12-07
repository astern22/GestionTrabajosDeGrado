package com.gtg.utilities;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

/**
 * Utilidad para mostrar alertas en JavaFX de manera más sencilla.
 */
public class AlertUtil {

    /**
     * Muestra una alerta básica.
     *
     * @param titulo  Título de la ventana de alerta
     * @param mensaje Mensaje a mostrar
     * @param tipo    Tipo de alerta (INFORMATION, WARNING, ERROR, etc.)
     */
    public static void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo, mensaje, ButtonType.OK);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.showAndWait();
    }

    /**
     * Muestra una alerta de confirmación con dos botones: Aceptar / Cancelar.
     *
     * @param titulo  Título de la alerta
     * @param mensaje Mensaje de confirmación
     * @return true si el usuario presionó OK, false si Cancelar o cerró la alerta
     */
    public static boolean mostrarConfirmacion(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, mensaje, ButtonType.OK, ButtonType.CANCEL);
        alert.setTitle(titulo);
        alert.setHeaderText(null);

        return alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK;
    }
}
