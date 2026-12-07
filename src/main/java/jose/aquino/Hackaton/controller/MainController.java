package jose.aquino.Hackaton.controller;

import jose.aquino.Hackaton.ProjectApplication;
import jose.aquino.Hackaton.model.ReporteService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class MainController {

    @FXML
    private void onGestionarReparaciones(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(ProjectApplication.class.getResource("reparacion-view.fxml"));
            Scene scene = new Scene(loader.load(), 1000, 650);
            Stage stage = new Stage();
            stage.setTitle("Gestion de Reparaciones - TechFix");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            Alert a = new Alert(Alert.AlertType.ERROR, "No se pudo abrir la ventana: " + e.getMessage());
            a.showAndWait();
        }
    }

    @FXML
    private void onGenerarReporte(ActionEvent event) {
        try {
            new ReporteService().generarReporteReparaciones();
        } catch (Exception e) {
            Alert a = new Alert(Alert.AlertType.ERROR, "Error al generar reporte: " + e.getMessage());
            a.showAndWait();
        }
    }

    @FXML
    private void onSalir(ActionEvent event) {
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}
