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
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class listaDeEstadosCoordinadorController {

    @FXML private Button btnExit;
    @FXML private TableColumn<FormatoResumen, Long> colId;
    @FXML private TableColumn<FormatoResumen, String> colTitulo;
    @FXML private TableColumn<FormatoResumen, String> colDirector;
    @FXML private TableColumn<FormatoResumen, String> colEstado;
    @FXML private TableColumn<FormatoResumen, String> colFecha;
    @FXML private TableColumn<FormatoResumen, Void> colObservaciones;
    @FXML private TableView<FormatoResumen> tbFormatos;
    @FXML private Pane pnDatos1;

    private final ReporteService reporteService = new ReporteService();

    @FXML
    public void initialize() {
        configurarColumnas();
        cargarFormatos();
    }

    private void configurarColumnas() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colDirector.setCellValueFactory(new PropertyValueFactory<>("director"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colEstado.setCellFactory(column -> new TableCell<FormatoResumen, String>() {
            private final Label label = new Label();

            @Override
            protected void updateItem(String estado, boolean empty) {
                super.updateItem(estado, empty);

                if (empty || estado == null) {
                    setGraphic(null);
                    return;
                }

                label.setText(estado);

                // 🎨 Estilo base de la pill
                label.setStyle(
                        "-fx-padding: 4 10;" +
                                "-fx-background-radius: 15;" +
                                "-fx-font-weight: bold;" +
                                "-fx-text-fill: white;"
                );

                // 🎨 Colores por estado
                switch (estado.toUpperCase()) {
                    case "APROBADO":
                        label.setStyle(label.getStyle()
                                + "-fx-background-color: #4CAF50;");
                        break;

                    case "RECHAZADO":
                        label.setStyle(label.getStyle()
                                + "-fx-background-color: #E53935;");
                        break;

                    case "EN_REVISION":
                    case "EN REVISIÓN":
                    case "PENDIENTE":
                        label.setStyle(label.getStyle()
                                + "-fx-background-color: #FFC107; -fx-text-fill: black;");
                        break;

                    default:
                        label.setStyle(label.getStyle()
                                + "-fx-background-color: #9E9E9E;");
                }

                setGraphic(label);  // Mostrar la "pastilla"
                setText(null);      // Ocultar texto por defecto
            }
        });


        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));

        // 🔹 Botón "Ver correcciones"
        colObservaciones.setCellFactory(param -> new TableCell<>() {
            private final Button btn = new Button("Ver");

            {
                btn.setOnAction(event -> {
                    FormatoResumen formato = getTableView().getItems().get(getIndex());
                    verDetallesCoordinador(formato);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btn);
            }
        });
    }

    private void cargarFormatos() {
        try {
            List<FormatoResumen> formatos = reporteService.obtenerTodosLosFormatos();
            ObservableList<FormatoResumen> data = FXCollections.observableArrayList(formatos);
            tbFormatos.setItems(data);

            if (formatos.isEmpty()) {
                AlertUtil.mostrarAlerta("Sin resultados", "No hay formatos registrados.", Alert.AlertType.INFORMATION);
            }

        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta("Error", "No se pudieron cargar los formatos:\n" + e.getMessage(), Alert.AlertType.ERROR);
        }
    }
    void verDetallesCoordinador(FormatoResumen formato) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/VerDetallesCoordinador.fxml"));
            Scene scene = new Scene(loader.load());

            // Obtener el controlador de la nueva vista
            VerDetallesCoordinadorController controller = loader.getController();

            // Enviar el formato al controlador
            controller.setFormato(formato);

            Stage stage = (Stage) tbFormatos.getScene().getWindow();
            stage.setScene(scene);
            stage.centerOnScreen();

        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.mostrarAlerta(
                    "Error",
                    "No se pudo abrir los detalles del coordinador.",
                    Alert.AlertType.ERROR
            );
        }
    }


    @FXML
    void EventSalir(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/gtg/main/loggedCoordinador.fxml"));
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
}
