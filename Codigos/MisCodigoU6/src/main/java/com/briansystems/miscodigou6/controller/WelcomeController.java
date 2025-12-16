package com.briansystems.miscodigou6.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class WelcomeController {

    @FXML
    private Button btnContinuar;

    @FXML
    private void continuar(javafx.event.ActionEvent event) throws Exception {
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource())
                .getScene().getWindow();

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/briansystems/miscodigou6/menu.fxml")
        );
        stage.setScene(new Scene(loader.load(), 600, 400));
    }
}
