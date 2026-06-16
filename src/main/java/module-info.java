module com.example.coingame {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.coingame to javafx.fxml;
    exports com.example.coingame;
}