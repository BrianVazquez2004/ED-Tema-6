package com.briansystems.miscodigou6.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class SecuencialController {

    @FXML
    private TextField txtDatos;

    @FXML
    private TextField txtValor;

    @FXML
    private Label lblResultado;

    @FXML
    private void buscar() {

        if (txtDatos.getText().isEmpty() || txtValor.getText().isEmpty()) {
            lblResultado.setText("Por favor llena todos los campos");
            return;
        }

        try {
            String[] partes = txtDatos.getText().split(",");
            int valor = Integer.parseInt(txtValor.getText().trim());

            int pos = -1;

            for (int i = 0; i < partes.length; i++) {
                String s = partes[i].trim();

                if (s.isEmpty()) continue;

                if (Integer.parseInt(s) == valor) {
                    pos = i;
                    break;
                }
            }

            lblResultado.setText(
                    pos >= 0
                            ? "Encontrado en la posición " + pos
                            : "No encontrado"
            );

        } catch (NumberFormatException e) {
            lblResultado.setText("Solo se permiten números");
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
