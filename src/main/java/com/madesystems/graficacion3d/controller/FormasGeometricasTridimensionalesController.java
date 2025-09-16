package com.madesystems.graficacion3d.controller;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.PerspectiveCamera;
import javafx.scene.PointLight;
import javafx.scene.SceneAntialiasing;
import javafx.scene.SubScene;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.shape.Cylinder;
import javafx.scene.shape.DrawMode;
import javafx.scene.shape.Sphere;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;

public class FormasGeometricasTridimensionalesController {

    @FXML
    private StackPane panelFormas3D;

    private Group group3D;
    private SubScene subScene3D;

    private Box box;
    private Sphere sphere;
    private Cylinder cylinder;

    private Rotate rotateBoxX, rotateBoxY, rotateBoxZ;
    private Rotate rotateSphereX, rotateSphereY, rotateSphereZ;
    private Rotate rotateCylinderX, rotateCylinderY, rotateCylinderZ;

    @FXML
    public void initialize() {
        panelFormas3D.setAlignment(Pos.CENTER);
    }

    @FXML
    private void mostrarFormas() {
        group3D = new Group();

        box = new Box(100, 100, 100);
        PhongMaterial matBox = new PhongMaterial(Color.BLUE);
        box.setMaterial(matBox);
        box.setDrawMode(DrawMode.FILL);
        box.setTranslateX(-200);
        rotateBoxX = new Rotate(0, Rotate.X_AXIS);
        rotateBoxY = new Rotate(0, Rotate.Y_AXIS);
        rotateBoxZ = new Rotate(0, Rotate.Z_AXIS);
        box.getTransforms().addAll(rotateBoxX, rotateBoxY, rotateBoxZ);

        sphere = new Sphere(75);
        PhongMaterial matSphere = new PhongMaterial(Color.ORANGE);
        sphere.setMaterial(matSphere);
        sphere.setTranslateX(0);
        rotateSphereX = new Rotate(0, sphere.getBoundsInLocal().getWidth()/2, sphere.getBoundsInLocal().getHeight()/2, sphere.getBoundsInLocal().getDepth()/2, Rotate.X_AXIS);
        rotateSphereY = new Rotate(0, sphere.getBoundsInLocal().getWidth()/2, sphere.getBoundsInLocal().getHeight()/2, sphere.getBoundsInLocal().getDepth()/2, Rotate.Y_AXIS);
        rotateSphereZ = new Rotate(0, sphere.getBoundsInLocal().getWidth()/2, sphere.getBoundsInLocal().getHeight()/2, sphere.getBoundsInLocal().getDepth()/2, Rotate.Z_AXIS);
        sphere.getTransforms().addAll(rotateSphereX, rotateSphereY, rotateSphereZ);

        cylinder = new Cylinder(60, 150);
        PhongMaterial matCylinder = new PhongMaterial(Color.GREEN);
        cylinder.setMaterial(matCylinder);
        cylinder.setTranslateX(200);
        rotateCylinderX = new Rotate(0, Rotate.X_AXIS);
        rotateCylinderY = new Rotate(0, Rotate.Y_AXIS);
        rotateCylinderZ = new Rotate(0, Rotate.Z_AXIS);
        cylinder.getTransforms().addAll(rotateCylinderX, rotateCylinderY, rotateCylinderZ);

        group3D.getChildren().addAll(box, sphere, cylinder);

        PointLight light = new PointLight(Color.WHITE);
        light.setTranslateX(250);
        light.setTranslateY(-200);
        light.setTranslateZ(-300);
        group3D.getChildren().add(light);

        subScene3D = new SubScene(group3D, panelFormas3D.getWidth(), panelFormas3D.getHeight(), true, SceneAntialiasing.BALANCED);
        subScene3D.setFill(Color.LIGHTGRAY);

        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-700);
        camera.setNearClip(0.1);
        camera.setFarClip(2000);
        subScene3D.setCamera(camera);

        panelFormas3D.getChildren().clear();
        panelFormas3D.getChildren().add(subScene3D);

        StackPane.setMargin(subScene3D, javafx.geometry.Insets.EMPTY);
        subScene3D.widthProperty().bind(panelFormas3D.widthProperty());
        subScene3D.heightProperty().bind(panelFormas3D.heightProperty());
    }

    @FXML
    private void rotarFiguras() {
        if (rotateBoxX != null && rotateBoxY != null && rotateBoxZ != null) {
            rotateBoxX.setAngle((rotateBoxX.getAngle() + 10) % 360);
            rotateBoxY.setAngle((rotateBoxY.getAngle() + 15) % 360);
            rotateBoxZ.setAngle((rotateBoxZ.getAngle() + 20) % 360);
        }
        if (rotateSphereX != null && rotateSphereY != null && rotateSphereZ != null) {
            rotateSphereX.setAngle((rotateSphereX.getAngle() + 10) % 360);
            rotateSphereY.setAngle((rotateSphereY.getAngle() + 15) % 360);
            rotateSphereZ.setAngle((rotateSphereZ.getAngle() + 20) % 360);
        }
        if (rotateCylinderX != null && rotateCylinderY != null && rotateCylinderZ != null) {
            rotateCylinderX.setAngle((rotateCylinderX.getAngle() + 10) % 360);
            rotateCylinderY.setAngle((rotateCylinderY.getAngle() + 15) % 360);
            rotateCylinderZ.setAngle((rotateCylinderZ.getAngle() + 20) % 360);
        }
    }

    @FXML
    private void volverAlMenu() {
        Stage stage = (Stage) panelFormas3D.getScene().getWindow();
        stage.close();
    }
}






