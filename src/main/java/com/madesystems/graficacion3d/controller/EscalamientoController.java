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
import javafx.scene.shape.MeshView;
import javafx.scene.shape.TriangleMesh;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;

public class EscalamientoController {
    @FXML
    private StackPane panelTransformacion3D;

    private Group group3D;
    private SubScene subScene3D;
    private MeshView piramide;

    private double scaleX = 1.0;
    private double scaleY = 1.0;
    private double scaleZ = 1.0;

    @FXML
    private void mostrarFigura() {
        group3D = new Group();

        piramide = crearPiramide(200, 150, 200);
        PhongMaterial material = new PhongMaterial();
        material.setDiffuseColor(Color.CORAL);
        material.setSpecularColor(Color.LIGHTGRAY);
        piramide.setMaterial(material);

        piramide.setScaleX(scaleX);
        piramide.setScaleY(scaleY);
        piramide.setScaleZ(scaleZ);

        // Rotar para mejorar percepción 3D
        piramide.setRotationAxis(Rotate.Y_AXIS);
        piramide.setRotate(20);

        group3D.getChildren().add(piramide);

        PointLight light = new PointLight(Color.WHITE);
        light.setTranslateX(200);
        light.setTranslateY(-150);
        light.setTranslateZ(-150);
        group3D.getChildren().add(light);

        group3D.getChildren().add(new javafx.scene.AmbientLight(Color.color(0.4, 0.4, 0.4)));

        subScene3D = new SubScene(group3D, panelTransformacion3D.getWidth(), panelTransformacion3D.getHeight(), true, SceneAntialiasing.BALANCED);
        subScene3D.setFill(Color.LIGHTGRAY);

        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-800);
        camera.setNearClip(0.1);
        camera.setFarClip(3000);
        subScene3D.setCamera(camera);

        panelTransformacion3D.getChildren().clear();
        panelTransformacion3D.getChildren().add(subScene3D);

        subScene3D.widthProperty().bind(panelTransformacion3D.widthProperty());
        subScene3D.heightProperty().bind(panelTransformacion3D.heightProperty());
    }

    private MeshView crearPiramide(float ancho, float altura, float profundidad) {
        TriangleMesh mesh = new TriangleMesh();

        // Vértices (x, y, z)
        mesh.getPoints().addAll(
                0, 0, 0,                          // Apex (punta arriba)
                -ancho / 2, altura, -profundidad / 2, // Base atrás-izquierda
                ancho / 2, altura, -profundidad / 2,  // Base atrás-derecha
                ancho / 2, altura, profundidad / 2,   // Base adelante-derecha
                -ancho / 2, altura, profundidad / 2   // Base adelante-izquierda
        );

        // Coordenadas textura (simplificadas)
        mesh.getTexCoords().addAll(0, 0);

        // Caras triangulares (caras y base)
        mesh.getFaces().addAll(
                0, 0, 3, 0, 2, 0, // cara lateral adelante
                0, 0, 4, 0, 3, 0, // cara lateral izquierda
                0, 0, 1, 0, 4, 0, // cara lateral atrás
                0, 0, 2, 0, 1, 0, // cara lateral derecha
                4, 0, 1, 0, 2, 0, // base triángulo 1
                4, 0, 2, 0, 3, 0  // base triángulo 2
        );

        MeshView meshView = new MeshView(mesh);
        return meshView;
    }

    @FXML
    private void escalarMasX() {
        scaleX += 0.10;
        if (piramide != null) {
            piramide.setScaleX(scaleX);
        }
    }

    @FXML
    private void escalarMasY() {
        scaleY += 0.1;
        if (piramide != null) {
            piramide.setScaleY(scaleY);
        }
    }

    @FXML
    private void escalarMasZ() {
        scaleZ += 0.1;
        if (piramide != null) {
            piramide.setScaleZ(scaleZ);
        }
    }

    @FXML
    private void escalarMenosX() {
        scaleX = Math.max(0.1, scaleX - 0.1);
        if (piramide != null) {
            piramide.setScaleX(scaleX);
        }
    }

    @FXML
    private void escalarMenosY() {
        scaleY = Math.max(0.1, scaleY - 0.1);
        if (piramide != null) {
            piramide.setScaleY(scaleY);
        }
    }

    @FXML
    private void escalarMenosZ() {
        scaleZ = Math.max(0.1, scaleZ - 0.1);
        if (piramide != null) {
            piramide.setScaleZ(scaleZ);
        }
    }

    @FXML
    private void volverAlMenu() {
        Stage stage = (Stage) panelTransformacion3D.getScene().getWindow();
        stage.close();
    }

}
