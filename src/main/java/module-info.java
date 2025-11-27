module com.example.agpoon_hxhactivityoop {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.agpoon_hxhactivityoop to javafx.fxml;
    exports com.example.agpoon_hxhactivityoop;

    opens com.example.agpoon_hxhactivityoop.Controller to javafx.fxml;
    exports com.example.agpoon_hxhactivityoop.Controller;
}