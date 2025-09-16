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
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;

public class RotacionController {

    @FXML
    private StackPane panelTransformacion3D;

    private Group group3D;
    private SubScene subScene3D;
    private Box rectangulo;

    private Rotate rotateX;
    private Rotate rotateY;
    private Rotate rotateZ;

    @FXML
    private void mostrarFigura() {
        group3D = new Group();

        rectangulo = new Box(200, 100, 50);
        PhongMaterial material = new PhongMaterial(Color.CORAL);
        rectangulo.setMaterial(material);

        // Inicializar rotaciones con pivote en el centro del objeto
        rotateX = new Rotate(0, Rotate.X_AXIS);
        rotateY = new Rotate(0, Rotate.Y_AXIS);
        rotateZ = new Rotate(0, Rotate.Z_AXIS);
        rectangulo.getTransforms().addAll(rotateX, rotateY, rotateZ);

        group3D.getChildren().add(rectangulo);

        PointLight light = new PointLight(Color.WHITE);
        light.setTranslateX(300);
        light.setTranslateY(-200);
        light.setTranslateZ(-200);
        group3D.getChildren().add(light);

        subScene3D = new SubScene(group3D, panelTransformacion3D.getWidth(), panelTransformacion3D.getHeight(), true, SceneAntialiasing.BALANCED);
        subScene3D.setFill(Color.LIGHTPINK);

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
    private void rotarX() {
        if (rotateX != null) {
            rotateX.setAngle((rotateX.getAngle() + 10) % 360);
        }
    }

    @FXML
    private void rotarY() {
        if (rotateY != null) {
            rotateY.setAngle((rotateY.getAngle() + 10) % 360);
        }
    }

    @FXML
    private void rotarZ() {
        if (rotateZ != null) {
            rotateZ.setAngle((rotateZ.getAngle() + 10) % 360);
        }
    }

    @FXML
    private void volverAlMenu() {
        Stage stage = (Stage) panelTransformacion3D.getScene().getWindow();
        stage.close();
    }

}
