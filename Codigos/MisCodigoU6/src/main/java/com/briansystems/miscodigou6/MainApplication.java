package com.briansystems.miscodigou6;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/briansystems/miscodigou6/welcome-view.fxml")
        );


        Scene scene = new Scene(loader.load(), 600, 400);

        stage.setTitle("Algoritmos de Búsqueda - Unidad 6");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
