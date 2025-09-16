package com.madesystems.graficacion3d.controller;

import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.PerspectiveCamera;
import javafx.scene.SceneAntialiasing;
import javafx.scene.SubScene;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.shape.DrawMode;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.animation.RotateTransition;
import javafx.util.Duration;

public class RepresentacionYVisualizacionDeObjetosController {

    @FXML
    private StackPane panelVisualizacion3D;

    private Group group3D;
    private Box box;
    private Rotate rotateX, rotateY, rotateZ;
    private SubScene subScene3D;

    @FXML
    private void onMostrarFigura() {
        if (group3D != null) return;

        group3D = new Group();

        // Crear cubo 3D centrado en 0,0,0
        box = new Box(150, 150, 150);
        PhongMaterial material = new PhongMaterial(Color.DODGERBLUE);
        box.setMaterial(material);
        box.setDrawMode(DrawMode.LINE);

        // Transformaciones iniciales
        rotateX = new Rotate(0, Rotate.X_AXIS);
        rotateY = new Rotate(0, Rotate.Y_AXIS);
        rotateZ = new Rotate(0, Rotate.Z_AXIS);
        box.getTransforms().addAll(rotateX, rotateY, rotateZ);

        group3D.getChildren().add(box);

        // Crear SubScene con profundidad activada
        subScene3D = new SubScene(group3D, panelVisualizacion3D.getWidth(), panelVisualizacion3D.getHeight(), true, SceneAntialiasing.BALANCED);
        subScene3D.setFill(Color.PINK);

        // Cámara perspectiva
        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-1800);
        camera.setNearClip(0.20);
        camera.setFarClip(0000);
        subScene3D.setCamera(camera);

        // No traslades el cubo, estará en 0,0,0
        // Añadir al panel
        panelVisualizacion3D.getChildren().clear();
        panelVisualizacion3D.getChildren().add(subScene3D);

        // Anclar el subscene al StackPane
        StackPane.setMargin(subScene3D, javafx.geometry.Insets.EMPTY);
        subScene3D.widthProperty().bind(panelVisualizacion3D.widthProperty());
        subScene3D.heightProperty().bind(panelVisualizacion3D.heightProperty());
    }

    @FXML
    private void onRotacionDeFigura() {
        if (rotateX == null || rotateY == null || rotateZ == null) return;

        rotateY.setAngle(rotateY.getAngle() + 15); // Incrementa ángulo para rotar
    }

    @FXML
    private void onVolverAlMenu() {
        Stage stage = (Stage) panelVisualizacion3D.getScene().getWindow();
        stage.close();
    }

}


