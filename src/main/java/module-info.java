module com.madesystems.graficacion3d {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires javafx.graphics;

    opens com.madesystems.graficacion3d.controller to javafx.fxml;
    opens com.madesystems.graficacion3d to javafx.fxml;
    exports com.madesystems.graficacion3d;
}

