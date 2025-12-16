package com.briansystems.miscodigou6.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.HashSet;
import java.util.Set;

public class HashController {

    @FXML private TextField txtDatos;
    @FXML private TextField txtValor;
    @FXML private Label lblResultado;

    @FXML
    private void buscar() {
        try {
            Set<Integer> set = new HashSet<>();
            for (String s : txtDatos.getText().split(",")) {
                set.add(Integer.parseInt(s.trim()));
            }

            int valor = Integer.parseInt(txtValor.getText());

            lblResultado.setText(
                    set.contains(valor) ? "Elemento encontrado" : "No encontrado"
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
