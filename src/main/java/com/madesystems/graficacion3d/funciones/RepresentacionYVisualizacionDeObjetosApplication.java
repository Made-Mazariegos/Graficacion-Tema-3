package com.madesystems.graficacion3d.funciones;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class RepresentacionYVisualizacionDeObjetosApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/graficacion3d/representacionyvisualizaciondeobjetos-view.fxml"));
        Scene scene = new Scene(root, 600, 400);
        stage.setTitle("Menú Principal - Graficación 3D");
        stage.setScene(scene);
        stage.show();
    }
}
