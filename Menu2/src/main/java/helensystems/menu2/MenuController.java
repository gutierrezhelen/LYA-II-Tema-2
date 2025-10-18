package helensystems.menu2;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.layout.StackPane;

public class MenuController {

    @FXML
    private StackPane content;

    // BOTONES definidos en el FXML llaman a estos handlers:
    @FXML
    private void abrirProyecto1() {
        cargarVista("/helensystems/proyecto1/notacionp.fxml");
    }

    @FXML
    private void abrirProyecto2() {
        cargarVista("/helensystems/proyecto2/cuadruplos.fxml");
    }
    @FXML
    private void abrirProyecto3() {
        cargarVista("/helensystems/proyecto3/variables.fxml");
    }
    @FXML
    private void abrirProyecto4() {
        cargarVista("/helensystems/proyecto4/generador.fxml");
    }
    @FXML
    private void abrirProyecto5() {
        cargarVista("/helensystems/proyecto5/expresiones.fxml");
    }
    @FXML
    private void abrirProyecto6() {
        cargarVista("/helensystems/proyecto6/polaca.fxml");
    }
    @FXML
    private void abrirProyecto7() {
        cargarVista("/helensystems/proyecto7/convertidor.fxml");
    }
    @FXML
    private void abrirProyecto8() {
        cargarVista("/helenystems/proyecto8/proyecto8.fxml");
    }
    @FXML
    private void abrirProyecto9() {
        cargarVista("/helensystems/proyecto9/simbolo.fxml");
    }
    @FXML
    private void abrirProyecto10() {
        cargarVista("/helensystems/proyecto10/secuencia.fxml");
    }
    // Si quieres una pantalla por defecto al iniciar,
    // descomenta esto y elige el proyecto inicial.
    // @FXML
    // private void initialize() {
    //     abrirProyecto1();
    // }

    private void cargarVista(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent view = loader.load();
            content.getChildren().setAll(view);
        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("No se pudo cargar la vista");
            alert.setContentText("Revisa la ruta del FXML: " + fxmlPath);
            alert.showAndWait();
        }
    }
}
