module com.nangusesystems.busquedafx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.nangusesystems.busquedafx to javafx.fxml;
    exports com.nangusesystems.busquedafx;

    opens com.nangusesystems.busquedafx.controller to javafx.fxml;
    exports com.nangusesystems.busquedafx.controller;

    opens com.nangusesystems.busquedafx.funciones to javafx.fxml;
    exports com.nangusesystems.busquedafx.funciones;
}