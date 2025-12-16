package com.briansystems.miscodigou6.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.Arrays;

public class BinariaController {

    @FXML private TextField txtDatos;
    @FXML private TextField txtValor;
    @FXML private Label lblResultado;

    @FXML
    private void buscar() {
        try {
            int[] datos = Arrays.stream(txtDatos.getText().split(","))
                    .map(String::trim)
                    .mapToInt(Integer::parseInt)
                    .sorted()
                    .toArray();

            int valor = Integer.parseInt(txtValor.getText());

            int pos = Arrays.binarySearch(datos, valor);

            lblResultado.setText(
                    pos >= 0 ? "Encontrado en la posición " + pos : "No encontrado"
            );
        } catch (Exception e) {
            lblResultado.setText("Entrada inválida");
        }
    }

    @FXML
    private void volver(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/briansystems/miscodigou6/menu.fxml")
        );
        stage.setScene(new Scene(loader.load(), 600, 400));
    }
}
