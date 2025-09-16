package com.madesystems.graficacion3d.controller;

import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.PerspectiveCamera;
import javafx.scene.PointLight;
import javafx.scene.SceneAntialiasing;
import javafx.scene.SubScene;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.stage.Stage;

public class TraslacionController {

    @FXML
    private StackPane panelTransformacion3D;

    private Group group3D;
    private SubScene subScene3D;
    private Box rectangulo;

    private double translateX = 0;
    private double translateY = 0;
    private double translateZ = 0;

    @FXML
    private void mostrarFigura() {
        group3D = new Group();

        rectangulo = new Box(250, 150, 100); // ancho, alto, profundidad
        PhongMaterial material = new PhongMaterial(Color.YELLOW);
        rectangulo.setMaterial(material);

        rectangulo.setTranslateX(translateX);
        rectangulo.setTranslateY(translateY);
        rectangulo.setTranslateZ(translateZ);

        group3D.getChildren().add(rectangulo);

        PointLight light = new PointLight(Color.WHITE);
        light.setTranslateX(200);
        light.setTranslateY(-150);
        light.setTranslateZ(-150);
        group3D.getChildren().add(light);

        subScene3D = new SubScene(group3D, panelTransformacion3D.getWidth(), panelTransformacion3D.getHeight(), true, SceneAntialiasing.BALANCED);
        subScene3D.setFill(Color.LIGHTGRAY);

        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-800);
        camera.setNearClip(0.1);
        camera.setFarClip(2000);
        subScene3D.setCamera(camera);

        panelTransformacion3D.getChildren().clear();
        panelTransformacion3D.getChildren().add(subScene3D);

        subScene3D.widthProperty().bind(panelTransformacion3D.widthProperty());
        subScene3D.heightProperty().bind(panelTransformacion3D.heightProperty());
    }

    @FXML
    private void trasladarX() {
        translateX += 20;
        if (rectangulo != null) {
            rectangulo.setTranslateX(translateX);
        }
    }

    @FXML
    private void trasladarY() {
        translateY += 20;
        if (rectangulo != null) {
            rectangulo.setTranslateY(translateY);
        }
    }

    @FXML
    private void trasladarZ() {
        translateZ += 20;
        if (rectangulo != null) {
            rectangulo.setTranslateZ(translateZ);
        }
    }

    @FXML
    private void volverAlMenu() {
        Stage stage = (Stage) panelTransformacion3D.getScene().getWindow();
        stage.close();
    }
}



