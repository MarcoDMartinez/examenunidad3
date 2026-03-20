module com.example.examenunidad3 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.examenunidad3 to javafx.fxml;
    exports com.example.examenunidad3;
}