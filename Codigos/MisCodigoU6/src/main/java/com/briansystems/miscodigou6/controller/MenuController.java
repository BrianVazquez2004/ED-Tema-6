package com.briansystems.miscodigou6.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;

public class MenuController {

    @FXML
    private void irSecuencial(ActionEvent event) throws Exception {
        cambiarVista(event, "busqueda-secuencial.fxml");
    }

    @FXML
    private void irBinaria(ActionEvent event) throws Exception {
        cambiarVista(event, "busqueda-binaria.fxml");
    }

    @FXML
    private void irHash(ActionEvent event) throws Exception {
        cambiarVista(event, "busqueda-hash.fxml");
    }

    @FXML
    private void salir(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    private void cambiarVista(ActionEvent event, String fxml) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/briansystems/miscodigou6/" + fxml)
        );
        stage.setScene(new Scene(loader.load(), 600, 400));
    }
}
