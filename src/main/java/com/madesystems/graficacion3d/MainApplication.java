package com.madesystems.graficacion3d;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApplication {
    public static void main(String[] args) {
        Application.launch(MainApp.class, args);
    }

    public static class MainApp extends Application {
        @Override
        public void start(Stage stage) throws Exception {
            Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/graficacion3d/main-view.fxml"));
            Scene scene = new Scene(root, 600, 400);
            stage.setTitle("Menú Principal - Graficación 3D");
            stage.setScene(scene);
            stage.show();
        }
    }
}



