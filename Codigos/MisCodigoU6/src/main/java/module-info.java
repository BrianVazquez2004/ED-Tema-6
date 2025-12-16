module com.briansystems.miscodigou6 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.briansystems.miscodigou6.controller to javafx.fxml;
    exports com.briansystems.miscodigou6;
}
