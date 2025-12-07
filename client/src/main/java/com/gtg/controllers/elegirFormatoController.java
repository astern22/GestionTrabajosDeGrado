package com.gtg.controllers;

import com.gtg.entities.FormatoResumen;
import com.gtg.service.ReporteService;
import com.gtg.utilities.AlertUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class elegirFormatoController {

    @FXML private Button btnExit;
    @FXML private TableColumn<FormatoResumen, String> colTitulo;
    @FXML private TableView<FormatoResumen> tbFormatos;
    @FXML private Pane pnDatos1;

    private final ReporteService reporteService = new ReporteService();

    @FXML
    public void initialize() {
        configurarColumnas();
        cargarFormatos();
        configurarClickEnFilas();
    }

    private void configurarColumnas() {
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
    }

    private void cargarFormatos() {
        try {
            // 🔹 Solo obtener los formatos en corrección
            List<FormatoResumen> formatos = reporteService.obtenerFormatosEnCorreccion();

            ObservableList<FormatoResumen> data = FXCollections.observableArrayList(formatos);
            tbFormatos.setItems(data);

            if (formatos.isEmpty()) {
                AlertUtil.mostrarAlerta(
                        "Sin resultados",
                        "No tienes formatos pendientes de corrección.",
                        Alert.AlertType.INFORMATION
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta(
                    "Error",
                    "No se pudieron cargar los formatos en corrección:\n" + e.getMessage(),
                    Alert.AlertType.ERROR
            );
        }
    }


    private void configurarClickEnFilas() {
        tbFormatos.setRowFactory(tv -> {
            TableRow<FormatoResumen> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2 && !row.isEmpty()) {
                    FormatoResumen seleccionado = row.getItem();
                    System.out.println("📄 Formato seleccionado: " + seleccionado.getTitulo() + " (ID: " + seleccionado.getId() + ")");

                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/editarFormato.fxml"));
                        Scene scene = new Scene(loader.load());

                        // Pasar el formato seleccionado al controlador
                        editarFormatoController controller = loader.getController();
                        controller.setFormatoSeleccionado(seleccionado);

                        Stage stage = (Stage) tbFormatos.getScene().getWindow();
                        stage.setScene(scene);
                        stage.centerOnScreen();

                    } catch (IOException e) {
                        e.printStackTrace();
                        AlertUtil.mostrarAlerta(
                                "Error",
                                "No se pudo abrir la vista de edición del formato.",
                                Alert.AlertType.ERROR
                        );
                    }
                }
            });
            return row;
        });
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
            AlertUtil.mostrarAlerta("Error", "No se pudo volver al panel del docente.", Alert.AlertType.ERROR);
        }
    }
}
