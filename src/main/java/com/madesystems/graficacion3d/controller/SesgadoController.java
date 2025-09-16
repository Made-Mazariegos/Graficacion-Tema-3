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
import javafx.scene.transform.Affine;
import javafx.stage.Stage;

public class SesgadoController {
    @FXML
    private StackPane panelTransformacion3D;

    private Group group3D;
    private SubScene subScene3D;
    private Box rectangulo;

    private Affine affineShear = new Affine();

    private double shearXY = 0;
    private double shearXZ = 0;
    private double shearYZ = 0;

    @FXML
    private void mostrarFigura() {
        group3D = new Group();

        rectangulo = new Box(200, 100, 50);
        PhongMaterial material = new PhongMaterial(Color.CORAL);
        rectangulo.setMaterial(material);

        rectangulo.getTransforms().add(affineShear);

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
    private void sesgarXY() {
        shearXY += 0.1;
        actualizarSesgado();
    }

    @FXML
    private void sesgarXZ() {
        shearXZ += 0.1;
        actualizarSesgado();
    }

    @FXML
    private void sesgarYZ() {
        shearYZ += 0.1;
        actualizarSesgado();
    }

    private void actualizarSesgado() {
        affineShear.setToIdentity();
        // Matriz de shear en 3D:
        // [ 1  shearXY shearXZ 0
        //   0  1      shearYZ 0
        //   0  0      1       0
        //   0  0      0       1 ]
        affineShear.setMxy(shearXY); // shear XY
        affineShear.setMxz(shearXZ); // shear XZ
        affineShear.setMyz(shearYZ); // shear YZ
    }

    @FXML
    private void volverAlMenu() {
        Stage stage = (Stage) panelTransformacion3D.getScene().getWindow();
        stage.close();
    }

}
