module com.example.hellofx {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires java.sql;

    opens com.example.hellofx to javafx.fxml;
    exports com.example.hellofx;

    opens Assignment to javafx.graphics;  // 🔹 Allow JavaFX to access "Assignment"
    exports Assignment;                   // 🔹 Make "Assignment" accessible
}
