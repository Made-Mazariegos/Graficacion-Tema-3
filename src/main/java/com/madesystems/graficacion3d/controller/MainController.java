package com.madesystems.graficacion3d.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {

    @FXML
    private void abrirRepresentacionYVisualizacionDeObjetos(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/graficacion3d/representacionyvisualizaciondeobjetos-view.fxml"));

        Stage stage = new Stage();
        stage.setTitle("Representación y Visualización de Objetos 3D");
        stage.setResizable(false);

        Scene scene = new Scene(root, 700, 500);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setScene(scene);
        stage.showAndWait();
    }

    @FXML
    private void abrirTraslacion(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/graficacion3d/traslacion-view.fxml"));
        mostrarVentanaSecundaria(root, "Traslación");
    }

    @FXML
    private void abrirEscalamiento(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/graficacion3d/escalamiento-view.fxml"));
        mostrarVentanaSecundaria(root, "Escalamiento");
    }

    @FXML
    private void abrirRotacion(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/graficacion3d/rotacion-view.fxml"));
        mostrarVentanaSecundaria(root, "Rotación");
    }

    @FXML
    private void abrirFormasGeometricasTridimensionales(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/graficacion3d/formasgeometricastridimensionales-view.fxml"));
        mostrarVentanaSecundaria(root, "Formas Geométricas Tridimensionales");
    }

    @FXML
    private void abrirSesgado(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/madesystems/graficacion3d/sesgado-view.fxml"));
        mostrarVentanaSecundaria(root, "Sesgado");
    }

    private void mostrarVentanaSecundaria(Parent root, String titulo) throws Exception {
        Stage stage = new Stage();
        stage.setTitle(titulo);
        stage.setResizable(false);

        Scene scene = new Scene(root, 700, 500);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setScene(scene);
        stage.showAndWait();
    }
}

