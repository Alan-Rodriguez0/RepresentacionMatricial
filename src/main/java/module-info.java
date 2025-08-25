module com.jeduardsystems.representacionmatricial {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.jeduardsystems.representacionmatricial to javafx.fxml;
    exports com.jeduardsystems.representacionmatricial;
}